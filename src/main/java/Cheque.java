package info;
import cutomexceptions.*;
import dao.ChequeDAO;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import dao.MouvementDAO;
import java.nio.charset.UnmappableCharacterException;

public class Cheque{
    int id;
    long numero;
    int numCompte;
    Date datyCreation;
    float montant;
    String destinataire;
    Date dateValidite;

    public Cheque(){
        id = -1;
        numero = -1;
        numCompte = -1;
    }
    public void setId(int i){
        id = i;
    }
    public int getId(){
        return id;
    }
    public void setNumero(long i) throws  Exception {
        if(i < 0){
            throw new UnacceptableChequeException("le numero du cheque ne doit pas etre negatif ");
        }
        numero = i;
    }
    public void setnumCompte(int i) throws  Exception {
        if(i < 0)
        {

            throw new UnacceptableChequeException("le numero de compte ne doit pas etre negatif ");
        }
        numCompte = i;

    }
   
    public void setMontant(float i) throws  Exception{
        if(i < 0){
            throw new ChequeMontantException("Montant negatif n'est pas autorise");
        }
        montant = i;
    }
    public void setDateCreation(Date d) throws Exception {
        if(d == null){
            throw new UnacceptableChequeException("la date ne doit pas etre vide");
        }
        datyCreation = d;
    }
    public long getNumero(){
        return numero;
    }
    public int getnumCompte(){
        return numCompte;
    }
    
    public float getMontant(){
        return montant;
    }

    public Date getDatyCreation(){
        return datyCreation;
    }

    public String getDestinataire(){
        return destinataire;
    }
    public void setDestinataire(String s){
        destinataire = s;
    }

    public void setDateValidite(Date d){
        dateValidite = d;
    }

    public Date getDateValidite(){
        return dateValidite;
    }
    public boolean existe() throws Exception {
        ArrayList<Long> e = ChequeDAO.getNumerosExistants();
        for(Long i : e){
            if(i == numero ){
                return true;
            }
        }
        throw new ChequeNumberNotFound(numero);

    }

    
    public boolean expired() throws Exception {
       Date d = this.getDateValidite();
       Date n = Date.valueOf(LocalDate.now());

       if(d.compareTo(n) > 0){
            return false;
       }
       throw new ExpiredChequeException(this);

        
    }

    public boolean estCompromis() throws Exception {
        int i = ChequeDAO.getMostRecentIdEtat(this);
        if(i == 1){
            return false;
        }
        else{
            throw new CompromisedCheque(numero);
        }

    }

    public boolean soldeCompteSuffisante() throws  Exception{
            Cheque c = this;
            int q = c.getnumCompte();
        float d = MouvementDAO.getSolde(q);
        if(d > montant){
            return true;
        }
        else{
            throw new SoldeInsufisante(c);
        }
        
    }

    public boolean verifierCheque() throws  Exception{
        boolean r = true;
        try {
            boolean b = existe();
            
        } catch (Exception e) {
            e.printStackTrace();
            r =  false;
        }
        try {
             boolean c = !expired() ;
        } catch (Exception e) {
            e.printStackTrace();
            r =  false;
        }
        try {
            boolean d =  !estCompromis() ;
        } catch (Exception e) {
            e.printStackTrace();
            r =  false;
        }
        try {
            boolean e = soldeCompteSuffisante();
        } catch (Exception e) {
            e.printStackTrace();
            r = false;
        }
        return r;
    }

    public void encaisseCheque() throws  Exception{
        boolean b = verifierCheque();
        if(b){
            MouvementDAO.insererMouvementEncaisser(this);
            ChequeDAO.invaliderEncaisse(this);
        }
    }
        public void getCheque(Connection conn, long numero) throws Exception {
        String sql = "select * from Cheque where numeroCheque = ? ";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, numero);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                this.setId(rs.getInt("id"));
                this.setNumero(numero);
                this.setDateValidite(rs.getDate("dateValidite"));
                this.setnumCompte(rs.getInt("numeroCompte"));
            }
            else{
                throw new ChequeNumberNotFound(numero);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
        public void getCheque(long numero) throws  Exception{
        try {
        Connection conn = Connexion.getConnection();
        getCheque(conn, numero);
        conn.close();
        } catch (Exception e) {
        e.printStackTrace();
        }
        }


}