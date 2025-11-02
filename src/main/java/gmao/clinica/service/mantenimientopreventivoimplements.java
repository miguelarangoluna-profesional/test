/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gmao.clinica.service;

import gmao.clinica.dao.mantenimientopreventivoDAO;
import gmao.clinica.domain.mantenimientopreventivo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author miguelarcadioarangoluna
 */
@Service
public class mantenimientopreventivoimplements implements mantenimientopreventivoservice{

    @Autowired
    private mantenimientopreventivoDAO mandao;
    
    @Override
    @Transactional(readOnly = true)
    public List<mantenimientopreventivo> listarmantenimientopreventivo() {
        return (List<mantenimientopreventivo>) mandao.findAll();
    }

    @Override
    @Transactional
    public void guardarmantenimientopreventivo(mantenimientopreventivo mp) {
        mandao.save(mp);
    }

    @Override
    @Transactional
    public void eliminarmantenimientopreventivo(mantenimientopreventivo mp) {
        mandao.delete(mp);
    }

    @Override
    @Transactional(readOnly = true)
    public mantenimientopreventivo buscarmantenimientopreventivo(mantenimientopreventivo mp) {
        return mandao.findById(mp.getCodigo()).orElse(null);
    }

    @Override
    public List<Object[]> findEquipoCodigo(Integer codigo) {
        return mandao.findEquipoCodigo(codigo);
    }

    @Override
    public List<Object[]> findmantenimientopreventivo(Integer codigo, String fechareporte) {
        return mandao.findmantenimientopreventivo(codigo, fechareporte);
    }

    @Override
    public List<Object[]> findencuentraubicacion(int codigo, String frecuencia) {
        return mandao.findencuentraubicacion(codigo, frecuencia);
    }

    @Override
    public List<Object[]> findconsultaespecial() {
        return mandao.findconsultaespecial1();
    }

    
}
