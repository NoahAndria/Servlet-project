package service;
import dao.ChequeDAO;
import info.Cheque;
import info.EtatCheque;
import java.util.ArrayList;

public class ChequeService{
    public static ArrayList<Cheque> findAll() throws Exception {
        
        ArrayList<Cheque> liste =  ChequeDAO.getAll();
        return liste;

    }
    public static void deleteCheque(int i) throws  Exception{
        // ChequeDAO.deleteCheque(i);
        ChequeDAO.invaliderCheque(i);
    }
    public static void update(Cheque c) throws  Exception{
        ChequeDAO.update(c);
    }
    public static Cheque getChequeById(int i) throws  Exception{
        return ChequeDAO.getChequeById(i);
    }
    public static void ajouter(Cheque c) throws Exception{
        ChequeDAO.ajouter(c);
    }
    public static ArrayList<EtatCheque> getAllStates() throws Exception{
        return ChequeDAO.getAllStates();
    }
    public static String HTMLStateOption() throws  Exception{
        ArrayList<EtatCheque> liste = getAllStates();
        String html = "<select name='state' >";
        for(EtatCheque e : liste){
            html += "<option value = '" + e.getId()+"'>";
            html += e.getEtat();
            html += "</option>";
        }
        html += "</select>";
        return html;
    }
    public static void  ajouterEtatMostRecent(int i) throws Exception{
        ChequeDAO.ajouterEtatMostRecent(i);
    }
        public static String HTMLStateOption(int k) throws  Exception{
        ArrayList<EtatCheque> liste = getAllStates();
        String html = "<select name='state' >";
        for(int i = 0; i < liste.size(); i++){
            EtatCheque e = liste.get(i);
            
            if(e.getId() == k){
                html += "<option value = '" + e.getId()+"'>";
                html += e.getEtat();
                html += "</option>";
                liste.remove(i);
            }

        }
        for(EtatCheque e : liste){
            
                html += "<option value = '" + e.getId()+"'>";
                html += e.getEtat();
                html += "</option>";
            

        }
        html += "</select>";
        return html;
    }
}