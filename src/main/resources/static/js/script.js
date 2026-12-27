const API = {
    questions: "/api/questions",
    dashboard: "/api/dashboard",
    ai: "/api/ai/ask",
    quiz: "/api/quiz",
    auth: "/api/auth",
    adminUsers: "/api/admin/users",
    profile: "/api/profile"
};

let allQuestions = [];
let editingId = null;
let loggedIn = false;
let currentRole = "";
let currentUserName = "";
let currentUserId = null;
let currentQuiz = [];
let quizTimer = null;
let quizStarted = false;
let remainingSeconds = 0;
let allUsers = [];

// COMMON API REQUEST

async function request(url, options = {}) {
    const response = await fetch(url, {
        credentials: "same-origin",
        ...options
    });

    const text = await response.text();
    let data = null;

    if (text) {
        try {
            data = JSON.parse(text);
        } catch {
            data = text;
        }
    }

    if (!response.ok) {
        throw new Error(
            typeof data === "string"
                ? data
                : data?.message || "Request failed"
        );
    }

    return data;
}

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

function isAdmin() {
    return loggedIn && currentRole === "ADMIN";
}

function isStudent() {
    return loggedIn && currentRole === "STUDENT";
}

// ROLE-BASED INTERFACE

function updateRoleInterface() {

    const questionForm = document.getElementById("questionForm");

    if (questionForm) {
        questionForm.classList.toggle("hidden", !isAdmin());
    }

    const adminNav = document.getElementById("adminUsersNav");
    const adminSection = document.getElementById("adminUsers");

    if (adminNav) {
        adminNav.classList.toggle("hidden", !isAdmin());
    }

    if (adminSection) {
        adminSection.classList.toggle("hidden", !isAdmin());
    }

    const status = document.getElementById("loginStatus");

    if (status) {
        status.textContent = loggedIn
            ? currentUserName + " (" + currentRole + ")"
            : "Guest Workspace";
    }

    const logout = document.getElementById("logoutButton");

    if (logout) {
        logout.classList.toggle("hidden", !loggedIn);
    }

    const message = document.getElementById("accountMessage");

    if (message) {
        if (!loggedIn) {
            message.textContent =
                "Login or register to access your workspace.";
        } else if (isAdmin()) {
            message.textContent =
                "Admin account: You can manage questions and registered users.";
        } else {
            message.textContent =
                "Student account: You can view questions, bookmark and practice quizzes.";
        }
    }

    // Protect Admin page
    if (!isAdmin()) {

        resetForm();

        allUsers = [];

        const userList = document.getElementById("adminUserList");

        if (userList) {
            userList.textContent = "Admin access required.";
        }

        const adminPage = document.getElementById("adminUsers");

        if (adminPage && adminPage.classList.contains("active")) {
            adminPage.classList.remove("active");

            document.getElementById("dashboard")
                .classList.add("active");

            document.querySelectorAll(".nav-link").forEach(link => {
                link.classList.toggle(
                    "active",
                    link.dataset.page === "dashboard"
                );
            });

            history.replaceState(null, "", "#dashboard");
        }

    } else {

        loadAdminUsers();
    }

    // Protect Profile page
    const profileNav = document.querySelector(
        '.nav-link[data-page="profile"]'
    );

    if (profileNav) {
        profileNav.classList.toggle("hidden", !loggedIn);
    }

    const profilePage = document.getElementById("profile");

    if (!loggedIn && profilePage &&
        profilePage.classList.contains("active")) {

        profilePage.classList.remove("active");

        document.getElementById("dashboard")
            .classList.add("active");

        history.replaceState(null, "", "#dashboard");
    }
}

// ACCOUNT

function updateAccountStatus(name = "") {

    if (name) {
        currentUserName = name;
    }

    updateRoleInterface();
}

async function checkLogin() {

    try {
        const data = await request(API.auth + "/me");

        loggedIn = data.loggedIn === true;

        if (loggedIn) {
            currentUserId = data.userId;
            currentRole = data.role || "STUDENT";
            currentUserName = data.name || "";
        } else {
            currentUserId = null;
            currentRole = "";
            currentUserName = "";
        }

        updateAccountStatus();

    } catch (error) {

        loggedIn = false;
        currentUserId = null;
        currentRole = "";
        currentUserName = "";

        updateAccountStatus();
    }
}

