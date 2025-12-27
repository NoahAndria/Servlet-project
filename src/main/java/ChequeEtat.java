
package info;

import java.sql.Date;

public class ChequeEtat {
    private int id;
    private int id_etat;
    private String beneficiaire;
    private int id_cheque;
    private Date date_status_change;

    public ChequeEtat(int id_etat) {
        this.id_etat = id_etat;
    }
    public ChequeEtat(){

    }
    public int getId(){
        return id;
    }
    public void setId(int i){
        id = i;
    }
    public int getId_etat() {
        return id_etat;
    }
    public void setId_etat(int id_etat) {
        this.id_etat = id_etat;
    }
    public String getBeneficiaire() {
        return beneficiaire;
    }
    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }
    public int getId_cheque() {
        return id_cheque;
    }
    public void setId_cheque(int id_cheque) {
        this.id_cheque = id_cheque;
    }
    public Date getDate_status_change() {
        return date_status_change;
    }
    public void setDate_status_change(Date date_status_change) {
        this.date_status_change = date_status_change;
    }

}

