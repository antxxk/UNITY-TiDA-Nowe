document.addEventListener("DOMContentLoaded", () => {
  const linkTag = document.querySelector("link[rel='stylesheet']");
  const styles = [
    { name: "default", file: "default.css" },
    { name: "red", file: "red.css" },
    { name: "green", file: "lime.css" },
  ];

  const container = document.createElement("div");
  container.id = "styleSwitcher";
  Object.assign(container.style, {
    position: "fixed",
    bottom: "10px",
    left: "50%",
    transform: "translateX(-50%)",
    background: "#eee",
    padding: "10px",
    border: "1px solid #333",
    borderRadius: "5px",
    zIndex: 9999,
  });

  styles.forEach((s) => {
    const btn = document.createElement("button");
    btn.textContent = s.name;
    btn.style.margin = "0 5px";
    btn.onclick = () => {
      linkTag.href = `ui/${s.file}`;
      console.log("Styl zmieniony na:", s.file);
    };
    container.appendChild(btn);
  });

  document.body.appendChild(container);
});
