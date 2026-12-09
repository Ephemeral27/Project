const screens = ["loginScreen", "activitiesScreen", "difficultyScreen", "diceScreen", "estimationScreen"];
let currentLevel = "easy";
let diceValues = [];
let score = 0;
let tries = 5;
let target = 0;
let estimate = 50;
let studentName = "";

function showScreen(id) {
  screens.forEach(screen => document.getElementById(screen).classList.toggle("hidden", screen !== id));
}
function setFeedback(id, message, good = false) {
  const el = document.getElementById(id);
  el.textContent = message;
  el.className = `feedback ${good ? "good" : "bad"}`;
}

document.getElementById("loginForm").addEventListener("submit", event => {
  event.preventDefault();
  const student = document.getElementById("studentId").value.trim();
  const classroom = document.getElementById("classroomId").value.trim();
  if (!student || !classroom) return;
  studentName = student;
  document.getElementById("studentGreeting").textContent = `Welcome, ${studentName}! Select a game to get started.`;
  showScreen("activitiesScreen");
});
document.getElementById("brandHome").addEventListener("click", event => {
  event.preventDefault();
  showScreen("loginScreen");
});
document.getElementById("logoutButton").addEventListener("click", () => showScreen("loginScreen"));
document.getElementById("openRecognition").addEventListener("click", () => showScreen("difficultyScreen"));
document.getElementById("openEstimation").addEventListener("click", startEstimation);
document.querySelectorAll("[data-screen]").forEach(button => button.addEventListener("click", () => showScreen(button.dataset.screen)));

document.querySelectorAll("[data-level]").forEach(button => {
  button.addEventListener("click", () => {
    currentLevel = button.dataset.level;
    score = 0; tries = 5; diceValues = [];
    updateStats();
    document.getElementById("diceGrid").innerHTML = '<div class="die">?</div>'.repeat(4);
    document.getElementById("diceAnswer").value = "";
    setFeedback("diceFeedback", "");
    showScreen("diceScreen");
    rollDice();
  });
});

function updateStats() {
  document.getElementById("score").textContent = score;
  document.getElementById("tries").textContent = tries;
}
function rollDice() {
  const max = currentLevel === "easy" ? 3 : currentLevel === "medium" ? 6 : 9;
  diceValues = Array.from({length: 4}, () => Math.floor(Math.random() * max) + 1);
  document.getElementById("diceGrid").innerHTML = diceValues.map(value => `<div class="die">${value}</div>`).join("");
  document.getElementById("diceAnswer").value = "";
  setFeedback("diceFeedback", "Add the four dice and enter your answer.");
}
document.getElementById("rollDice").addEventListener("click", rollDice);
document.getElementById("answerForm").addEventListener("submit", event => {
  event.preventDefault();
  if (!diceValues.length || tries <= 0) return;
  const answer = Number(document.getElementById("diceAnswer").value);
  const total = diceValues.reduce((sum, value) => sum + value, 0);
  if (answer === total) {
    score += 1;
    setFeedback("diceFeedback", "Correct! Great job! Roll again for another question.", true);
  } else {
    tries -= 1;
    setFeedback("diceFeedback", `Not quite. The correct total was ${total}. ${tries} tries left.`);
  }
  updateStats();
  if (tries === 0) setFeedback("diceFeedback", `Game over! Your score was ${score}. Choose a difficulty to play again.`);
});

function updateMarker() {
  const marker = document.getElementById("marker");
  marker.style.left = `${estimate}%`;
  marker.setAttribute("aria-valuenow", estimate);
  document.getElementById("estimateValue").textContent = estimate;
}
function newTarget() {
  target = Math.floor(Math.random() * 99) + 1;
  estimate = 50;
  document.getElementById("targetNumber").textContent = target;
  setFeedback("estimateFeedback", "");
  updateMarker();
}
function startEstimation() {
  showScreen("estimationScreen");
  newTarget();
}
function moveEstimate(amount) {
  estimate = Math.max(0, Math.min(100, estimate + amount));
  updateMarker();
}
document.getElementById("moveLeft").addEventListener("click", () => moveEstimate(-1));
document.getElementById("moveRight").addEventListener("click", () => moveEstimate(1));
document.getElementById("marker").addEventListener("keydown", event => {
  if (event.key === "ArrowLeft") moveEstimate(-1);
  if (event.key === "ArrowRight") moveEstimate(1);
});
document.getElementById("numberLine").addEventListener("click", event => {
  if (event.target.id === "marker") return;
  const rect = event.currentTarget.getBoundingClientRect();
  estimate = Math.round(Math.max(0, Math.min(100, (event.clientX - rect.left) / rect.width * 100)));
  updateMarker();
});
document.getElementById("checkEstimate").addEventListener("click", () => {
  const difference = Math.abs(target - estimate);
  if (difference === 0) setFeedback("estimateFeedback", "Perfect! You found the exact number!", true);
  else if (difference <= 5) setFeedback("estimateFeedback", `Very close! You were ${difference} away.`, true);
  else setFeedback("estimateFeedback", `Good try! You were ${difference} away. Move the marker and try again.`);
});
document.getElementById("newTarget").addEventListener("click", newTarget);
