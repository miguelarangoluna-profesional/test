/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */
function mostrarCampos() {
    var tipoEquipo = document.getElementById('tipo-equipo').value;
    var camposElectronico = document.getElementById('campos-electronico');
    var camposNoElectronico = document.getElementById('campos-no-electronico');

    camposElectronico.classList.add('hidden');
    camposNoElectronico.classList.add('hidden');

    if (tipoEquipo === 'electronico') {
        camposElectronico.classList.remove('hidden');
    } else if (tipoEquipo === 'no-electronico') {
        camposNoElectronico.classList.remove('hidden');
    }
}


//let nombre = prompt("digite su nombre");
//document.write(nombre);