// REGISTRATION

document.getElementById("registerForm")
    .addEventListener("submit", async event => {

        event.preventDefault();

        const user = {
            name: document.getElementById("registerName").value.trim(),
            email: document.getElementById("registerEmail").value.trim(),
            password: document.getElementById("registerPassword").value
        };

        try {

            const data = await request(API.auth + "/register", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(user)
            });

            if (data.message !== "Registration successful") {
                alert(data.message || "Registration failed");
                return;
            }

            alert(
                "Registration successful! Your role is STUDENT. Please login."
            );

            document.getElementById("registerForm").reset();

            document.getElementById("loginEmail").value = user.email;

        } catch (error) {

            alert("Registration error: " + error.message);
        }
    });

// LOGIN

document.getElementById("loginForm")
    .addEventListener("submit", async event => {

        event.preventDefault();

        const email =
            document.getElementById("loginEmail").value.trim();

        const password =
            document.getElementById("loginPassword").value;

        try {

            const data = await request(API.auth + "/login", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    email,
                    password
                })
            });

            if (!data.success) {
                alert(data.message || "Login failed");
                return;
            }

            loggedIn = true;
            currentRole = data.role || "STUDENT";
            currentUserName = data.name || "";

            // Fetch the actual session user ID
            const me = await request(API.auth + "/me");
            currentUserId = me.userId;

            updateAccountStatus();

            document.getElementById("loginForm").reset();

            alert(
                "Welcome, " + currentUserName +
                "! Your role is " + currentRole + "."
            );

            await loadQuestions();
            await loadDashboard();
            await loadHistory();
            await loadProfile();

        } catch (error) {

            alert("Login error: " + error.message);
        }
    });

// LOGOUT

document.getElementById("logoutButton")
    .addEventListener("click", async () => {

        try {

            await request(API.auth + "/logout", {
                method: "POST"
            });

            loggedIn = false;
            currentRole = "";
            currentUserName = "";
            currentUserId = null;
            allUsers = [];

            updateAccountStatus();

            allQuestions = [];

            document.getElementById("questionList").textContent =
                "Please login to view interview questions.";

            document.getElementById("bookmarkList").textContent =
                "Please login to view bookmarks.";

            document.getElementById("historyList").textContent =
                "Login to view your quiz attempts.";

            document.getElementById("quizArea").textContent =
                "Please login to practice quizzes.";

            document.getElementById("adminUserList").textContent =
                "Please login as Admin to view users.";

            document.getElementById("adminTotalUsers").textContent = "0";
            document.getElementById("adminTotalAdmins").textContent = "0";
            document.getElementById("adminTotalStudents").textContent = "0";

            document.getElementById("profileForm").reset();

            document.getElementById("profileMessage").textContent =
                "Please login to view your profile.";

            resetHistoryAnalytics();
            resetForm();
            stopQuizTimer();
            quizStarted = false;

            alert("Logged out successfully.");

        } catch (error) {

            alert("Logout failed: " + error.message);
        }
    });

// MY PROFILE

async function loadProfile() {

    const message = document.getElementById("profileMessage");

    if (!loggedIn) {
        message.textContent = "Please login to view your profile.";
        return;
    }

    message.textContent = "Loading profile...";

    try {

        const data = await request(API.profile);

        document.getElementById("profileName").value =
            data.name || "";

        document.getElementById("profileEmail").value =
            data.email || "";

        document.getElementById("profileRole").value =
            data.role || "";

        message.textContent = "Your profile information is loaded.";

    } catch (error) {

        message.textContent =
            "Unable to load profile: " + error.message;
    }
}

// SAVE PROFILE

