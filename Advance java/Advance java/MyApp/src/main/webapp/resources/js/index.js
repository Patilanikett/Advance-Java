
function validateForm() {

    let name = document.getElementById("name").value.trim();
    let password = document.getElementById("password").value;
    let course = document.getElementById("course").value;
    let email = document.getElementById("email").value.trim();
    let age = document.getElementById("age").value;

    let branch = document.querySelector('input[name="branch"]:checked');
    let gender = document.querySelector('input[name="gender"]:checked');

    // Name Validation
    if (name === "") {
        alert("Please Enter Name");
        return false;
    }

    if (!/^[A-Za-z ]+$/.test(name)) {
        alert("Name should contain only letters");
        return false;
    }

    // Password Validation
    if (password === "") {
        alert("Please Enter Password");
        return false;
    }

    if (password.length < 6) {
        alert("Password must contain at least 6 characters");
        return false;
    }

    // Course Validation
    if (course === "") {
        alert("Please Select Course");
        return false;
    }

    // Branch Validation
    if (branch === null) {
        alert("Please Select Branch");
        return false;
    }

    // Email Validation
    let emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (!emailPattern.test(email)) {
        alert("Please Enter Valid Email");
        return false;
    }

    // Gender Validation
    if (gender === null) {
        alert("Please Select Gender");
        return false;
    }

    // Age Group Validation
    if (age === "") {
        alert("Please Select Age Group");
        return false;
    }

    alert("Registration Successful!");

    window.location.href = "Login.html";

    return false;
}
