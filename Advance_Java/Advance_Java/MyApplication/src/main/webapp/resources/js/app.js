
function validate() {

    // Student Name Validation

    if (document.studform.txtStudentName.value == "") {

        alert("Please Enter Student Name");

        return false;
    }


    // Student Password Validation

    if (document.studform.txtStudentPass.value == "") {

        alert("Please Enter Student Password");

        return false;
    }


    // Student Email Validation

    if (document.studform.txtStudentEmail.value == "") {

        alert("Please Enter Student EmailId");

        return false;
    }


    // Gender Validation

    if ((document.studform.gender[0].checked == false) &&
        (document.studform.gender[1].checked == false)) {

        alert("Please Select Gender");

        return false;
    }


    // Age Group Validation

    if (document.studform.age.value == "") {

        alert("Please Select Age Group");

        return false;
    }


    // Terms and Conditions Validation

    if (document.studform.terms.checked == false) {

        alert("Please Accept Terms and Conditions");

        return false;
    }


    // All Validation Successful

    return true;

}
