const API = "/api/cookbooks";

let cookbooks = [];

function escapeHtml(value) {
    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}

// ==================== API ====================

async function request(url, options = {}) {

    const response = await fetch(url, options);

    if (!response.ok) {
        throw new Error("HTTP Error: " + response.status);
    }

    return response.json();
}

// ==================== VIEW ====================

async function loadCookbooks() {

    try {

        cookbooks = await request(API);

        renderCookbooks();
        updateStatistics();
        updateForm();

        return true;

    } catch (error) {

        showMessage(error.message, false);

        return false;
    }
}

function renderCookbooks() {

    const container = document.getElementById("cookbookList");

    container.innerHTML = "";

    if (cookbooks.length === 0) {

        container.innerHTML = "<p>No cookbooks available.</p>";

        return;
    }

    cookbooks.forEach(cookbook => {

        const node = document.createElement("div");

        node.className = "tree-node";

        node.innerHTML = `
            <div class="tree-title"
                 onclick="showSummary('cookbook', ${cookbook.id})">

                📚 ${escapeHtml(cookbook.name)}

                <small>
                    ID: ${cookbook.id} |
                    ${cookbook.weight} g |
                    ${cookbook.time} sec
                </small>

            </div>
        `;

        cookbook.recipes.forEach(recipe => {

            node.appendChild(renderRecipe(recipe));

        });

        container.appendChild(node);
    });
}

function renderRecipe(recipe) {

    const node = document.createElement("div");

    node.className = "tree-node";

    node.innerHTML = `
        <div class="tree-title"
             onclick="showSummary('recipe', ${recipe.id})">

            🍽️ ${escapeHtml(recipe.name)}

            <small>
                ID: ${recipe.id} |
                ${recipe.weight} g |
                ${recipe.time} sec
            </small>

        </div>
    `;

    recipe.components.forEach(component => {

        node.appendChild(renderComponent(component));

    });

    return node;
}

function renderComponent(component) {

    const node = document.createElement("div");

    node.className = "tree-node";

    node.innerHTML = `
        <div class="tree-title"
             onclick="showSummary('component', ${component.id})">

            📁 ${escapeHtml(component.name)}

            <small>
                ID: ${component.id} |
                ${component.weight} g |
                ${component.time} sec
            </small>

        </div>
    `;

    component.elements.forEach(element => {

        const item = document.createElement("div");

        item.className = "element";

        if ("grams" in element) {

            item.textContent =
                `🥕 ${element.name} - ${element.grams} g`;

        } else if ("text" in element) {

            item.textContent =
                `📝 ${element.text}`;

        } else if ("url" in element) {

            const image = document.createElement("img");

            image.src = element.url;
            image.alt = "Recipe photo";
            image.className = "recipe-photo";

            image.onerror = () => image.remove();

            item.appendChild(image);

        } else if ("seconds" in element) {

            item.textContent =
                `⏱️ Timer: ${element.seconds} seconds`;
        }

        node.appendChild(item);
    });

    return node;
}

// ==================== STATISTICS ====================

function updateStatistics() {

    let recipes = 0;
    let weight = 0;
    let time = 0;

    cookbooks.forEach(cookbook => {

        recipes += cookbook.recipes.length;
        weight += cookbook.weight;
        time += cookbook.time;

    });

    document.getElementById("totalCookbooks").textContent =
        cookbooks.length;

    document.getElementById("totalRecipes").textContent =
        recipes;

    document.getElementById("totalWeight").textContent =
        weight.toFixed(1) + " g";

    document.getElementById("totalTime").textContent =
        (time / 60).toFixed(1) + " min";
}

// ==================== SUMMARY ====================

async function showSummary(type, id) {

    let url;

    if (type === "cookbook") {

        url = `${API}/${id}/summary`;

    } else if (type === "recipe") {

        url = `${API}/recipes/${id}/summary`;

    } else {

        url = `${API}/components/${id}/summary`;
    }

    try {

        const data = await request(url);

        const statistics = [
            ["Total Weight", data.totalWeight + " g"],
            ["Total Time", data.totalTime + " sec"],
            ["Minutes", Number(data.totalMinutes).toFixed(2)]
        ];

        if (data.recipeCount !== undefined) {

            statistics.push(["Recipes", data.recipeCount]);
        }

        if (data.componentCount !== undefined) {

            statistics.push(["Components", data.componentCount]);
        }

        if (data.elementCount !== undefined) {

            statistics.push(["Elements", data.elementCount]);
        }

        document.getElementById("summaryContent").innerHTML = `

            <h3>${escapeHtml(data.name)}</h3>

            <div class="summary-grid">

                ${statistics.map(([label, value]) => `

                    <div class="summary-item">
                        <p>${escapeHtml(label)}</p>
                        <strong>${escapeHtml(value)}</strong>
                    </div>

                `).join("")}

            </div>
        `;

    } catch (error) {

        showMessage(error.message, false);
    }
}