document.getElementById("profileForm")
    .addEventListener("submit", async event => {

        event.preventDefault();

        if (!loggedIn) {
            alert("Please login first.");
            return;
        }

        const name = document.getElementById("profileName")
            .value.trim();

        const email = document.getElementById("profileEmail")
            .value.trim();

        const message = document.getElementById("profileMessage");

        if (!name || !email) {
            message.textContent = "Name and email are required.";
            return;
        }

        const button = document.getElementById("profileSaveButton");

        button.disabled = true;
        button.textContent = "Saving...";

        try {

            const data = await request(API.profile, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    name,
                    email
                })
            });

            currentUserName = data.name;
            currentRole = data.role;
            
            updateAccountStatus();

            document.getElementById("profileName").value =
                data.name;

            document.getElementById("profileEmail").value =
                data.email;

            document.getElementById("profileRole").value =
                data.role;

            message.textContent =
                data.message || "Profile updated successfully!";

            alert("Profile updated successfully!");

        } catch (error) {

            message.textContent =
                "Profile update failed: " + error.message;

        } finally {

            button.disabled = false;
            button.textContent = "Save Changes";
        }
    });

// REFRESH PROFILE

document.getElementById("profileRefreshButton")
    .addEventListener("click", loadProfile);

// ADMIN USER MANAGEMENT

async function loadAdminUsers() {

    if (!isAdmin()) {
        return;
    }

    const list = document.getElementById("adminUserList");
    const message = document.getElementById("adminUserMessage");

    list.innerHTML = `
        <tr>
            <td colspan="5">Loading registered users...</td>
        </tr>
    `;

    if (message) {
        message.textContent = "";
    }

    try {

        const users = await request(API.adminUsers);

        if (!isAdmin()) {
            return;
        }

        allUsers = Array.isArray(users) ? users : [];

        displayAdminUsers();
        updateUserStatistics();

    } catch (error) {

        list.innerHTML = `
            <tr>
                <td colspan="5">
                    ${escapeHTML(error.message)}
                </td>
            </tr>
        `;

        if (message) {
            message.textContent =
                "Unable to load users: " + error.message;
        }
    }
}

// USER STATISTICS

function updateUserStatistics() {

    const totalUsers = allUsers.length;

    const totalAdmins = allUsers.filter(
        user => user.role === "ADMIN"
    ).length;

    const totalStudents = allUsers.filter(
        user => user.role === "STUDENT"
    ).length;

    document.getElementById("adminTotalUsers").textContent =
        totalUsers;

    document.getElementById("adminTotalAdmins").textContent =
        totalAdmins;

    document.getElementById("adminTotalStudents").textContent =
        totalStudents;
}

// DISPLAY REGISTERED USERS

function displayAdminUsers() {

    const list = document.getElementById("adminUserList");

    const search = document.getElementById("adminUserSearch")
        .value.trim().toLowerCase();

    list.replaceChildren();

    const filteredUsers = allUsers.filter(user =>
        String(user.name || "").toLowerCase().includes(search) ||
        String(user.email || "").toLowerCase().includes(search) ||
        String(user.id || "").includes(search)
    );

    if (filteredUsers.length === 0) {

        list.innerHTML = `
            <tr>
                <td colspan="5">No matching users found.</td>
            </tr>
        `;

        return;
    }

    filteredUsers.forEach(user => {

        const row = document.createElement("tr");

        const isCurrentUser =
            String(user.id) === String(currentUserId);

        const roleOptions = `
            <option value="STUDENT"
                ${user.role === "STUDENT" ? "selected" : ""}>
                STUDENT
            </option>

            <option value="ADMIN"
                ${user.role === "ADMIN" ? "selected" : ""}>
                ADMIN
            </option>
        `;

        row.innerHTML = `
            <td>${escapeHTML(user.id)}</td>
            <td>${escapeHTML(user.name)}</td>
            <td>${escapeHTML(user.email)}</td>
            <td>
                <span class="topic-label">
                    ${escapeHTML(user.role)}
                </span>
            </td>
            <td>
                ${
                    isCurrentUser
                        ? '<span>Current Admin</span>'
                        : `
                            <select class="user-role-select"
                                    aria-label="Select role for ${escapeHTML(user.name)}">
                                ${roleOptions}
                            </select>

                            <button type="button"
                                    class="primary-btn update-role-btn">
                                Update
                            </button>
                        `
                }
            </td>
        `;

        if (!isCurrentUser) {

            const select = row.querySelector(".user-role-select");
            const button = row.querySelector(".update-role-btn");

            button.addEventListener("click", () => {
                updateUserRole(user.id, select.value, user.role);
            });
        }

        list.appendChild(row);
    });
}

