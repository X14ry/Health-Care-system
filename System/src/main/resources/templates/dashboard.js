document.addEventListener('DOMContentLoaded', function() {
    // Toggle sidebar
    const menuToggle = document.getElementById('menu-toggle');
    if (menuToggle) {
        menuToggle.addEventListener('click', function(e) {
            e.preventDefault();
            document.getElementById('wrapper').classList.toggle('toggled');
        });
    }
    
    // Initialize tooltips
    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
    
    // Quick action buttons
    const newAppointmentBtn = document.getElementById('new-appointment-btn');
    if (newAppointmentBtn) {
        newAppointmentBtn.addEventListener('click', function() {
            alert('New appointment functionality would open here');
            // In a real app, this would open a modal or new page
        });
    }
    
    const newPatientBtn = document.getElementById('new-patient-btn');
    if (newPatientBtn) {
        newPatientBtn.addEventListener('click', function() {
            alert('New patient registration would open here');
        });
    }
    
    const newPrescriptionBtn = document.getElementById('new-prescription-btn');
    if (newPrescriptionBtn) {
        newPrescriptionBtn.addEventListener('click', function() {
            alert('New prescription form would open here');
        });
    }
    
    const generateReportBtn = document.getElementById('generate-report-btn');
    if (generateReportBtn) {
        generateReportBtn.addEventListener('click', function() {
            alert('Report generation would open here');
        });
    }
    
    // Simulate loading data
    simulateDataLoading();
    
    // Add animation to cards on hover
    const cards = document.querySelectorAll('.card');
    cards.forEach(card => {
        card.addEventListener('mouseenter', function() {
            this.classList.add('card-hover');
        });
        
        card.addEventListener('mouseleave', function() {
            this.classList.remove('card-hover');
        });
    });
    
    // Add animation to buttons
    const buttons = document.querySelectorAll('.btn');
    buttons.forEach(btn => {
        btn.classList.add('btn-hover-effect');
    });
});

function simulateDataLoading() {
    // Simulate loading data with a slight delay
    setTimeout(() => {
        // Randomize some numbers for the dashboard cards
        document.getElementById('total-patients').textContent = Math.floor(Math.random() * 2000) + 1000;
        document.getElementById('today-appointments').textContent = Math.floor(Math.random() * 50) + 10;
        document.getElementById('pending-prescriptions').textContent = Math.floor(Math.random() * 30) + 5;
        document.getElementById('urgent-cases').textContent = Math.floor(Math.random() * 10) + 1;
        
        // Add fade-in effect to the numbers
        const numbers = document.querySelectorAll('.card h2');
        numbers.forEach(num => {
            num.classList.add('fade-in');
        });
    }, 500);
}