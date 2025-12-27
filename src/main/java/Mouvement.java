package info;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.sql.*;
public class Mouvement {
    int id;
    int numeroCompte;
    Date daty;
    String type;
    float montant;
    int idCheque;
    
    public void setId(int i){
        id = i;
    }
    public int getId(){
        return id;
    }
    public void setIdCheque(int i){
        idCheque = i;
    }
    public int getIdCheque(){
        return idCheque;
    }
    public int getNumeroCompte() {
        return numeroCompte;
    }
    public void setNumeroCompte(int numeroCompte) {
        this.numeroCompte = numeroCompte;
    }
    public Date getDaty() {
        return daty;
    }
    public void setDaty(Date daty) {
        this.daty = daty;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public float getMontant() {
        return montant;
    }
    public void setMontant(float montant) {
        this.montant = montant;
    }
    public static ArrayList<Mouvement> getAllMouvements(Connection conn) throws Exception{
        ArrayList<Mouvement> liste = new ArrayList<>();
        String sql = "select * from Mouvement";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Mouvement mv = new Mouvement();
                mv.setNumeroCompte(rs.getInt("numeroCompte"));
                mv.setId(rs.getInt("id"));
                mv.setDaty(rs.getDate("daty"));
                mv.setType(rs.getString("typemvt"));
                mv.setMontant(rs.getFloat("montant"));
                mv.setIdCheque(rs.getInt("idCheque"));
                liste.add(mv);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
    public static ArrayList<Mouvement> getAllMouvements() throws Exception{
        try{
            Connection conn = Connexion.getConnection();
            ArrayList<Mouvement> liste = getAllMouvements(conn);
            conn.close();
            return liste;
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