// UPDATE USER ROLE

async function updateUserRole(userId, newRole, oldRole) {

    if (!isAdmin()) {
        alert("Only Admin can manage user roles.");
        return;
    }

    if (newRole === oldRole) {
        alert("The selected role is already assigned.");
        return;
    }

    const confirmed = confirm(
        "Are you sure you want to change this user's role from " +
        oldRole + " to " + newRole + "?"
    );

    if (!confirmed) {
        return;
    }

    try {

        const data = await request(
            API.adminUsers + "/" + userId + "/role",
            {
                method: "PATCH",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    role: newRole
                })
            }
        );

        alert(data.message || "User role updated successfully.");

        await loadAdminUsers();

    } catch (error) {

        alert("Role update failed: " + error.message);

        await loadAdminUsers();
    }
}

// REFRESH USERS

document.getElementById("refreshUsers")
    .addEventListener("click", loadAdminUsers);

// SEARCH USERS

document.getElementById("adminUserSearch")
    .addEventListener("input", displayAdminUsers);

// BLOCK NON-ADMIN ADMIN-PAGE NAVIGATION

document.addEventListener("click", event => {

    const adminLink = event.target.closest("#adminUsersNav");

    if (adminLink && !isAdmin()) {

        event.preventDefault();
        event.stopImmediatePropagation();

        alert("Only Admin can access User Management.");
    }

}, true);

// INTERVIEW QUESTIONS

async function loadQuestions() {

    if (!loggedIn) {
        document.getElementById("questionList").textContent =
            "Please login to view interview questions.";

        document.getElementById("bookmarkList").textContent =
            "Please login to view bookmarks.";

        return;
    }

    try {

        allQuestions = await request(API.questions);

        displayQuestions();
        displayBookmarks();

    } catch (error) {

        document.getElementById("questionList").textContent =
            "Unable to load questions: " + error.message;
    }
}

// QUESTION CARD

function createQuestionCard(q) {

    const card = document.createElement("div");

    card.className = "question-card";

    let buttons = `
        <button class="bookmark" data-action="bookmark">
            ${q.bookmarked ? "Remove Bookmark" : "Bookmark"}
        </button>
    `;

    if (isAdmin()) {

        buttons += `
            <button data-action="edit">Edit</button>

            <button class="danger" data-action="delete">
                Delete
            </button>
        `;
    }

    card.innerHTML = `
        <span class="topic-label">
            ${escapeHTML(q.topic)}
        </span>

        <h3>${escapeHTML(q.question)}</h3>

        <p>
            <strong>Answer:</strong><br>
            ${escapeHTML(q.answer)}
        </p>

        ${buttons}
    `;

    card.querySelector('[data-action="bookmark"]')
        .addEventListener("click", () => toggleBookmark(q.id));

    if (isAdmin()) {

        card.querySelector('[data-action="edit"]')
            .addEventListener("click", () => editQuestion(q.id));

        card.querySelector('[data-action="delete"]')
            .addEventListener("click", () => deleteQuestion(q.id));
    }

    return card;
}

// DISPLAY QUESTIONS

function displayQuestions() {

    const list = document.getElementById("questionList");

    const search = document.getElementById("search")
        .value.trim().toLowerCase();

    const topic = document.getElementById("filterTopic").value;

    list.replaceChildren();

    const filtered = allQuestions.filter(q =>
        (!topic || q.topic === topic) &&
        (!search ||
            q.question.toLowerCase().includes(search) ||
            q.answer.toLowerCase().includes(search))
    );

    if (filtered.length === 0) {
        list.textContent = "No matching questions found.";
        return;
    }

    filtered.forEach(q => {
        list.appendChild(createQuestionCard(q));
    });
}

