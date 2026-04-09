const usuarioLogueado = JSON.parse(localStorage.getItem('usuario'));

if (!usuarioLogueado || usuarioLogueado.rol !== 'ADMIN') {
    window.location.href = 'index.html';
}

const API_URL = 'http://localhost:8080/api/movimientos';
let calendar;

document.addEventListener('DOMContentLoaded', function() {
    const calendarEl = document.getElementById('calendar');

    calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        locale: 'es',
        eventClick: function(info) {
            abrirModalAdmin(info.event);
        },
        events: function(info, successCallback, failureCallback) {
            fetch(API_URL)
                .then(res => res.json())
                .then(data => {
                    const eventos = data.map(mov => ({
                        id: mov.id,
                        title: `${mov.descripcion} (${mov.importe.toFixed(2)}€)`,
                        start: mov.fecha,
                        color: mov.categoria === 'INGRESO' ? 'green' : 'red',
                        extendedProps: {
                            descripcion: mov.descripcion,
                            importe: mov.importe,
                            categoria: mov.categoria,
                            usuarioId: mov.usuarioId
                        }
                    }));
                    successCallback(eventos);
                })
                .catch(err => failureCallback(err));
        }
    });

    calendar.render();
    actualizarSaldoTotal();
});

async function actualizarSaldoTotal() {
    const res = await fetch(`${API_URL}/saldo`);
    const data = await res.json();
    const saldoElement = document.getElementById('saldoTotal');

    saldoElement.innerText = data.saldo.toFixed(2) + ' €';

    saldoElement.className = '';
    if (data.saldo > 0) saldoElement.classList.add('saldo-positivo');
    else if (data.saldo < 0) saldoElement.classList.add('saldo-negativo');
    else saldoElement.classList.add('saldo-neutro');
}

function abrirModalAdmin(evento) {
    document.getElementById('movimientoId').value = evento.id;
    document.getElementById('fechaInputAdmin').value = evento.startStr;
    document.getElementById('descInputAdmin').value = evento.extendedProps.descripcion;
    document.getElementById('importeInputAdmin').value = evento.extendedProps.importe;
    document.getElementById('catInputAdmin').value = evento.extendedProps.categoria;
    document.getElementById('movimientoUsuarioId').value = evento.extendedProps.usuarioId;

    document.getElementById('modalAdmin').style.display = 'block';
}

function cerrarModalAdmin() {
    document.getElementById('modalAdmin').style.display = 'none';
    document.getElementById('formAdmin').reset();
}

function mostrarNotificacion(mensaje) {
    const noti = document.getElementById('notificaciones');
    noti.innerText = mensaje;
    setTimeout(() => noti.innerText = '', 3000);
}

document.getElementById('formAdmin').addEventListener('submit', async (e) => {
    e.preventDefault();
    const id = document.getElementById('movimientoId').value;

    const datosModificados = {
        id: id,
        descripcion: document.getElementById('descInputAdmin').value,
        importe: parseFloat(document.getElementById('importeInputAdmin').value),
        categoria: document.getElementById('catInputAdmin').value,
        fecha: document.getElementById('fechaInputAdmin').value,
        usuarioId: document.getElementById('movimientoUsuarioId').value
    };

    const res = await fetch(`${API_URL}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(datosModificados)
    });

    if (res.ok) {
        mostrarNotificacion('Movimiento actualizado correctamente');
        cerrarModalAdmin();
        calendar.refetchEvents();
        actualizarSaldoTotal();
    }
});

document.getElementById('btnEliminar').addEventListener('click', async () => {
    const id = document.getElementById('movimientoId').value;

    if (confirm('¿Estás seguro de que deseas eliminar este movimiento permanentemente?')) {
        const res = await fetch(`${API_URL}/${id}`, {
            method: 'DELETE'
        });

        if (res.ok) {
            mostrarNotificacion('Movimiento eliminado');
            cerrarModalAdmin();
            calendar.refetchEvents();
            actualizarSaldoTotal();
        }
    }
});

// Lógica para Cerrar Sesión
document.getElementById('btnLogout').addEventListener('click', () => {
    localStorage.removeItem('usuario');
    window.location.href = 'index.html';
});