package model;

public class compte {
    private String numero;
    private double solde;
    private int id_prorietaire;

    public compte( String numero, double solde, int id_prorietaire){
        this.numero = numero;
        this.solde = solde;
        this.id_prorietaire = id_prorietaire;
    }
    public String getNumero(){
        return numero;
    }
    public double getSolde(){
        return solde;
    }
    public int getId_prorietaire(){
        return id_prorietaire;
    }

    public void setNumero(){
        this.numero = numero;
    }
    public void setSolde(double solde){
        this.solde = solde;
    }
    public void setId_prorietaire(){
        this.id_prorietaire = id_prorietaire;
    }

    public String toString(){
        return numero+" " +solde+" "+id_prorietaire;
    }


    public  int getId_proprietaire() {
        return id_prorietaire;
    }
}

