package com.estn.dao.impl;

import com.estn.dao.IClientDao;
import com.estn.dao.entities.Client;
import com.estn.dao.utils.MaConnection;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class ClientDaoImpl implements IClientDao {

    @Override
    public void ajouter(Client client) {
        Connection con = MaConnection.getConnection();
        try (PreparedStatement ps = con.prepareStatement(
                "INSERT INTO client(id, nom, prenom, age) VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, client.getId());
            ps.setString(2, client.getNom());
            ps.setString(3, client.getPrenom());
            ps.setInt(4, client.getAge());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modifier(Client client) {
        Connection con = MaConnection.getConnection();
        try (PreparedStatement ps = con.prepareStatement(
                "UPDATE client SET nom=?, prenom=?, age=? WHERE id=?")) {
            ps.setString(1, client.getNom());
            ps.setString(2, client.getPrenom());
            ps.setInt(3, client.getAge());
            ps.setInt(4, client.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(int id) {
        Connection con = MaConnection.getConnection();
        try (PreparedStatement ps = con.prepareStatement(
                "DELETE FROM client WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Client chercherParId(int id) {
        Connection con = MaConnection.getConnection();
        Client client = null;
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM client WHERE id=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    client = new Client();
                    client.setId(rs.getInt("id"));
                    client.setNom(rs.getString("nom"));
                    client.setPrenom(rs.getString("prenom"));
                    client.setAge(rs.getInt("age"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return client;
    }

    @Override
    public List<Client> afficherTous() {
        Connection con = MaConnection.getConnection();
        List<Client> clients = new ArrayList<>();
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM client")) {
            while (rs.next()) {
                Client client = new Client();
                client.setId(rs.getInt("id"));
                client.setNom(rs.getString("nom"));
                client.setPrenom(rs.getString("prenom"));
                client.setAge(rs.getInt("age"));
                clients.add(client);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }

    @Override
    public List<Client> chercherParNom(String motCle) {
        Connection con = MaConnection.getConnection();
        List<Client> clients = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM client WHERE nom LIKE ?")) {
            ps.setString(1, "%" + motCle + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Client client = new Client();
                    client.setId(rs.getInt("id"));
                    client.setNom(rs.getString("nom"));
                    client.setPrenom(rs.getString("prenom"));
                    client.setAge(rs.getInt("age"));
                    clients.add(client);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }
}






