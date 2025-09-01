document.addEventListener('DOMContentLoaded', function() {
    // Login Form Validation
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', function(event) {
            event.preventDefault();
            event.stopPropagation();
            
            if (loginForm.checkValidity()) {
                // Simulate login process
                const email = document.getElementById('email').value;
                const password = document.getElementById('password').value;
                
                // Check credentials (in a real app, this would be an API call)
                if (email && password) {
                    // Store user data in sessionStorage
                    const userType = determineUserType(email);
                    sessionStorage.setItem('loggedIn', 'true');
                    sessionStorage.setItem('userEmail', email);
                    sessionStorage.setItem('userType', userType);
                    
                    // Redirect to dashboard
                    window.location.href = 'dashboard.html';
                } else {
                    alert('Invalid email or password. Please try again.');
                }
            }
            
            loginForm.classList.add('was-validated');
        }, false);
    }
    
    // Registration Form Validation
    const registerForm = document.getElementById('registerForm');
    if (registerForm) {
        registerForm.addEventListener('submit', function(event) {
            event.preventDefault();
            event.stopPropagation();
            
            // Check password match
            const password = document.getElementById('password').value;
            const confirmPassword = document.getElementById('confirmPassword').value;
            if (password !== confirmPassword) {
                document.getElementById('confirmPassword').setCustomValidity("Passwords don't match");
            } else {
                document.getElementById('confirmPassword').setCustomValidity('');
            }
            
            if (registerForm.checkValidity()) {
                // Simulate registration process
                const email = document.getElementById('email').value;
                const userType = document.getElementById('userType').value;
                
                // Store user data in localStorage (simulating database)
                const users = JSON.parse(localStorage.getItem('users')) || [];
                const userExists = users.some(user => user.email === email);
                
                if (!userExists) {
                    users.push({
                        firstName: document.getElementById('firstName').value,
                        lastName: document.getElementById('lastName').value,
                        email: email,
                        password: password,
                        userType: userType
                    });
                    
                    localStorage.setItem('users', JSON.stringify(users));
                    
                    // Store in session for immediate login
                    sessionStorage.setItem('loggedIn', 'true');
                    sessionStorage.setItem('userEmail', email);
                    sessionStorage.setItem('userType', userType);
                    
                    // Redirect to dashboard
                    window.location.href = 'dashboard.html';
                } else {
                    alert('User with this email already exists.');
                }
            }
            
            registerForm.classList.add('was-validated');
        }, false);
    }
    
    // Check if user is logged in when accessing dashboard
    if (window.location.pathname.includes('dashboard.html')) {
        const isLoggedIn = sessionStorage.getItem('loggedIn');
        if (!isLoggedIn) {
            window.location.href = 'index.html';
        } else {
            // Set user name in dashboard
            const userNameElement = document.getElementById('user-name');
            if (userNameElement) {
                const users = JSON.parse(localStorage.getItem('users')) || [];
                const currentUser = users.find(user => user.email === sessionStorage.getItem('userEmail'));
                if (currentUser) {
                    userNameElement.textContent = `${currentUser.firstName} ${currentUser.lastName}`;
                }
            }
            
            // Adjust UI based on user type
            adjustUIForUserType();
        }
    }
    
    // Logout functionality
    const logoutLinks = document.querySelectorAll('[href="index.html"]');
    logoutLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            sessionStorage.removeItem('loggedIn');
            sessionStorage.removeItem('userEmail');
            sessionStorage.removeItem('userType');
            window.location.href = 'index.html';
        });
    });
});

function determineUserType(email) {
    // In a real app, this would check against the database
    if (email.includes('admin@')) return 'admin';
    if (email.includes('doctor@')) return 'doctor';
    if (email.includes('staff@')) return 'staff';
    return 'patient';
}

function adjustUIForUserType() {
    const userType = sessionStorage.getItem('userType');
    const sidebarItems = document.querySelectorAll('.list-group-item');
    const quickActions = document.querySelectorAll('.card-body .btn');
    
    switch(userType) {
        case 'admin':
            // Admin can see everything
            break;
        case 'doctor':
            // Doctors can't manage staff
            document.getElementById('staff-link').style.display = 'none';
            document.getElementById('reports-link').style.display = 'none';
            break;
        case 'staff':
            // Staff can't manage other staff or see reports
            document.getElementById('staff-link').style.display = 'none';
            document.getElementById('reports-link').style.display = 'none';
            break;
        case 'patient':
            // Patients can only see their appointments and prescriptions
            sidebarItems.forEach(item => {
                if (!item.id.includes('patients-link') && !item.id.includes('appointments-link') && 
                    !item.id.includes('prescriptions-link') && !item.id.includes('dashboard-link')) {
                    item.style.display = 'none';
                }
            });
            
            // Hide quick actions
            quickActions.forEach(btn => {
                if (!btn.id.includes('new-appointment-btn')) {
                    btn.style.display = 'none';
                }
            });
            
            // Change text for patient
            document.getElementById('patients-link').querySelector('i').className = 'bi bi-person me-2';
            document.getElementById('patients-link').textContent = 'My Profile';
            break;
    }
}