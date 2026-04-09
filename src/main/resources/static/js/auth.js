const API_URL = 'http://localhost:8080/api/auth';

// Lógica de Login
document.getElementById('loginForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('loginUser').value;
    const password = document.getElementById('loginPass').value;

    const respuesta = await fetch(`${API_URL}/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    });

    if (respuesta.ok) {
        const usuario = await respuesta.json();
        // Guardamos los datos del usuario en el navegador para saber quién está logueado
        localStorage.setItem('usuario', JSON.stringify(usuario));

        // Redirigimos según el rol
        if (usuario.rol === 'ADMIN') {
            window.location.href = 'admin.html';
        } else {
            window.location.href = 'user.html';
        }
    } else {
        alert('Usuario o contraseña incorrectos');
    }
});

// Lógica de Registro
document.getElementById('registroForm')?.addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('regUser').value;
    const password = document.getElementById('regPass').value;
    const rol = document.getElementById('regRol').value;

    const respuesta = await fetch(`${API_URL}/registro`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password, rol })
    });

    if (respuesta.ok) {
        alert('Usuario creado con éxito. Ya puedes iniciar sesión.');
        document.getElementById('registroForm').reset();
    } else {
        alert('Error al registrar: Es posible que el nombre de usuario ya exista.');
    }
});