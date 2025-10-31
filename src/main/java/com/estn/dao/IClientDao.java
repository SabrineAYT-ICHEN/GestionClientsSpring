package com.estn.dao;

import com.estn.dao.entities.Client;
import java.util.List;

public interface IClientDao {
    void ajouter(Client client);
    void modifier(Client client);
    void supprimer(int id);
    Client chercherParId(int id);
    List<Client> afficherTous();
    List<Client> chercherParNom(String motCle);
}



