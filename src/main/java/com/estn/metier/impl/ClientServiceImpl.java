package com.estn.metier.impl;

import com.estn.dao.IClientDao;
import com.estn.dao.entities.Client;
import com.estn.metier.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClientServiceImpl implements IClientService {

    @Autowired
    private IClientDao dao;

    @Override
    public void ajouter(Client client) {
        dao.ajouter(client);
    }

    @Override
    public void modifier(Client client) {
        dao.modifier(client);
    }

    @Override
    public void supprimer(int id) {
        dao.supprimer(id);
    }

    @Override
    public Client chercherParId(int id) {
        return dao.chercherParId(id);
    }

    @Override
    public List<Client> afficherTous() {
        return dao.afficherTous();
    }

    @Override
    public List<Client> chercherParNom(String motCle) {
        return dao.chercherParNom(motCle);
    }
}





