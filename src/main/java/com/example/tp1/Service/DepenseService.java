package com.example.tp1.Service;

import com.example.tp1.Model.Depense;
import com.example.tp1.Repository.IDepenseDAO;

import java.util.List;

public class DepenseService {
    private final IDepenseDAO depenseDAO;

    public DepenseService(IDepenseDAO depenseDAO) {
        this.depenseDAO = depenseDAO;
    }

    public void addDepense(Depense d) {
        depenseDAO.add(d);
    }

    public List<Depense> getAllDepense() {
        return depenseDAO.getAll();
    }

    public void updateDepense(Depense d) {
        depenseDAO.update(d);
    }

    public void deleteDepense(Depense d) {
        depenseDAO.delete(d);
    }

    public List<Depense> listerParUtilisateur(int utilisateurId) {
        return depenseDAO.findByUtilisateurId(utilisateurId);
    }

    public long compterParCategorie(int categorieId) {
        return depenseDAO.countByCategorieId(categorieId);
    }
}
