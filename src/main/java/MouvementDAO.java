package dao;
import java.sql.*;
import info.*;
public class MouvementDAO {
    
    public static float getSommeCredit(Connection conn, int numeroCompte) throws SQLException {
        String sql = "select sum(montant) as summontant from Mouvement where typemvt = 'credit' and numeroCompte = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, numeroCompte);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                return rs.getLong("summontant");
            }
        }
        return 0;
        }

    public static float getSommeCredit(int i) throws SQLException {
        Connection conn = Connexion.getConnection();
        float ii = getSommeCredit(conn, i);
        conn.close();
        return ii;
    }
    public static float getSommeDebit(Connection conn, int numeroCompte) throws SQLException {
        String sql = "select sum(montant) as summontant from Mouvement where typemvt = 'debit' and numeroCompte = ?";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, numeroCompte);
            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                return rs.getLong("summontant");
            }
        }
        return 0;
        }

    public static float getSommeDebit(int i) throws SQLException {
        Connection conn = Connexion.getConnection();
        float ii = getSommeDebit(conn, i);
        conn.close();
        return ii;
    }

    public static float getSolde(Connection conn, int i ) throws SQLException{
        float u = getSommeCredit(conn, i) - getSommeDebit(conn, i);
        return u;
    }
        public static float getSolde( int i ) throws SQLException{
            Connection conn = Connexion.getConnection();
        float u = getSolde(conn, i);
        conn.close();
        return u;
    }
    public static void insererMouvementEncaisser(Connection conn, Cheque c) throws Exception {
        String sql = "INSERT INTO Mouvement (numeroCompte, daty, typemvt, montant, idCheque ) VALUES (?, now(), ?, ?, ?)";
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getnumCompte());
            ps.setString(2, "debit");
            ps.setFloat(3, c.getMontant());
            ps.setInt(4, c.getId());

            ps.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static void insererMouvementEncaisser(Cheque c) throws Exception{
        Connection conn = Connexion.getConnection();
        insererMouvementEncaisser(conn,c);
        conn.close();
    }
}
