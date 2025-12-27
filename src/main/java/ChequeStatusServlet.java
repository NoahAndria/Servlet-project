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

public class ChequeStatusServlet extends HttpServlet {
protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {

    String action = req.getPathInfo();
    String[] parts = action.split("/");

    if(parts.length == 3){
        String actionType = parts[1];
        String idstr = parts[2];
        int id = 0;

        try {
            id = Integer.parseInt(idstr);
        } catch (Exception e) {
            throw new RuntimeException("Aint an int bruuh");
        }

        if(actionType.equals("del")){
            try {
                int idc = ChequeEtatDAO.getIdCheque(id);
                ChequeEtatDAO.delete(id);
                res.sendRedirect("/BankWebsite/Cheque/form/" + idc);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if(actionType.equals("mod")){

            int state = Integer.parseInt(req.getParameter("state"));
            Date d = Date.valueOf(LocalDate.parse(req.getParameter("daty")));
            String s = req.getParameter("beneficiaire");
            if(state != 4){
                s = "";
            }
            int idc = Integer.parseInt(req.getParameter("idc"));

            ChequeEtat ce = new ChequeEtat();
            try {
                ce.setId(id);
                ce.setId_etat(state);
                ce.setDate_status_change(d);
                ce.setBeneficiaire(s);

                ChequeEtatDAO.update(ce);

                res.sendRedirect("/BankWebsite/Cheque/form/" + idc);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }else if(parts.length == 2){
        String actionType = parts[1];

        if(actionType.equals("add")){
            int id = Integer.parseInt(req.getParameter("id"));
            int state = Integer.parseInt(req.getParameter("state"));
            Date d = Date.valueOf(LocalDate.parse(req.getParameter("daty")));
            String beneficiaire = req.getParameter("beneficiaire");

            if(state != 4){
                beneficiaire = "";
            }

            ChequeEtat ce = new ChequeEtat();


            try { 
            ce.setId_cheque(id);
            ce.setId_etat(state);
            ce.setDate_status_change(d);
            ce.setBeneficiaire(beneficiaire);

            ChequeEtatDAO.ajouter(ce);

            res.sendRedirect("/BankWebsite/Cheque/form/"+id);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
protected void doPost(HttpServletRequest req, HttpServletResponse res)
throws ServletException, IOException {
    
}
}