package info;
import java.io.*;
import java.sql.*;
import dao.ChequeDAO;
import dao.ChequeEtatDAO;
import java.time.LocalDate;
import service.ChequeService;
import java.util.ArrayList;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ChequeServlet extends HttpServlet {
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    String action = req.getPathInfo();
    String[] parts = action.split("/");

    if(parts.length == 3){
        String actionType = parts[1];
        String idStr = parts[2];
        int id = 0;
        try{
         id = Integer.parseInt(idStr);

        }catch(Exception e){
            throw new RuntimeException("This is not an integer bruuuuuuuuh");
        }
        
        if(actionType.equals("form")){
            String d = idStr;
            try {
                    int i = Integer.parseInt(d);
                    Cheque c = ChequeService.getChequeById(i);

                    req.setAttribute("cheque", c);

                    ArrayList<ChequeEtat> liste = ChequeEtatDAO.getAllChequeStates(i);
                    req.setAttribute("stateList", liste);

                    RequestDispatcher dispat = req.getRequestDispatcher("../../formCheque.jsp");
                    dispat.forward(req, res);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if(actionType.equals("supprimer")){
            try{
                ChequeService.deleteCheque(id);
            }catch(Exception e){
                e.printStackTrace();
            }
            res.sendRedirect("../list");
            return;
        }
    }

    if(parts.length == 2){
        String actionType = parts[1];
        if(actionType.equals("list"))
        {
            ArrayList<Cheque> liste = new ArrayList<Cheque>();
            try{
            liste = ChequeDAO.getAll();

            }catch(Exception e){
            e.printStackTrace();
            }
            req.setAttribute("liste", liste);
            RequestDispatcher dispat = req.getRequestDispatcher("/chequeList.jsp");
            dispat.forward(req,res);

        } else if(actionType.equals("form")){
            try {
                            req.setAttribute("htmlState", ChequeService.HTMLStateOption());
            RequestDispatcher dispat = req.getRequestDispatcher("/formCheque.jsp");
            dispat.forward(req, res);
            } catch (Exception e) {
                e.printStackTrace();
            }

            // res.sendRedirect("../formCheque.jsp");

        }
    }


}
protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {
      String action = req.getPathInfo();
    String[] parts = action.split("/");
    
     if(parts.length == 2){
        String actionType = parts[1];

        if(actionType.equals("ajoutChequeAction")){

            long numero = Long.parseLong(req.getParameter("numero"));
            int numcmpt = Integer.parseInt(req.getParameter("numCompte"));
            Date d = Date.valueOf(LocalDate.parse(req.getParameter("dateValidite")));
            int etat = Integer.parseInt(req.getParameter("state"));
            Cheque c = new Cheque();


            try {

                c.setNumero(numero);
                c.setnumCompte(numcmpt);
                c.setDateValidite(d);
                ChequeService.ajouter(c);
                ChequeService.ajouterEtatMostRecent(etat);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            res.sendRedirect("list");


        }else if(actionType.equals("modifChequeAction")){

        int id = Integer.parseInt(req.getParameter("id"));
        long numero = Long.parseLong(req.getParameter("numero"));
        int numcmpt = Integer.parseInt(req.getParameter("numCompte"));
        Date d = Date.valueOf(LocalDate.parse(req.getParameter("dateValidite")));

        Cheque c = new Cheque();

        try {
        c.setNumero(numero);
        c.setnumCompte(numcmpt);
        c.setDateValidite(d);
        c.setId(id);

            ChequeService.update(c);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
            res.sendRedirect("list");
        }
     }
}
}