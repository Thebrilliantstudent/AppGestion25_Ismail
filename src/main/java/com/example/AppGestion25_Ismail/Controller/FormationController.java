package com.example.AppGestion25_Ismail.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.example.AppGestion25_Ismail.Entity.Formation;
import com.example.AppGestion25_Ismail.Services.FormationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/Formation")
public class FormationController {
    @Autowired
    private FormationService FormationService;

    @GetMapping
    public List<Formation> getAllFormation() {
        return FormationService.getAllFormation();
    }

    @GetMapping("/{id}")
    public Optional<Formation> getFormationById(@PathVariable Long id) {
        return FormationService.getFormationById(id);
    }

    @PostMapping
    public Formation createFormation(@RequestBody Formation formation) {
        return FormationService.saveFormation(formation);
    }

    @PutMapping("/{id}")
    public Formation updateFormation(@PathVariable Long id, @RequestBody Formation formation) {
        return FormationService.updateFormation(id, formation);
    }

    @DeleteMapping("/{id}")
    public void deleteFormation(@PathVariable Long id) {
        FormationService.deleteFormation(id);
    }
}













