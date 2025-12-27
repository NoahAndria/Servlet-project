package dao;
import cutomexceptions.*;
import java.util.ArrayList;
import java.sql.*;
import info.Cheque;
import info.Connexion;
import info.EtatCheque;

public class ChequeDAO{
    public static ArrayList<Long> getNumerosExistants(Connection conn) throws SQLException {
        ArrayList<Long> list = new ArrayList<Long>();
        String sql = "SELECT numeroCheque FROM Cheque";

        try {

        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while(rs.next()){
            list.add(rs.getLong("numeroCheque"));
        }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static ArrayList<Long> getNumerosExistants() throws SQLException {
        Connection conn = Connexion.getConnection();
        ArrayList<Long> list = getNumerosExistants(conn);
        conn.close();
        return list;
    }

    public static Cheque getCheque(Connection conn, long numero) throws Exception {
        String sql = "select * from Cheque where numeroCheque = ? ";
        Cheque c = new Cheque();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, numero);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                c.setNumero(numero);
                c.setDateValidite(rs.getDate("dateValidite"));
                c.setnumCompte(rs.getInt("numeroCompte"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

            public Cheque getCheque(long numero) throws  Exception{
                
        try {
        Connection conn = Connexion.getConnection();
        Cheque c = getCheque(conn, numero);
        conn.close();
        return c;
        } catch (Exception e) {
        e.printStackTrace();
        }
        return new Cheque();
        }
        
        public static Cheque getChequeById(Connection conn, int id) throws Exception {
        String sql = "select * from Cheque where id = ? ";
        Cheque c = new Cheque();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                c.setId(id);
                c.setNumero(rs.getLong("numeroCheque"));
                c.setDateValidite(rs.getDate("dateValidite"));
                c.setnumCompte(rs.getInt("numeroCompte"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

            public static Cheque getChequeById(int id) throws  Exception{
                
        try {
        Connection conn = Connexion.getConnection();
        Cheque c = getChequeById(conn, id);
        conn.close();
        return c;
        } catch (Exception e) {
        e.printStackTrace();
        }
        return new Cheque();
        }

        public static int getId(Connection conn, Cheque c) throws  Exception{
            String sql = "select id from Cheque where numeroCheque = ?";
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setLong(1, c.getNumero());
                ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    return rs.getInt("id");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return -1;
        }
        public static int getMostRecentIdEtat(Connection conn, Cheque c) throws  Exception{
            int id = getId(conn, c);
            String sql = "select idEtat from chequeEtat where idCheque = ? order by daty desc limit 1";
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setLong(1, id);
                ResultSet rs = ps.executeQuery();
                if(rs.next()){
                    return rs.getInt("idEtat");
                }
                else{
                    throw new UnknownChequeEtat(c);
                }
            } catch(SQLException se){
                se.printStackTrace();
            }
              return 2;
        }
        public static int getMostRecentIdEtat( Cheque c) throws  Exception{
          try {
            Connection conn = Connexion.getConnection();
            int i = getMostRecentIdEtat(conn, c);
            conn.close();
            return i; 
          } catch (SQLException e) {
            e.printStackTrace();
          }
        return -1;
            
        }
        public static void invaliderEncaisse(Connection conn, Cheque c) throws  Exception{
            String sql = "INSERT INTO chequeEtat (idCheque, idEtat, daty, beneficiaire) values " +
            " (?, 4, now(), ?)";
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, getId(conn, c));
                ps.setString(2, c.getDestinataire());
                ps.executeUpdate();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
                public static void invaliderEncaisse( Cheque c) throws  Exception{
            Connection conn = Connexion.getConnection();
            invaliderEncaisse(conn, c);
            conn.close();
        }

        public static ArrayList<Cheque> getAll(Connection conn) throws  Exception {
            ArrayList<Cheque> liste = new ArrayList<Cheque>();
            String sql = "select * from Cheque";
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while(rs.next()){
                    Cheque c = new Cheque();
                    c.setNumero(rs.getLong("numeroCheque"));
                    c.setnumCompte(rs.getInt("numeroCompte"));
                    c.setDateValidite(rs.getDate("datevalidite"));
                    c.setId(rs.getInt("id"));
                    liste.add(c);
                }
                return liste;
                } catch (SQLException e) {
                    e.printStackTrace();
            }
            

            return liste;
        }

        public static ArrayList<Cheque> getAll() throws Exception {
            try {
                        Connection conn = Connexion.getConnection();
                        ArrayList<Cheque> liste = getAll(conn);
                        conn.close();
                        return liste;
            } catch (Exception e) {
                e.printStackTrace();
                return new ArrayList<Cheque>();
            }

        }

    public static void deleteCheque(Connection conn, int id) throws Exception{
        String sql = "delete from Cheque where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void deleteCheque(int id) throws  Exception{
        try {
            Connection conn = Connexion.getConnection();
            deleteCheque(conn, id);
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void update(Connection conn, Cheque c) throws Exception{
        String sql = "update Cheque set numeroCheque = ?, numeroCompte = ?, dateValidite = ? where id = ?";
        Cheque ch = getChequeById(conn, c.getId());
        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            if(c.getNumero() < 1){
            ps.setLong(1, ch.getNumero());
            }else{
            ps.setLong(1, c.getNumero());
            }

            if(c.getnumCompte() < 1){
            ps.setInt(2, ch.getnumCompte());
            }else{
            ps.setInt(2, c.getnumCompte());
            }

            if(c.getDateValidite() == null){
            ps.setDate(3,ch.getDateValidite());
            }else{
            ps.setDate(3, c.getDateValidite());
            }

            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    public static void update(Cheque c) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            update(conn, c);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void ajouter(Connection conn, Cheque c) throws Exception{
        String sql = "insert into Cheque(numeroCheque, numeroCompte, dateValidite) values (?, ?, ?) ";
        // String sql1 = "insert into chequeEtat (idCheque, idEtat, daty , beneficiaire) values (?, 1, now(), 'Noah')";
        try {
            
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, c.getNumero());
            ps.setInt(2, c.getnumCompte());
            ps.setDate(3, c.getDateValidite());
            ps.executeUpdate();

            // int i = mostRecentId(conn);
            // PreparedStatement ps1 = conn.prepareStatement(sql1);
            // ps1.setInt(1, i);
            // ps1.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void ajouter(Cheque c) throws  Exception{
        try {
            Connection conn = Connexion.getConnection();
            ajouter(conn, c);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<EtatCheque> getAllStates(Connection conn) throws Exception{
        ArrayList<EtatCheque> liste = new ArrayList<EtatCheque>();
        String sql = "select * from etatCheque";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                EtatCheque e = new EtatCheque();
                e.setId(rs.getInt("id"));
                e.setEtat(rs.getString("etat"));
                liste.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }

        public static ArrayList<EtatCheque> getAllStates() throws Exception{
        ArrayList<EtatCheque> liste = new ArrayList<EtatCheque>();
        try {
            Connection conn = Connexion.getConnection();
            liste = getAllStates(conn);
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
    public static int mostRecentId(Connection conn) throws Exception{
        String sql = "select id from Cheque order by id desc limit 1";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public static void ajouterEtatMostRecent(Connection conn, int etat) throws Exception{
        try {
            int i = mostRecentId(conn);
            String sql = "insert into chequeEtat (idCheque, idEtat, daty, beneficiaire) values (?,?, now(), 'Noah')";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, i);
            ps.setInt(2, etat);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void ajouterEtatMostRecent( int etat) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            ajouterEtatMostRecent(conn, etat);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void enregistrerAjoutRecent(Cheque c, int etat){
        try {
            Connection conn = Connexion.getConnection();
            ajouter(conn, c);
            ajouterEtatMostRecent(conn, etat);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void invaliderCheque(Connection conn, Cheque c) throws Exception{ //etat suprime dans etatCheque
        int i = c.getId();
        int j = getMostRecentIdEtat(conn, c);
        String sql = "insert into chequeEtat (idCheque, idEtat, daty, beneficiaire) values (?, 3, now(), '')";
        if(j == 1){
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, i);
            ps.executeUpdate();
        }catch(Exception e){
            e.printStackTrace();
        }
        }

    }
    public static void invaliderCheque(Cheque c) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            invaliderCheque(conn, c);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        public static void invaliderCheque(int i) throws Exception{
        try {
            Connection conn = Connexion.getConnection();
            Cheque c = getChequeById(conn, i);
            invaliderCheque(conn, c);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
