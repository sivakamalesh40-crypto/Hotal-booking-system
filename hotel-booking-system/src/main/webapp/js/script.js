// script.js
// Common JS for Hotel Booking System

document.addEventListener("DOMContentLoaded", function() {

    // Optional custom JavaScript (currently empty - you can add date validation or other features here)
    console.log("Hotel Booking System loaded");

    // ===== Login / Register Form Validation =====
    const forms = document.querySelectorAll("form");

    forms.forEach(form => {
        form.addEventListener("submit", function(e) {
            const inputs = form.querySelectorAll("input[required]");
            let valid = true;

            inputs.forEach(input => {
                if (!input.value.trim()) {
                    valid = false;
                    input.style.border = "2px solid red";
                } else {
                    input.style.border = "1px solid #ccc";
                }
            });

            if (!valid) {
                e.preventDefault();
                alert("Please fill all required fields!");
            }
        });
    });

    // ===== Booking Date Validation =====
    const bookingForm = document.querySelector("form[th\\:action*='/booking/confirm']");
    if (bookingForm) {
        bookingForm.addEventListener("submit", function(e) {
            const checkIn = bookingForm.querySelector("input[name='checkIn']").value;
            const checkOut = bookingForm.querySelector("input[name='checkOut']").value;

            if (new Date(checkIn) >= new Date(checkOut)) {
                e.preventDefault();
                alert("Check-Out date must be after Check-In date!");
            }
        });
    }

    // ===== Smooth Scroll for links =====
    const links = document.querySelectorAll("a[href^='#']");
    links.forEach(link => {
        link.addEventListener("click", function(e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute("href"));
            if (target) target.scrollIntoView({ behavior: "smooth" });
        });
    });

    // ===== Simple Table Row Hover Effect =====
    const tables = document.querySelectorAll("table");
    tables.forEach(table => {
        const rows = table.querySelectorAll("tr");
        rows.forEach(row => {
            row.addEventListener("mouseenter", () => row.style.backgroundColor = "#f1f1f1");
            row.addEventListener("mouseleave", () => row.style.backgroundColor = "white");
        });
    });

});
