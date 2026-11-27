package DAO;

import config.Connexion;
import model.compte;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class compteDAO {
    public ArrayList<compte> listerTous() {
        ArrayList<compte> comptes = new ArrayList<>();
        String sql = "select  numero,solde,id_proprietaire from compte";

        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String numero = rs.getString("numero");
                double solde = rs.getDouble("solde");
                int id_proprietaire = rs.getInt("id_proprietaire");
                compte c = new compte(numero,solde,id_proprietaire);
                comptes.add(c);
            }


        } catch (SQLException ex) {
            System.out.println("Erreur: " + ex.getMessage());
        }
        return comptes;
    }


    public compte chercherParNumero(String numero) {

        String sql = "select * from compte where numero = ?";

        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1, numero);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                double solde= rs.getDouble("solde");
                int id_proprietaire = rs.getInt("id_proprietaire");
                compte c = new compte( numero,solde, id_proprietaire);
                return c;
            }


        } catch (SQLException ex) {
            System.out.println("Erreur: " + ex.getMessage());
        }
        return null;

    }

    public void ajouter( compte c) {
        String sql = "INSERT INTO compte (numero,solde,id_proprietaire)VALUES(?,?,?)";

        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1, c.getNumero());
            ps.setDouble (2, c.getSolde());
            ps.setInt(3, c.getId_prorietaire());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: " + ex.getMessage());
        }
    }



    public void modifierSolde(String numero,double solde) {
        String sql = "UPDATE compte SET solde=? WHERE numero=?";

        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setDouble(1,solde);
            ps.setString(2,numero);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: " + ex.getMessage());
        }
    }

    public void supprimer(compte c) {
        String sql = "DELETE FROM compte  WHERE numero=?";

        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql);) {
            ps.setString(1,c.getNumero());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("Erreur: " + ex.getMessage());
        }
    }
    public List<compte> listerParProprietaire(int id_proprietaire) {
        List<compte> comptes = new ArrayList<>();
        String sql = "SELECT * FROM compte WHERE id_proprietaire = ?";
        try (Connection cn = Connexion.ouvrire();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id_proprietaire);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                compte c = new compte(rs.getString("numero"),
                        rs.getDouble("solde"), rs.getInt("id_proprietaire"));
                comptes.add(c);
            }
        } catch (SQLException ex) {
            System.out.println("Erreur : " + ex.getMessage());
        }
        return comptes;
    }

}
