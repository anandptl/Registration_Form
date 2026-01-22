const form = document.getElementById("regForm");
const submitBtn = document.getElementById("submitBtn");
const topError = document.getElementById("formError");

const country = document.getElementById("country");
const state = document.getElementById("state");
const city = document.getElementById("city");
const password = document.getElementById("password");
const strength = document.getElementById("strength");
const confirmPass = document.getElementById("confirmPass");
const fname = document.getElementById("fname");
const lname = document.getElementById("lname");
const email = document.getElementById("email");
const phone = document.getElementById("phone");
const terms = document.getElementById("terms");

const fnameErr = document.getElementById("fnameErr");
const lnameErr = document.getElementById("lnameErr");
const emailErr = document.getElementById("emailErr");
const phoneErr = document.getElementById("phoneErr");
const genderErr = document.getElementById("genderErr");
const confirmErr = document.getElementById("confirmErr");
const termsErr = document.getElementById("termsErr");
const successMsg = document.getElementById("successMsg");



const states = {
    India: ["UP", "MP"],
    USA: ["California", "Texas"]
};

const cities = {
    UP: ["Noida", "Ghaziabad"],
    MP: ["Bhopal", "Indore"],
    California: ["Los Angeles", "San Diego"],
    Texas: ["Dallas", "Austin"]
};

country.addEventListener("change", () => {
    state.innerHTML = "<option value=''>Select State</option>";
    city.innerHTML = "<option value=''>Select City</option>";

    if (states[country.value]) {
        states[country.value].forEach(s => {
            state.innerHTML += `<option value="${s}">${s}</option>`;
        });
    }
});

state.addEventListener("change", () => {
    city.innerHTML = "<option value=''>Select City</option>";

    if (cities[state.value]) {
        cities[state.value].forEach(c => {
            city.innerHTML += `<option value="${c}">${c}</option>`;
        });
    }
});


password.addEventListener("input", () => {
    const val = password.value;

    if (!val) {
        strength.textContent = "";
    }
    else if (val.length < 6) {
        strength.textContent = "Weak";
        strength.style.color = "red";
    }
    else if (val.length < 10) {
        strength.textContent = "Medium";
        strength.style.color = "orange";
    }
    else {
        strength.textContent = "Strong";
        strength.style.color = "green";
    }
});


form.addEventListener("input", validateForm);

function validateForm() {
    let valid = true;
    topError.textContent = "";

    // First Name
    if (!fname.value) {
        fnameErr.textContent = "Required";
        valid = false;
    } else fnameErr.textContent = "";

    // Last Name
    if (!lname.value) {
        lnameErr.textContent = "Required";
        valid = false;
    } else lnameErr.textContent = "";

    // Email
    if (!email.value) {
        emailErr.textContent = "Required";
        valid = false;
    } else emailErr.textContent = "";

    // Phone
    if (!phone.value) {
        phoneErr.textContent = "Required";
        valid = false;
    } else phoneErr.textContent = "";

    // Gender
    if (!document.querySelector("input[name='gender']:checked")) {
        genderErr.textContent = "Required";
        valid = false;
    } else genderErr.textContent = "";

    // Password
    if (!password.value) {
        confirmErr.textContent = "Password required";
        confirmErr.style.color = "red";
        valid = false;
    }

    if (!confirmPass.value) {
        confirmErr.textContent = "Password required";
        confirmErr.style.color = "red";
        valid = false;
    }

    if (!confirmPass.value) {
        confirmErr.textContent = "";
    }
    else if (password.value == confirmPass.value) {
        confirmErr.textContent = "Password matched";
        confirmErr.style.color = "green";
    }
    else {
        confirmErr.textContent = "Password not matched";
        confirmErr.style.color = "red";
        valid = false;
    }


    // Terms & Conditions
    if (!terms.checked) {
        termsErr.textContent = "Required";
        valid = false;
    } else termsErr.textContent = "";

    // TOP ERROR
    if (!valid) {
        topError.textContent = "Please fill all required fields";
    }

    submitBtn.disabled = !valid;
}


form.addEventListener("submit", e => {
    e.preventDefault();

    topError.textContent = "";
    successMsg.textContent =
        "Registration Successful! Your profile has been submitted successfully.";

    form.reset();
    submitBtn.disabled = true;
    strength.textContent = "";
});
