const BASE_URL = "http://localhost:8081/api";

// --------------------
// INIT DASHBOARD
// --------------------
window.onload = function () {

    const auth = sessionStorage.getItem("auth");
    const email = sessionStorage.getItem("email");

    if (!auth) {
        window.location.href = "login.html";
        return;
    }

    // show user email
    if (email) {
        document.getElementById("userEmail").innerText = email;
    }

    loadProjects();
    loadTasks();
    loadStats();
};

// --------------------
// AUTH HEADER
// --------------------
function getAuthHeader() {
    return sessionStorage.getItem("auth");
}

// --------------------
// LOAD STATS (dummy for now)
// --------------------
function loadStats() {

    // Later you will replace with real API calls
    document.getElementById("totalProjects").innerText = "0";
    document.getElementById("totalTasks").innerText = "0";
    document.getElementById("dueToday").innerText = "0";
}

// --------------------
// LOAD PROJECTS
// --------------------
function loadProjects() {

    fetch(`${BASE_URL}/projects`, {
        method: "GET",
        headers: {
            "Authorization": getAuthHeader()
        }
    })
    .then(res => res.json())
    .then(data => {

        const container = document.getElementById("projectsList");
        container.innerHTML = "";

        data.forEach(project => {
            container.innerHTML += `
                <div class="project-card">
                    <h4>${project.name}</h4>
                    <p>${project.description || ""}</p>
                </div>
            `;
        });
    })
    .catch(err => console.log("Projects error:", err));
}

// --------------------
// LOAD TASKS
// --------------------
function loadTasks() {

    fetch(`${BASE_URL}/tasks`, {
        method: "GET",
        headers: {
            "Authorization": getAuthHeader()
        }
    })
    .then(res => res.json())
    .then(data => {

        const container = document.getElementById("tasksList");
        container.innerHTML = "";

        data.forEach(task => {
            container.innerHTML += `
                <div class="task-card">
                    <h4>${task.title}</h4>
                    <p>${task.description || ""}</p>
                    <p>Status: ${task.status}</p>
                    <p>Priority: ${task.priority}</p>
                </div>
            `;
        });
    })
    .catch(err => console.log("Tasks error:", err));
}

// --------------------
// FILTER TASKS (basic frontend filter)
// --------------------
function filterTasks(status) {

    fetch(`${BASE_URL}/tasks`, {
        method: "GET",
        headers: {
            "Authorization": getAuthHeader()
        }
    })
    .then(res => res.json())
    .then(data => {

        let filtered = data;

        if (status !== "ALL") {
            filtered = data.filter(t => t.status === status);
        }

        const container = document.getElementById("tasksList");
        container.innerHTML = "";

        filtered.forEach(task => {
            container.innerHTML += `
                <div class="task-card">
                    <h4>${task.title}</h4>
                    <p>${task.description || ""}</p>
                    <p>Status: ${task.status}</p>
                    <p>Priority: ${task.priority}</p>
                </div>
            `;
        });
    });
}

// --------------------
// DUE TODAY (frontend version for now)
// --------------------
function loadDueToday() {

    fetch(`${BASE_URL}/tasks`, {
        method: "GET",
        headers: {
            "Authorization": getAuthHeader()
        }
    })
    .then(res => res.json())
    .then(data => {

        const today = new Date().toISOString().split("T")[0];

        const filtered = data.filter(t => t.dueDate === today);

        const container = document.getElementById("tasksList");
        container.innerHTML = "";

        filtered.forEach(task => {
            container.innerHTML += `
                <div class="task-card">
                    <h4>${task.title}</h4>
                    <p>${task.description || ""}</p>
                    <p>Due: ${task.dueDate}</p>
                </div>
            `;
        });
    });
}

// --------------------
// CREATE TASK (frontend only for now)
// --------------------
function createTask() {

    const task = {
        title: document.getElementById("taskTitle").value,
        description: document.getElementById("taskDescription").value,
        priority: document.getElementById("taskPriority").value,
        status: "TODO"
    };

    fetch(`${BASE_URL}/tasks`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": getAuthHeader()
        },
        body: JSON.stringify(task)
    })
    .then(res => {
        if (!res.ok) {
            throw new Error("Failed to create task");
        }
        return res.json();
    })
    .then(data => {
        alert("Task created!");
        loadTasks();
        loadStats();
    })
    .catch(err => alert(err.message));
}

// --------------------
// CREATE PROJECT (placeholder)
// --------------------
function openCreateProject() {
    alert("You will implement project creation next");
}