// DISPLAY BOOKMARKS

function displayBookmarks() {

    const list = document.getElementById("bookmarkList");

    list.replaceChildren();

    const bookmarks = allQuestions.filter(q => q.bookmarked);

    if (bookmarks.length === 0) {
        list.textContent = "No bookmarks yet.";
        return;
    }

    bookmarks.forEach(q => {
        list.appendChild(createQuestionCard(q));
    });
}

// ADD AND UPDATE QUESTION

document.getElementById("questionForm")
    .addEventListener("submit", async event => {

        event.preventDefault();

        if (!isAdmin()) {
            alert("Only Admin can add or update questions.");
            return;
        }

        const question = {
            topic: document.getElementById("topic").value,
            question: document.getElementById("question")
                .value.trim(),
            answer: document.getElementById("answer")
                .value.trim()
        };

        try {

            if (editingId === null) {

                await request(API.questions, {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(question)
                });

                alert("Question saved successfully!");

            } else {

                await request(API.questions + "/" + editingId, {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(question)
                });

                alert("Question updated successfully!");
            }

            resetForm();

            await loadQuestions();
            await loadDashboard();

        } catch (error) {

            alert("Error: " + error.message);
        }
    });

// RESET FORM

function resetForm() {

    const form = document.getElementById("questionForm");

    if (form) {
        form.reset();
    }

    editingId = null;

    const saveButton = document.getElementById("saveButton");

    if (saveButton) {
        saveButton.textContent = "Save Question";
    }

    document.getElementById("cancelEdit")
        .classList.add("hidden");
}

// EDIT QUESTION

function editQuestion(id) {

    if (!isAdmin()) {
        alert("Only Admin can edit questions.");
        return;
    }

    const q = allQuestions.find(item => item.id === id);

    if (!q) return;

    editingId = id;

    document.getElementById("topic").value = q.topic;
    document.getElementById("question").value = q.question;
    document.getElementById("answer").value = q.answer;

    document.getElementById("saveButton").textContent =
        "Update Question";

    document.getElementById("cancelEdit")
        .classList.remove("hidden");

    document.getElementById("questions").scrollIntoView();
}

document.getElementById("cancelEdit")
    .addEventListener("click", resetForm);

// DELETE QUESTION

async function deleteQuestion(id) {

    if (!isAdmin()) {
        alert("Only Admin can delete questions.");
        return;
    }

    if (!confirm("Are you sure you want to delete this question?")) {
        return;
    }

    try {

        await request(API.questions + "/" + id, {
            method: "DELETE"
        });

        await loadQuestions();
        await loadDashboard();

        alert("Question deleted successfully!");

    } catch (error) {

        alert("Delete failed: " + error.message);
    }
}

// BOOKMARK QUESTION

async function toggleBookmark(id) {

    if (!loggedIn) {
        alert("Please login to bookmark questions.");
        return;
    }

    try {

        await request(API.questions + "/" + id + "/bookmark", {
            method: "PATCH"
        });

        await loadQuestions();
        await loadDashboard();

    } catch (error) {

        alert("Bookmark failed: " + error.message);
    }
}

document.getElementById("search")
    .addEventListener("input", displayQuestions);

document.getElementById("filterTopic")
    .addEventListener("change", displayQuestions);

// DASHBOARD

async function loadDashboard() {

    try {

        const data = await request(API.dashboard);

        document.getElementById("totalQuestions").textContent =
            data.totalQuestions;

        document.getElementById("totalBookmarks").textContent =
            data.bookmarkedQuestions;

        document.getElementById("totalAttempts").textContent =
            data.totalQuizAttempts;

        document.getElementById("averageScore").textContent =
            data.averageQuizPercentage + "%";

    } catch (error) {

        console.error("Dashboard error:", error);
    }
}

// AI ASSISTANT

document.getElementById("askAI")
    .addEventListener("click", async () => {

        const topic = document.getElementById("aiTopic").value;

        const question = document.getElementById("aiQuestion")
            .value.trim();

        const output = document.getElementById("aiAnswer");

        if (!question) {
            alert("Please enter your question.");
            return;
        }

        output.textContent = "Generating explanation...";

        try {

            const data = await request(API.ai, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    topic,
                    question
                })
            });

            output.textContent = data.answer;

        } catch (error) {

            output.textContent = "Error: " + error.message;
        }
    });

