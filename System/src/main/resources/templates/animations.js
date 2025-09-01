document.addEventListener('DOMContentLoaded', function() {
    // Add animation classes to elements
    animateElements();
    
    // Background animation for login/register pages
    const animationLayer = document.querySelector('.animation-layer');
    if (animationLayer) {
        animateBackground(animationLayer);
    }
});

function animateElements() {
    // Add animation to form inputs on focus
    const inputs = document.querySelectorAll('.form-control');
    inputs.forEach(input => {
        input.addEventListener('focus', function() {
            this.parentElement.classList.add('animate__animated', 'animate__pulse');
        });
        
        input.addEventListener('blur', function() {
            this.parentElement.classList.remove('animate__animated', 'animate__pulse');
        });
    });
    
    // Add animation to buttons
    const buttons = document.querySelectorAll('.btn');
    buttons.forEach(btn => {
        btn.addEventListener('mouseenter', function() {
            this.classList.add('animate__animated', 'animate__pulse');
        });
        
        btn.addEventListener('mouseleave', function() {
            this.classList.remove('animate__animated', 'animate__pulse');
        });
    });
    
    // Add animation to navigation items
    const navItems = document.querySelectorAll('.list-group-item');
    navItems.forEach(item => {
        item.addEventListener('mouseenter', function() {
            this.classList.add('animate__animated', 'animate__bounce');
        });
        
        item.addEventListener('mouseleave', function() {
            this.classList.remove('animate__animated', 'animate__bounce');
        });
    });
}

function animateBackground(layer) {
    let position = 0;
    setInterval(() => {
        position -= 1;
        layer.style.backgroundPosition = `${position}px ${position}px`;
    }, 50);
}