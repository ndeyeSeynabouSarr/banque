import DAO.compteDAO;
import DAO.proprietaireDAO;
import model.compte;
import model.proprietaire;

void main() {

            proprietaireDAO pDAO = new proprietaireDAO();
            compteDAO cDAO = new compteDAO();
            Scanner sc = new Scanner(System.in);
            int choix = -1;
            while (choix != 0) {
                System.out.println("======Menu de L'Application======");
                System.out.println("  1. AJOUTER PROPRIETAIRE");
                System.out.println("  2. AJOUTER COMPTE");
                System.out.println("  3. LISTER PROPRIETAIRE");
                System.out.println("  4. LISTER COMPTE");
                System.out.println("  5. RECHERCHER PROPRIETAIRE");
                System.out.println("  6. RECHERCHER COMPTE");
                System.out.println("  7. MODIFIER PROPRIETAIRE");
                System.out.println("  8. MODIFIER COMPTE");
                System.out.println("  9. SUPPRIMER PROPRIETAIRE");
                System.out.println("  10. SUPPRIMER COMPTE");
                System.out.println("  0. QUITTER");
                System.out.println("=================================");
                System.out.print("Ton choix : ");
                choix = sc.nextInt();
                sc.nextLine(); //

                // AJOUTER UN PROPRIETAIRE
                if (choix == 1) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Prenom : ");
                    String prenom = sc.nextLine();
                    System.out.print("Adresse : ");
                    String adresse = sc.nextLine();
                    proprietaire p = new proprietaire(nom, prenom, adresse);
                    pDAO.ajouter(p);
                    System.out.println(" Proprietaire ajoute avec succes ");

                    //  AJOUTER UN COMPTE
                } else if (choix == 2) {
                    System.out.print("Numero du compte : ");
                    String numero = sc.nextLine();
                    System.out.print("Solde : ");
                    double solde = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Id du proprietaire : ");
                    int id_proprietaire = sc.nextInt();
                    sc.nextLine();
                    compte c = new compte(numero, solde, id_proprietaire);
                    cDAO.ajouter(c);
                    System.out.println(" Compte ajoute avec succes ");

                    //  LISTER LES PROPRIETAIRES
                } else if (choix == 3) {
                    ArrayList<proprietaire> proprietaires = pDAO.getproprietaire();
                    System.out.println("--- LISTE PROPRIETAIRES ---");
                    for (proprietaire p : proprietaires) {
                        System.out.println("ID : " + p.getId() + " | Nom : " + p.getNom() + " | Prenom : " + p.getPrenom() + " | Adresse : " + p.getAdresse());
                    }

                    //  LISTER LES COMPTES
                } else if (choix == 4) {
                    ArrayList<compte> comptes = cDAO.getcompte();
                    System.out.println("--- LISTE COMPTES ---");
                    for (compte c : comptes) {
                        System.out.println("Numero : " + c.getNumero() + " | Solde : " + c.getSolde() + " | Id_Proprietaire : " + c.getId_proprietaire());
                    }

                    //  RECHERCHER UN PROPRIETAIRE PAR ID
                } else if (choix == 5) {
                    System.out.print("Donne l'id a chercher : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    proprietaire p = pDAO.rechercherProprietaire(id);
                    if (p != null) {
                        System.out.println("Trouve : " + p.getNom() + " " + p.getPrenom() + " " + p.getAdresse());
                    } else {
                        System.out.println("Personne non trouvee");
                    }

                    // RECHERCHER UN COMPTE PAR SON NUMERO
                } else if (choix == 6) {
                    System.out.print("Donne le numero a chercher : ");
                    String numero = sc.nextLine();
                    compte c = cDAO.rechercherCompte(numero);
                    if (c != null) {
                        System.out.println("Trouve : " + c.getNumero() + " | Solde : " + c.getSolde());
                    } else {
                        System.out.println("Compte non trouve");
                    }

                    //  MODIFIER L'ADRESSE
                } else if (choix == 7) {
                    System.out.print("Donne l'id a modifier : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    proprietaire p = pDAO.rechercherProprietaire(id);
                    if (p != null) {
                        System.out.print("Donne la nouvelle adresse : ");
                        String nouvelleAdresse = sc.nextLine();
                        p.setAdresse(nouvelleAdresse);
                        pDAO.modifier(p);
                        System.out.println(" Adresse changee a " + nouvelleAdresse + " ");
                    } else {
                        System.out.println("Personne non trouvee");
                    }

                    //  MODIFIER LE SOLDE
                } else if (choix == 8) {
                    System.out.print("Donne le numero a modifier : ");
                    String numero = sc.nextLine();
                    compte c = cDAO.rechercherCompte(numero);
                    if (c != null) {
                        System.out.print("Donne le nouveau solde : ");
                        double nouveauSolde = sc.nextDouble();
                        sc.nextLine();
                        c.setSolde(nouveauSolde);
                        cDAO.modifier(c);
                        System.out.println(" Solde change a " + nouveauSolde + " ");
                    } else {
                        System.out.println("Compte non trouve");
                    }

                    //  SUPPRIMER UN PROPRIETAIRE
                } else if (choix == 9) {
                    System.out.print("Donne l'id a supprimer : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    proprietaire p = pDAO.rechercherProprietaire(id);
                    if (p != null) {
                        pDAO.supprimer(p);
                        System.out.println("Proprietaire supprime ");
                    } else {
                        System.out.println("Personne non trouvee");
                    }

                    //  SUPPRIMER UN COMPTE
                } else if (choix == 10) {
                    System.out.print("Donne le numero a supprimer : ");
                    String numero = sc.nextLine();
                    compte c = cDAO.rechercherCompte(numero);
                    if (c != null) {
                        cDAO.supprimer(c);
                        System.out.println("=> Compte supprime !");
                    } else {
                        System.out.println("Compte non trouve");
                    }
                }
            }
            System.out.println(" bay bay ");

        }




