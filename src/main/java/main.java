import dao.ChequeDAO;
import dao.ChequeEtatDAO;
import info.Cheque;
import info.ChequeEtat;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;

public class main{
    public static void main(String[] args) throws Exception{
        // Client n = new Client("Noah", "Evann", 1124588833, 1 );
        // Client f = new Client("Fitiavana", "Ny Avo", 1124567676, 2 );
        // f.save();
        // Compte c = new Compte(0 ,1, 3456, true);
        // c.save();
        Cheque monCheque = new Cheque();
        monCheque.setId(1);
        monCheque.setNumero(67676767);
        monCheque.setnumCompte(1);
        monCheque.setMontant(996);
        monCheque.setDateValidite(Date.valueOf(LocalDate.parse("2026-02-02")));


        // monCheque.encaisseCheque();
        // System.out.println(MouvementDAO.getSolde(1));

        // ArrayList<Cheque> liste = ChequeServlet.findAll();
        // System.out.print(liste.size());

        ChequeDAO.ajouterEtatMostRecent(1);

        ArrayList<ChequeEtat> liste = ChequeEtatDAO.getAllChequeStates(30);
        System.out.println(liste.size());
        
    }
}