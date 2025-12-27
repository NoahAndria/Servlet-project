package dao;
import info.*;
import java.sql.*;
import java.util.ArrayList;

public class ChequeEtatDAO{
    public static ArrayList<ChequeEtat> getAllChequeStates(Connection conn, int id) throws SQLException {
        ArrayList<ChequeEtat> list = new ArrayList<ChequeEtat>();
        String sql = "select * from chequeEtat where idCheque = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                ChequeEtat ce = new ChequeEtat();
                ce.setId(rs.getInt("id"));
                ce.setId_cheque(rs.getInt("idCheque"));
                ce.setId_etat(rs.getInt("idEtat"));;
                ce.setDate_status_change(rs.getDate("daty"));
                ce.setBeneficiaire(rs.getString("beneficiaire"));
                list.add(ce);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
        public static ArrayList<ChequeEtat> getAllChequeStates( int id) throws SQLException {
            ArrayList<ChequeEtat> list = new ArrayList<ChequeEtat>();
        try {
            Connection conn = Connexion.getConnection();
            list = getAllChequeStates(conn, id);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static void delete(Connection conn, int n) throws SQLException{
        String sql = "delete from chequeEtat where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, n);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void delete(int n) throws SQLException{
        try {
            Connection conn = Connexion.getConnection();
            delete(conn,n);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static int getIdCheque(Connection conn, int n) throws SQLException{
        String sql = "select * from chequeEtat where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, n);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                return rs.getInt("idCheque");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public static int getIdCheque(int n) throws SQLException{
        try {
            Connection conn = Connexion.getConnection();
            int i = getIdCheque(conn, n);
            conn.close();
            return i;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
    public static void ajouter(Connection conn ,ChequeEtat ce) throws Exception{
        String sql = "insert into chequeEtat(idCheque , idEtat, daty, beneficiaire) values (?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ce.getId_cheque());
            ps.setInt(2, ce.getId_etat());
            ps.setDate(3, ce.getDate_status_change());
            ps.setString(4, ce.getBeneficiaire());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void ajouter(ChequeEtat ce) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            ajouter(conn, ce);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void update(Connection conn, ChequeEtat ce) throws Exception{
        String sql = "update chequeEtat set idEtat = ?, daty = ?, beneficiaire = ? where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ce.getId_etat());
            ps.setDate(2, ce.getDate_status_change());
            ps.setString(3, ce.getBeneficiaire());
            ps.setInt(4, ce.getId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void update(ChequeEtat ce) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            update(conn, ce);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}