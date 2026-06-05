const state = {
    entries: [],
    categories: [],
    vaults: []
};

const entriesEl = document.querySelector("#entries");
const categoryFilter = document.querySelector("#categoryFilter");
const categorySelect = document.querySelector("#categorySelect");
const vaultSelect = document.querySelector("#vaultSelect");
const entryCount = document.querySelector("#entryCount");
const generatedPassword = document.querySelector("#generatedPassword");
const strengthText = document.querySelector("#strengthText");
const message = document.querySelector("#message");

async function api(path, options = {}) {
    const response = await fetch(path, {
        ...options,
        headers: {
            "Content-Type": "application/json",
            ...(options.headers || {})
        }
    });
    if (!response.ok) {
        throw new Error(`Ошибка ${response.status}`);
    }
    return response.json();
}

function renderCategories() {
    const options = state.categories.map(category => `<option value="${category.id}">${category.name}</option>`).join("");
    categorySelect.innerHTML = options;
    categoryFilter.innerHTML = `<option value="">Все категории</option>` + options;
}

function renderVaults() {
    vaultSelect.innerHTML = state.vaults.map(vault => `<option value="${vault.id}">${vault.name}</option>`).join("");
}

function renderEntries() {
    const categoryId = categoryFilter.value;
    const entries = categoryId
        ? state.entries.filter(entry => String(entry.category.id) === categoryId)
        : state.entries;

    entryCount.textContent = `${state.entries.length} записей`;
    entriesEl.innerHTML = entries.map(entry => `
        <article class="entry">
            <div class="entry-top">
                <div>
                    <div class="title">${entry.title}</div>
                    <div class="meta">${entry.login} · ${entry.websiteUrl || "без сайта"}</div>
                </div>
                <div class="lock">⌘</div>
            </div>
            <div class="pill">${entry.strength}</div>
            <div class="meta">Категория: ${entry.category.name}</div>
            <div class="meta">Пароль хранится в зашифрованном виде</div>
        </article>
    `).join("");
}

async function loadAll() {
    state.categories = await api("/api/categories");
    state.vaults = await api("/api/vaults");
    state.entries = await api("/api/entries");
    renderCategories();
    renderVaults();
    renderEntries();
}

document.querySelector("#generateButton").addEventListener("click", async () => {
    const result = await api("/api/generator", {
        method: "POST",
        body: JSON.stringify({
            length: Number(document.querySelector("#lengthInput").value),
            uppercase: document.querySelector("#upperInput").checked,
            lowercase: document.querySelector("#lowerInput").checked,
            digits: document.querySelector("#digitsInput").checked,
            symbols: document.querySelector("#symbolsInput").checked
        })
    });
    generatedPassword.value = result.password;
    document.querySelector("[name=password]").value = result.password;
    strengthText.textContent = `Сложность: ${result.strength}`;
});

document.querySelector("#entryForm").addEventListener("submit", async event => {
    event.preventDefault();
    const form = Object.fromEntries(new FormData(event.target).entries());
    await api("/api/entries", {
        method: "POST",
        body: JSON.stringify({
            ...form,
            vaultId: Number(form.vaultId),
            categoryId: Number(form.categoryId),
            tagIds: []
        })
    });
    event.target.reset();
    message.textContent = "Запись сохранена";
    await loadAll();
});

categoryFilter.addEventListener("change", renderEntries);

loadAll().catch(error => {
    message.textContent = error.message;
});
