const buttons = document.querySelectorAll('.rev');
buttons.forEach(btn => {
    btn.addEventListener('click', () => {
        const reviewCont = btn.nextElementSibling; // assumes review-cont is right after the button
        if (reviewCont.style.display === 'none' || reviewCont.style.display === '') {
            reviewCont.style.display = 'block';
        } else {
            reviewCont.style.display = 'none';
        }
    });
});