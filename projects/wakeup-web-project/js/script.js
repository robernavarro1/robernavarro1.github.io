// Phrase of the day (index.html): changes the text when the button is clicked
const phrases = [
  '"Every morning is a new chance to begin again."',
  '"Breathe in calm, breathe out stress."',
  '"Small daily habits create big changes."',
  '"Take care of your body. It is the only place you have to live."',
  '"Peace begins with a single breath."'
];
let phraseIndex = 0;

function newPhrase() {
  phraseIndex = (phraseIndex + 1) % phrases.length;
  document.getElementById("phrase").textContent = phrases[phraseIndex];
}

// FAQ (page2.html): shows or hides an answer when its question is clicked
function toggleAnswer(id) {
  document.getElementById(id).classList.toggle("hidden");
}

// Contact form (page2.html): shows a thank-you message instead of reloading the page
function sendForm(event) {
  event.preventDefault();
  const name = document.getElementById("name").value;
  document.getElementById("formMsg").textContent =
    "Thank you, " + name + "! We will contact you soon.";
  return false;
}
