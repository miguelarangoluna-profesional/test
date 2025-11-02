package gmao.clinica.service;

import gmao.clinica.dao.relacioncronosistDAO;
import gmao.clinica.domain.relacioncronosist;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



@Service
public class relacioncronosistServiceimplements implements relacioncronosistService {

    @Autowired
    private relacioncronosistDAO rcdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<relacioncronosist> listarcronosistema() {
        return (List<relacioncronosist>) rcdao.findAll();
    }

    @Override
    @Transactional
    public void guardarcronogramasistema(relacioncronosist rcs) {
        rcdao.save(rcs);
    }

    @Override
    @Transactional
    public void eliminarcronogramasistema(relacioncronosist rcs) {
        rcdao.delete(rcs);
    }

    @Override
    @Transactional(readOnly = true)
    public relacioncronosist buscarcronogramasistema(relacioncronosist rcs) {
        return rcdao.findById(rcs.getCodigo()).orElse(null);
    }

    @Override
    public List<Object[]> listarelacioncronogramasistema() {
        return rcdao.listarelacioncronogramasistema();
    }
    
}
