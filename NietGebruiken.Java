document.addEventListener("DOMContentLoaded", function () {
    const Opleiding = document.getElementById("playsound");
    const ContactDataSchool = document.getElementById("playsound2");
    const link3 = document.getElementById("playsound3");
    const audio = document.getElementById("HoverAudio");

    Opleiding.addEventListener("click", function (event) {
        event.preventDefault();
        audio.play();
        const DelayT = 700;

        setTimeout(function () {
            window.location.href = "";
        }, DelayT);
    });

    ContactDataSchool.addEventListener("click", function (event) {
        event.preventDefault();
        audio.play();
        const DelayT = 700;

        setTimeout(function () {
            window.location.href = "ContactgegevensSchool.html";
        }, DelayT);
    });

    link3.addEventListener("click", function (event) {
        event.preventDefault();
        audio.play();
        const DelayT = 700;

        setTimeout(function () {
            window.location.href = "";
        }, DelayT);
    });
});