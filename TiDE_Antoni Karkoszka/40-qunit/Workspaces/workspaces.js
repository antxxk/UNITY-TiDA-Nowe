document.addEventListener("DOMContentLoaded", () => {
  const panel = document.getElementById("workspaceNav");
  const area = document.getElementById("content");

  const addBtn = panel.querySelector('[data-sohno="new"]');

  addBtn.onclick = (ev) => {
    ev.preventDefault();
    const count =
      area.querySelectorAll('[data-sohcanv="workspace"]').length + 1;

    const btn = document.createElement("a");
    btn.dataset.sohbtn = "workspace";
    btn.dataset.sohgroup = "workspace";
    btn.dataset.sohno = count;
    btn.href = `#w${count}`;
    btn.textContent = String(count);

    panel.insertBefore(btn, addBtn);

    const sec = document.createElement("section");
    sec.dataset.sohcanv = "workspace";
    sec.dataset.sohgroup = "workspace";
    sec.dataset.sohno = count;
    sec.textContent = `Sekcja #${count}`;

    area.appendChild(sec);
  };
});
