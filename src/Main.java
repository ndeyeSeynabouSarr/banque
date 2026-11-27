import DAO.compteDAO;
import DAO.proprietaireDAO;
import model.compte;
import model.proprietaire;
void main() {

            proprietaireDAO pDAO = new proprietaireDAO();

//            proprietaire p = new proprietaire("Faye", "Absa", "Mbao");
//            pDAO.ajouter(p);

            ArrayList<proprietaire> proprietaires = pDAO.getproprietaire();
            for (proprietaire p1 : proprietaires) {
                System.out.println(p1);
            }

            proprietaire p2 = pDAO.rechercherProprietaire(2);
            if (p2 != null) {
                System.out.println(p2);
            }

           proprietaire p3 = pDAO.rechercherProprietaire(3);
            if (p3 != null) {
                p3.setAdresse("Keur Ndiaye Lo");
                pDAO.modifier(p3);
            }
           proprietaire p4 = pDAO.rechercherProprietaire(3);
            if (p4 != null) {
                pDAO.supprimer(p4);
            }





            compteDAO cDAO = new compteDAO();
            int id_proprietaire= 1;

            compte c1 = new compte("CPT101", 50000, id_proprietaire);
            compte c2 = new compte("CPT102", 75000, id_proprietaire);

            cDAO.ajouter(c1);
            cDAO.ajouter(c2);
            System.out.println("==== comptes ajoutes ====");

            System.out.println("===== Liste des comptes =====");
            List<compte> liste = cDAO.listerTous();
            for (compte c : liste) {
                System.out.println(c.getNumero() + " " + c.getSolde() + " " + c.getId_prorietaire());
            }

            cDAO.modifierSolde("CPT101", 60000);
            System.out.println("Solde CPT101 modifie a 60000");

            compte verif = cDAO.chercherParNumero("CPT101");
            System.out.println("Apres modification : " + verif.getNumero() + " " + verif.getSolde());

            cDAO.supprimer(c2);
            System.out.println("Compte CPT102 supprime");

            System.out.println("====== Liste ======");
            List<compte> finale = cDAO.listerTous();
            for (compte c : finale) {
                System.out.println(c.getNumero() + " " + c.getSolde() + " " + c.getId_prorietaire());
            }

    System.out.println("--- BONUS  ---");
    for (compte c : cDAO.listerParProprietaire(id_proprietaire)) {
        System.out.println(c.getNumero() + " " + c.getSolde() + " " + c.getId_prorietaire());
    }
        }









