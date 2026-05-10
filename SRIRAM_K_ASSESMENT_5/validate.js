function validateForm() {
    var name = document.getElementById("fullname").value;
    if (name === "") {
        alert("Please enter your full name.");
        return false;
    }
    return true;
}
function validateEmail() {
    var email = document.getElementById("email").value;
    var emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email) && email.size < 10) {
        alert("Please enter a valid email address.");
        return false;
    }
    return true;
}

function validateYear() {
    var year = document.getElementById("year").value;
    var currentYear = new Date().getFullYear();
    if (currentYear-year >17 || currentYear-year==0) {
        alert("Please enter a valid year of birth.");
        return false;
    }
    return true;
}