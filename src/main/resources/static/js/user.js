const usuarioLogueado = JSON.parse(localStorage.getItem('usuario'));

if (!usuarioLogueado || usuarioLogueado.rol !== 'BASICO') {
    window.location.href = 'index.html';
}

const API_URL = 'http://localhost:8080/api/movimientos';
let calendar;

document.addEventListener('DOMContentLoaded', function() {
    const calendarEl = document.getElementById('calendar');

    calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        locale: 'es',
        dateClick: function(info) {
            abrirModal(info.dateStr);
        },
        events: function(info, successCallback, failureCallback) {
            fetch(`${API_URL}/usuario/${usuarioLogueado.id}`)
                .then(res => res.json())
                .then(data => {
                    const eventos = data.map(mov => ({
                        id: mov.id,
                        title: `${mov.descripcion} (${mov.importe.toFixed(2)}€)`,
                        start: mov.fecha,
                        color: mov.categoria === 'INGRESO' ? 'green' : 'red'
                    }));
                    successCallback(eventos);
                })
                .catch(err => failureCallback(err));
        }
    });

    calendar.render();
    actualizarSaldo();
});

async function actualizarSaldo() {
    const res = await fetch(`${API_URL}/saldo/${usuarioLogueado.id}`);
    const data = await res.json();
    const saldoElement = document.getElementById('saldoUsuario');

    saldoElement.innerText = data.saldo.toFixed(2) + ' €';

    saldoElement.className = '';
    if (data.saldo > 0) saldoElement.classList.add('saldo-positivo');
    else if (data.saldo < 0) saldoElement.classList.add('saldo-negativo');
    else saldoElement.classList.add('saldo-neutro');
}

function abrirModal(fecha) {
    document.getElementById('fechaInput').value = fecha;
    document.getElementById('modalMovimiento').style.display = 'block';
}

function cerrarModal() {
    document.getElementById('modalMovimiento').style.display = 'none';
    document.getElementById('formMovimiento').reset();
}

function mostrarNotificacion(mensaje) {
    const noti = document.getElementById('notificaciones');
    noti.innerText = mensaje;
    setTimeout(() => noti.innerText = '', 3000);
}

document.getElementById('formMovimiento').addEventListener('submit', async (e) => {
    e.preventDefault();

    const nuevoMovimiento = {
        descripcion: document.getElementById('descInput').value,
        importe: parseFloat(document.getElementById('importeInput').value),
        categoria: document.getElementById('catInput').value,
        fecha: document.getElementById('fechaInput').value,
        usuarioId: usuarioLogueado.id
    };

    const res = await fetch(API_URL, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nuevoMovimiento)
    });

    if (res.ok) {
        mostrarNotificacion('Movimiento guardado con éxito');
        cerrarModal();
        calendar.refetchEvents();
        actualizarSaldo();
    }
});

// Lógica para Cerrar Sesión
document.getElementById('btnLogout').addEventListener('click', () => {
    localStorage.removeItem('usuario');
    window.location.href = 'index.html';
});