const API_ORIGIN = "https://6aea96643d3dd3d37be6cb9a.mockapi.io";
const API_URL = `${API_ORIGIN}/api/v1`;

let all_users = [];

async function fetchClubs() {
  const response = await fetch(`${API_URL}/users`);
  all_users = await response.json();
  console.log(all_users);
  for (let user of all_users) {
    console.log(user)
    console.log(all_users)
    document.getElementById("users").innerHTML +=
      `<div class='club_card' data-id='${club["id"]}'>
        <img src='${club["avatar"]}' alt='${club["name"]}'>
        <h3>${club["name"]}</h3>
        <p>${club["description"]}</p>
        <div style="display: flex; gap: 20px;">
        <a class='card_edit_button' href='edit_club.html?id=${club["id"]}'>Edit</a>
        <a class='card_edit_button' href='../users/view_user.html?id=${club["id"]}&name=${encodeURIComponent(club["name"])}'>Club Members</a>
        </div>
      </div>`;
  }

  document.getElementById("clubs").innerHTML +=
    `<a href='new_club.html' class='club_card add_card' aria-label='Create a new club'>
      <span class='plus'>+</span>
      <span class='add_label'>Add a new club</span>
    </a>`;
}

document.getElementById('clubs').addEventListener('click', (event) => {
  const card = event.target.closest('.club_card[data-id]');
  if (!card || event.target.closest('.card_edit_button')) return;
  
  window.location.href = `club.html?id=${card.dataset.id}`;
});

fetchClubs();
