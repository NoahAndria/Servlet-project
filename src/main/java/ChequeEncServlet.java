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

public class ChequeEncServlet extends HttpServlet {
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    String action = req.getPathInfo();
    String[] parts = action.split("/");
    if(parts.length == 2){
        String actionType = parts[1];
        if(actionType.equals("Encaisser")){
            Long number = Long.parseLong(req.getParameter("numCheque"));
            Float montant = Float.parseFloat(req.getParameter("montant"));
            String porteur = req.getParameter("porteur");

            Cheque c = new Cheque();
            try {
            c.getCheque(number);
            c.setMontant(montant);
            c.setDestinataire(porteur);
            c.encaisseCheque();
            res.sendRedirect("../encaisserCheque.jsp");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if(actionType.equals("liste")){
            ArrayList<Mouvement> liste = Mouvement.getAllMouvements();
            req.setAttribute("mvtlist", liste);

            RequestDispatcher dispat = req.getRequestDispatcher("../listeMouvements.jsp");
            dispat.forward(req, res);
        }
    }
   
}
protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {
    
}
}