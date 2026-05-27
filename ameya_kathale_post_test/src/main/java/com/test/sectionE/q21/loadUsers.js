// Q21 - Fetch users from API and render into the DOM

async function loadUsers() {
    const userList = document.getElementById("user-list");
    const errorEl = document.getElementById("error");

    try {
        const response = await fetch("/api/users");

        if (!response.ok) {
            throw new Error("Failed to fetch users: " + response.status);
        }

        const users = await response.json();

        userList.innerHTML = "";

        users.forEach(user => {
            const li = document.createElement("li");
            li.textContent = user.name;
            userList.appendChild(li);
        });

    } catch (err) {
        errorEl.textContent = err.message;
    }
}