// QUIZ

function stopQuizTimer() {

    if (quizTimer !== null) {
        clearInterval(quizTimer);
        quizTimer = null;
    }
}

function startQuizTimer() {

    stopQuizTimer();

    const timerDisplay = document.getElementById("quizTimer");

    quizTimer = setInterval(() => {

        remainingSeconds--;

        const minutes = Math.floor(remainingSeconds / 60);
        const seconds = remainingSeconds % 60;

        timerDisplay.textContent =
            "Time remaining: " + minutes + ":" +
            String(seconds).padStart(2, "0");

        if (remainingSeconds <= 0) {
            stopQuizTimer();
            submitQuiz();
        }

    }, 1000);
}

document.getElementById("startQuiz")
    .addEventListener("click", startQuiz);

async function startQuiz() {

    if (!loggedIn) {
        alert("Please register and login before starting a quiz.");
        document.getElementById("account").scrollIntoView();
        return;
    }

    const topic = document.getElementById("quizTopic").value;
    const difficulty = document.getElementById("quizDifficulty").value;
    const count = document.getElementById("quizCount").value;

    const area = document.getElementById("quizArea");

    area.textContent = "Loading quiz questions...";

    try {

        const data = await request(
            API.quiz + "/start?topic=" +
            encodeURIComponent(topic) +
            "&difficulty=" +
            encodeURIComponent(difficulty) +
            "&count=" + count
        );

        if (!data.questions || data.questions.length === 0) {
            area.textContent =
                "No questions are available for this topic and difficulty yet.";
            return;
        }

        currentQuiz = data.questions;
        quizStarted = true;
        remainingSeconds = data.timeLimitSeconds;

        renderQuiz(data);
        startQuizTimer();

    } catch (error) {

        area.textContent =
            "Unable to start quiz: " + error.message;
    }
}

// DISPLAY QUIZ

function renderQuiz(data) {

    const area = document.getElementById("quizArea");

    area.replaceChildren();

    const heading = document.createElement("h3");

    heading.textContent =
        data.topic + " - " + data.difficulty + " Quiz";

    const timer = document.createElement("h3");

    timer.id = "quizTimer";
    timer.className = "quiz-timer";

    const instructions = document.createElement("p");

    instructions.textContent =
        "Total questions: " + data.totalQuestions +
        ". Select one answer for each question.";

    area.append(heading, timer, instructions);

    currentQuiz.forEach((item, index) => {

        const card = document.createElement("div");

        card.className = "quiz-question";

        const question = document.createElement("h3");

        question.textContent =
            (index + 1) + ". " + item.question;

        card.appendChild(question);

        ["A", "B", "C", "D"].forEach(letter => {

            const label = document.createElement("label");

            label.className = "quiz-option";

            const radio = document.createElement("input");

            radio.type = "radio";
            radio.name = "question" + item.id;
            radio.value = letter;

            const optionText = document.createTextNode(
                " " + letter + ". " + item["option" + letter]
            );

            label.append(radio, optionText);
            card.appendChild(label);
        });

        area.appendChild(card);
    });

    const submit = document.createElement("button");

    submit.textContent = "Submit Quiz";
    submit.addEventListener("click", submitQuiz);

    area.appendChild(submit);

    document.getElementById("quizTimer").textContent =
        "Time remaining: " +
        Math.floor(remainingSeconds / 60) +
        ":" +
        String(remainingSeconds % 60).padStart(2, "0");
}

// QUIZ PERFORMANCE CIRCLE

