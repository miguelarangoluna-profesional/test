function actualizahora(){
    var fecha = new Date();
    var hora = fecha.getHours();
    var minuto = fecha.getMinutes();
    var segundo = fecha.getSeconds();
    if(hora<10){
        hora ="0"+hora;
    }if(segundo<10){
        segundo = "0"+segundo;
    }
    var actualizaidhora = hora+" : "+minuto+" : "+segundo;
    document.getElementById("hora").innerHTML=actualizaidhora;
}

setInterval (actualizahora,1000);