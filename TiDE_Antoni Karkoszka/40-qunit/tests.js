QUnit.module("Workspaces");

QUnit.test("Tworzenie kolejnej przestrzeni", (assert) => {
  const nav = document.getElementById("workspaceNav");
  const content = document.getElementById("content");

  const plusBtn = nav.querySelector('[data-sohno="new"]');
  assert.ok(plusBtn, "Przycisk + istnieje");

  plusBtn.click();

  const newBtn = nav.querySelector('[data-sohno="3"]');
  const newSection = content.querySelector('[data-sohno="3"]');

  assert.ok(newBtn, "Dodano nowy przycisk");
  assert.ok(newSection, "Dodano nową sekcję");
  assert.strictEqual(
    newBtn.textContent.trim(),
    "3",
    "Nadano poprawny numer przycisku"
  );
  assert.ok(
    newSection.textContent.includes("3"),
    "Sekcja ma prawidłową etykietę"
  );
});

QUnit.module("CSS Switcher");

QUnit.test("Przełączanie arkuszy stylów", (assert) => {
  const linkTag = document.querySelector("link[rel='stylesheet']");
  const buttons = document.querySelectorAll("#styleSwitcher button");

  buttons[1].click();
  assert.ok(linkTag.href.includes("red.css"), "Załadowano red.css");

  buttons[2].click();
  assert.ok(linkTag.href.includes("lime.css"), "Załadowano lime.css");
});