// ==================== FORM ====================

function parentSelect(label, items) {

    return `
        <label for="parentId">${escapeHtml(label)}</label>

        <select id="parentId" required>

            <option value="">Select an item</option>

            ${items.map(item => `
                <option value="${item.id}">
                    ${escapeHtml(item.name)} (ID: ${item.id})
                </option>
            `).join("")}

        </select>
    `;
}

function updateForm() {

    const type = document.getElementById("itemType").value;

    const fields = document.getElementById("dynamicFields");

    const recipes = cookbooks.flatMap(c => c.recipes);

    const components = recipes.flatMap(r => r.components);

    let html = "";

    if (type === "recipe") {

        html += parentSelect("Cookbook", cookbooks);

    } else if (type === "component") {

        html += parentSelect("Recipe", recipes);

    } else if (type !== "cookbook") {

        html += parentSelect("Component", components);
    }

    if (["cookbook", "recipe", "component", "ingredient"].includes(type)) {

        html += `
            <label for="name">Name</label>
            <input id="name" type="text" required>
        `;
    }

    if (type === "ingredient") {

        html += `
            <label for="grams">Weight (grams)</label>
            <input id="grams" type="number"
                   min="0.01" step="any" required>
        `;
    }

    if (type === "instruction") {

        html += `
            <label for="text">Instruction</label>
            <textarea id="text" required></textarea>
        `;
    }

    if (type === "photo") {

        html += `
            <label for="url">Photo URL</label>
            <input id="url" type="text" required>
        `;
    }

    if (type === "timer") {

        html += `
            <label for="seconds">Duration (seconds)</label>
            <input id="seconds" type="number"
                   min="1" step="1" required>
        `;
    }

    fields.innerHTML = html;
}

// ==================== ADD ====================

document.getElementById("addForm").addEventListener(
    "submit",
    async function (event) {

        event.preventDefault();

        const type = document.getElementById("itemType").value;

        const parentId =
            document.getElementById("parentId")?.value;

        const params = new URLSearchParams();

        const button = event.currentTarget.querySelector("button");

        let url = API;

        if (type === "cookbook") {

            params.set("name",
                document.getElementById("name").value);

        } else if (type === "recipe") {

            url += `/${parentId}/recipes`;

            params.set("name",
                document.getElementById("name").value);

        } else if (type === "component") {

            url += `/recipes/${parentId}/components`;

            params.set("name",
                document.getElementById("name").value);

        } else if (type === "ingredient") {

            url += `/components/${parentId}/ingredients`;

            params.set("name",
                document.getElementById("name").value);

            params.set("grams",
                document.getElementById("grams").value);

        } else if (type === "instruction") {

            url += `/components/${parentId}/instructions`;

            params.set("text",
                document.getElementById("text").value);

        } else if (type === "photo") {

            url += `/components/${parentId}/photos`;

            params.set("url",
                document.getElementById("url").value);

        } else if (type === "timer") {

            url += `/components/${parentId}/timers`;

            params.set("seconds",
                document.getElementById("seconds").value);
        }

        button.disabled = true;

        try {

            await request(`${url}?${params.toString()}`, {
                method: "POST"
            });

            const refreshed = await loadCookbooks();

            if (refreshed) {

                showMessage("Item added successfully!", true);

            } else {

                showMessage(
                    "Item saved, but refresh failed.",
                    false
                );
            }

        } catch (error) {

            showMessage(error.message, false);

        } finally {

            button.disabled = false;
        }
    }
);

// ==================== MESSAGES ====================

function showMessage(message, success) {

    const element = document.getElementById("message");

    element.textContent = message;

    element.className = success ? "success" : "error";
}

// ==================== INITIALIZATION ====================

updateForm();
loadCookbooks();