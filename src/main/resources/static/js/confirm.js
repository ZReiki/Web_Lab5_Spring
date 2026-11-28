// підтвердження або скасування операцій, що змінюють БД (модальне вікно Bootstrap)
document.addEventListener("DOMContentLoaded", () => {
    const modalElement = document.getElementById("confirmModal");
    if (!modalElement) {
        return;
    }

    const modal = bootstrap.Modal.getOrCreateInstance(modalElement);
    const title = document.getElementById("confirmTitle");
    const text = document.getElementById("confirmText");
    const note = document.getElementById("confirmNote");
    const okButton = document.getElementById("confirmOk");
    let onConfirm = null; // дія, яка виконається після натискання «Підтвердити»

    const openModal = (options, action) => {
        title.textContent = options.title;
        text.textContent = options.text;
        note.textContent = options.note || "";
        okButton.textContent = options.okText;
        okButton.className = "btn " + options.okClass;
        onConfirm = action;
        modal.show();
    };

    okButton.addEventListener("click", () => {
        modal.hide();
        if (onConfirm) {
            onConfirm();
        }
    });

    // кнопки видалення: атрибути data-delete-action (адреса), data-delete-text, data-delete-note
    document.querySelectorAll("[data-delete-action]").forEach(button => {
        button.addEventListener("click", () => {
            openModal({
                title: "Підтвердження видалення",
                text: "Видалити " + button.dataset.deleteText + "?",
                note: button.dataset.deleteNote,
                okText: "Видалити",
                okClass: "btn-danger"
            }, () => {
                const form = document.getElementById("deleteForm");
                form.action = button.dataset.deleteAction;
                form.submit();
            });
        });
    });

    // форми додавання та редагування: атрибут data-confirm містить текст питання
    document.querySelectorAll("form[data-confirm]").forEach(form => {
        form.addEventListener("submit", event => {
            event.preventDefault();
            openModal({
                title: "Підтвердження збереження",
                text: form.dataset.confirm,
                okText: "Зберегти",
                okClass: "btn-brand"
            }, () => form.submit()); // form.submit() не викликає подію submit повторно
        });
    });
});
