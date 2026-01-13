const API_URL = "/medicines"; // same backend

// Load medicines on page load
window.onload = fetchMedicines;

function fetchMedicines() {
    fetch(API_URL)
        .then(res => res.json())
        .then(data => {
            const list = document.getElementById("medicineList");
            list.innerHTML = "";
            data.forEach(med => {
                const li = document.createElement("li");
                li.textContent = med.name + " - ₹" + med.price;
                list.appendChild(li);
            });
        });
}

function addMedicine() {
    const name = document.getElementById("name").value;
    const price = document.getElementById("price").value;

    fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ name, price })
    })
    .then(() => {
        fetchMedicines();
        document.getElementById("name").value = "";
        document.getElementById("price").value = "";
    });
}
