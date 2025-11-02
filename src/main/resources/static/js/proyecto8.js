/*function evento() {
    var nombre = document.getElementById("nombre").value;
    var apellido = document.getElementById("apellido").value;
    var correo = document.getElementById("correo").value;
    if (nombre == '') {
        alert("Debe digitar el campo nombre");
    } else if (apellido == '') {
        alert("Debe digitar el campo apellido");
    } else if (correo == '') {
        alert("Debe digitar el campo correo");
    } else {
        alert('Bienvenido señor '+nombre+' '+apellido+' '+correo);
    }
}
*/

setInterval(mostrarfecha,1000);


function mostrarfecha(){
    var fecha = new Date();
    var hora = fecha.getHours();
    var minutos = fecha.getMinutes();
    var segundos = fecha.getSeconds();
    if(minutos<10){
        minutos = "0"+minutos;
    }if(segundos <10){
        segundos="0"+segundos;
    }
    var mensajefecha= hora+" : "+minutos+" : "+segundos;
    document.getElementById("fecha").innerHTML=mensajefecha;
}



document.getElementById("formulario").addEventListener("submit",
function (event) {
    event.preventDefault(); // Evita que el formulario se envíe de forma predeterminada

    // Obtener los valores de los campos
    const nombre = document.getElementById("nombre").value;
    alert('el nombre es' + nombre);
    //  const edad = parseInt(document.getElementById("edad").value, 10);

    // Procesar los datos
    // Por ejemplo, puedes imprimirlos en la consola o mostrarlos en algún elemento del DOM
    console.log("Nombre: " + nombre);
    // console.log("Edad: " + edad);

    // Otra opción sería mostrar los datos en una alerta:
    // alert("Nombre: " + nombre + ", Edad: " + edad);

    // También puedes realizar otras operaciones o enviar los datos al servidor mediante una solicitud AJAX, etc.
}
);


