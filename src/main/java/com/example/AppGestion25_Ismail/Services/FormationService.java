package com.example.AppGestion25_Ismail.Services;

import com.example.AppGestion25_Ismail.Entity.Formation;
import com.example.AppGestion25_Ismail.Repository.FormationRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FormationService {

    @Autowired
    private FormationRepos formationRepos;

    public List<Formation> getAllFormation() {
        return formationRepos.findAll();
    }

    public Optional<Formation> getFormationById(Long id) {
        return formationRepos.findById(id);
    }

    public Formation saveFormation(Formation formation) {
        return formationRepos.save(formation);
    }

    public void deleteFormation(Long id) {
        formationRepos.deleteById(id);
    }

    public Formation updateFormation(Long id, Formation newFormationData) {
        return formationRepos.findById(id).map(formation -> {
            formation.setTitre(newFormationData.getTitre());
            formation.setNbr_heures(newFormationData.getNbr_heures());
            return formationRepos.save(formation);
        }).orElse(null);
    }
}