function renderQuizPerformanceChart(data) {

    const area = document.getElementById("quizArea");

    const correct = Number(data.score) || 0;
    const total = Number(data.totalQuestions) || 0;
    const incorrect = Math.max(0, total - correct);

    if (total === 0) return;

    const percentage = Math.min(
        100,
        Math.max(0, (correct / total) * 100)
    );

    const chart = document.createElement("div");

    chart.className = "quiz-performance-chart";

    chart.innerHTML = `
        <h3>Quiz Performance</h3>

        <div class="pie-chart"
             style="background: conic-gradient(
                #2563eb 0% ${percentage}%,
                #f59e0b ${percentage}% 100%
             );">

            <div class="pie-chart-center">
                <strong>${Math.round(percentage)}%</strong>
                <span>Accuracy</span>
            </div>

        </div>

        <div class="chart-legend">
            <span>
                <i class="legend-dot legend-correct"></i>
                Correct: ${correct}
            </span>

            <span>
                <i class="legend-dot legend-incorrect"></i>
                Incorrect: ${incorrect}
            </span>
        </div>
    `;

    const result = area.querySelector(".answer-box");

    if (result) {
        result.after(chart);
    } else {
        area.prepend(chart);
    }
}

// SUBMIT QUIZ

async function submitQuiz() {

    if (!quizStarted) return;

    quizStarted = false;
    stopQuizTimer();

    const topic = document.getElementById("quizTopic").value;

    const answers = currentQuiz.map(item => {

        const selected = document.querySelector(
            'input[name="question' + item.id + '"]:checked'
        );

        return {
            questionId: item.id,
            selectedAnswer: selected ? selected.value : ""
        };
    });

    const area = document.getElementById("quizArea");

    area.textContent = "Calculating your result...";

    try {

        const data = await request(API.quiz + "/submit", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                topic,
                answers
            })
        });

        if (data.message) {
            area.textContent = data.message;
            return;
        }

        renderResult(data);
        renderQuizPerformanceChart(data);

        await loadDashboard();
        await loadHistory();

    } catch (error) {

        area.textContent =
            "Quiz submission failed: " + error.message;
    }
}

// QUIZ RESULT

function renderResult(data) {

    const area = document.getElementById("quizArea");

    area.replaceChildren();

    const result = document.createElement("div");

    result.className = "answer-box";

    const heading = document.createElement("h2");

    heading.textContent = "Quiz Completed!";

    const score = document.createElement("h3");

    score.textContent =
        "Your Score: " + data.score +
        " / " + data.totalQuestions;

    const percentage = document.createElement("h3");

    percentage.textContent =
        "Percentage: " + Math.round(data.percentage) + "%";

    result.append(heading, score, percentage);

    area.appendChild(result);

    const reviewHeading = document.createElement("h3");

    reviewHeading.textContent = "Answer Review";

    area.appendChild(reviewHeading);

    data.review.forEach((item, index) => {

        const card = document.createElement("div");

        card.className = "quiz-question";

        const question = document.createElement("h4");

        question.textContent =
            (index + 1) + ". " + item.question;

        const selected = document.createElement("p");

        selected.textContent =
            "Your answer: " +
            (item.selectedAnswer || "Not answered");

        const correct = document.createElement("p");

        correct.textContent =
            "Correct answer: " + item.correctAnswer;

        const status = document.createElement("p");

        status.textContent =
            item.correct ? "Correct" : "Incorrect";

        status.className =
            item.correct ? "correct-answer" : "wrong-answer";

        const explanation = document.createElement("p");

        explanation.textContent =
            "Explanation: " + item.explanation;

        card.append(
            question,
            selected,
            correct,
            status,
            explanation
        );

        area.appendChild(card);
    });

    const retry = document.createElement("button");

    retry.textContent = "Retake Quiz";
    retry.addEventListener("click", startQuiz);

    area.appendChild(retry);
}

// QUIZ HISTORY ANALYTICS

function resetHistoryAnalytics() {

    const totalAttempts =
        document.getElementById("historyTotalAttempts");

    const average =
        document.getElementById("historyAverageScore");

    const best =
        document.getElementById("historyBestScore");

    const accuracy =
        document.getElementById("historyAccuracy");

    const chart =
        document.getElementById("historyPieChart");

    const legend =
        document.getElementById("historyChartLegend");

    if (totalAttempts) totalAttempts.textContent = "0";
    if (average) average.textContent = "0%";
    if (best) best.textContent = "0%";
    if (accuracy) accuracy.textContent = "0%";

    if (chart) {
        chart.style.background = "#d1d5db";
    }

    if (legend) {
        legend.innerHTML = "";
    }
}

