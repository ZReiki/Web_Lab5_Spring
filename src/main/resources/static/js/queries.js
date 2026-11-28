// сторінка запитів: показує лише ті параметри, які потрібні для вибраного запиту
document.addEventListener("DOMContentLoaded", () => {
    const querySelect = document.getElementById("query");
    if (!querySelect) {
        return;
    }

    const updateParams = () => {
        const q = querySelect.value;
        document.querySelectorAll(".param").forEach(field => {
            const show = field.dataset.q.split(",").includes(q);
            field.classList.toggle("d-none", !show);
            // приховані поля вимикаємо, щоб вони не потрапили у запит і не блокували required
            field.querySelectorAll("input, select").forEach(input => input.disabled = !show);
        });
        const noParams = document.getElementById("noParams");
        noParams.classList.toggle("d-none", document.querySelectorAll(".param:not(.d-none)").length > 0);
    };

    querySelect.addEventListener("change", updateParams);
    updateParams();
});
