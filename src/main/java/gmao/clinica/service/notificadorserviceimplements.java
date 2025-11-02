/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.notifacadorDAO;
import gmao.clinica.domain.notificador;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class notificadorserviceimplements implements notificadorservice {

    @Autowired
    private notifacadorDAO notidao;
    
    @Override
    @Transactional(readOnly = true)
    public List<notificador> listarnotificador() {
        return (List<notificador>) notidao.findAll();
    }

    @Override
    @Transactional
    public void guardarnotificador(notificador noti) {
        notidao.save(noti);
    }

    @Override
    @Transactional
    public void eliminarnotificador(notificador noti) {
        notidao.delete(noti);
    }

    @Override
    @Transactional(readOnly = true)
    public notificador buscarnotificador(notificador noti) {
        return notidao.findById(noti.getCodigo()).orElse(null);
    }
    
    @Override
    @Transactional
    public void guardarlistanotificador(List<notificador> noti) {
        notidao.saveAll(noti);
    }

    @Override
    @Transactional
    public List<Object[]> buscardescripoequipocodigocronogramacodigoequipo(int descripcionequipo) {
        return notidao.finddescripcionequipocodigocronogramaycodigoequipo(descripcionequipo);
    }

    @Override
    @Transactional
    public List<Object[]> estadonotificaciones() {
        return notidao.findconsultaestadonotificaciones();
    }
    
    
}