function updateHistoryAnalytics(attempts) {

    const totalAttemptsElement =
        document.getElementById("historyTotalAttempts");

    const averageElement =
        document.getElementById("historyAverageScore");

    const bestElement =
        document.getElementById("historyBestScore");

    const accuracyElement =
        document.getElementById("historyAccuracy");

    const pieChart =
        document.getElementById("historyPieChart");

    const legend =
        document.getElementById("historyChartLegend");

    if (!totalAttemptsElement ||
        !averageElement ||
        !bestElement ||
        !accuracyElement ||
        !pieChart ||
        !legend) {
        return;
    }

    let totalCorrect = 0;
    let totalQuestions = 0;
    let bestScore = 0;

    attempts.forEach(attempt => {

        const score = Number(attempt.score) || 0;
        const total = Number(attempt.totalQuestions) || 0;

        totalCorrect += score;
        totalQuestions += total;

        const percentage = total > 0
            ? (score / total) * 100
            : 0;

        bestScore = Math.max(bestScore, percentage);
    });

    const averageScore = totalQuestions > 0
        ? (totalCorrect / totalQuestions) * 100
        : 0;

    const incorrect = Math.max(
        0,
        totalQuestions - totalCorrect
    );

    const correctPercentage = totalQuestions > 0
        ? (totalCorrect / totalQuestions) * 100
        : 0;

    totalAttemptsElement.textContent = attempts.length;
    averageElement.textContent = Math.round(averageScore) + "%";
    bestElement.textContent = Math.round(bestScore) + "%";
    accuracyElement.textContent = Math.round(averageScore) + "%";

    pieChart.style.background = totalQuestions > 0
        ? `conic-gradient(
            #2563eb 0% ${correctPercentage}%,
            #f59e0b ${correctPercentage}% 100%
          )`
        : "#d1d5db";

    legend.innerHTML = `
        <span>
            <i class="legend-dot legend-correct"></i>
            Correct: ${totalCorrect}
        </span>

        <span>
            <i class="legend-dot legend-incorrect"></i>
            Incorrect: ${incorrect}
        </span>
    `;
}

// QUIZ HISTORY

document.getElementById("loadHistory")
    .addEventListener("click", loadHistory);

async function loadHistory() {

    const list = document.getElementById("historyList");

    if (!loggedIn) {

        list.textContent =
            "Please login to view quiz history.";

        resetHistoryAnalytics();
        return;
    }

    try {

        const attempts = await request(API.quiz + "/attempts");

        list.replaceChildren();

        if (!Array.isArray(attempts) || attempts.length === 0) {

            list.textContent = "No quiz attempts yet.";

            resetHistoryAnalytics();
            return;
        }

        updateHistoryAnalytics(attempts);

        attempts.forEach(attempt => {

            const card = document.createElement("div");

            card.className = "question-card";

            const percentage = attempt.totalQuestions > 0
                ? Math.round(
                    attempt.score / attempt.totalQuestions * 100
                )
                : 0;

            card.innerHTML = `
                <h3>${escapeHTML(attempt.topic)}</h3>

                <p>
                    Score:
                    ${escapeHTML(attempt.score)}
                    /
                    ${escapeHTML(attempt.totalQuestions)}
                </p>

                <p>Percentage: ${percentage}%</p>

                <p>
                    Attempted:
                    ${escapeHTML(attempt.attemptedAt || "")}
                </p>
            `;

            list.appendChild(card);
        });

    } catch (error) {

        list.textContent =
            "Unable to load history: " + error.message;
    }
}

// INITIAL LOAD

async function initializeApp() {

    await checkLogin();

    await loadQuestions();

    await loadDashboard();

    if (loggedIn) {
        await loadHistory();
        await loadProfile();
    } else {
        resetHistoryAnalytics();

        document.getElementById("profileMessage").textContent =
            "Please login to view your profile.";
    }
}

initializeApp();