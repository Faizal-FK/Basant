const form = document.getElementById("medicineForm");
const tableBody = document.querySelector("#medicineTable tbody");

// Fetch and display medicines
async function loadMedicines() {
    const res = await fetch("/medicines");
    const medicines = await res.json();
    tableBody.innerHTML = "";
    medicines.forEach(med => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${med.id}</td>
            <td>${med.name}</td>
            <td>${med.price}</td>
            <td>${med.company}</td>
        `;
        tableBody.appendChild(row);
    });
}

// Add new medicine
form.addEventListener("submit", async (e) => {
    e.preventDefault();

    const data = {
        name: form.name.value,
        price: parseFloat(form.price.value),
        company: form.company.value
    };

    const res = await fetch("/medicines", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    if(res.ok){
        alert("Medicine added!");
        form.reset();
        loadMedicines();
    } else {
        alert("Error adding medicine");
    }
});

// Initial load
loadMedicines();
