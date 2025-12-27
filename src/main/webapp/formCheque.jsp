<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="java.time.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="info.Cheque" %>
<%@ page import="info.ChequeEtat" %>
<%@ page import="dao.ChequeDAO" %>
<%@ page import="dao.ChequeEtatDAO" %>
<%@ page import="service.ChequeService" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
       <style>
    body {
    font-family: Arial, sans-serif;
    background-color: #f5f5f5;
    padding: 20px;
}
a {
    text-decoration: none;
}

h1 {
    text-align: center;
    color: #333;
}

.cheque-table {
    width: 80%;
    margin: 20px auto;
    border-collapse: collapse;
    background-color: #fff;
    box-shadow: 0 2px 6px rgba(0,0,0,0.1);
}

.cheque-table th, .cheque-table td {
    border: 1px solid #ddd;
    padding: 12px;
    text-align: center;
}

.cheque-table th {
    background-color: #4CAF50;
    color: white;
    font-weight: bold;
}

.cheque-table tr:nth-child(even) {
    background-color: #f2f2f2;
}

.cheque-table tr:hover {
    background-color: #ddd;
}

   </style>
</head>
<body>


    <h1>ETU003915</h1>
    <h1>Page formulaire cheque</h1>
   <%
        Cheque d = (Cheque) request.getAttribute("cheque");
        if(d != null){

        %>
               <table class="cheque-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Numéro de Cheque</th>
                <th>Numéro de Compte</th>
                <th>Date de Validité</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>

            <tr>
                
                <form action="../modifChequeAction" method="post">
                <td><%= d.getId() %></td>
                <td><input type="number" name="numero" id="num" value=<%= d.getNumero() %> ></td>
                <td><input type="number" name="numCompte" id="numcmpt" value=<%= d.getnumCompte() %>></td>
                <td><input type="date" name="dateValidite" id="dtvld" value=<%= d.getDateValidite() %>> <input type="hidden" name="id" value=<%= d.getId() %> ></td>
                
                <td><input type="submit" value="Submit"></td>
                </form>
            </tr>
           
        </tbody>
    </table>

            
    <h1>Liste des etats</h1>
<% 
        ArrayList<ChequeEtat> listeEtats = (ArrayList<ChequeEtat>) request.getAttribute("stateList");
        
        %>
        <table class="cheque-table">

            <thead>
            <tr>
                <th>id</th>
                <th>idCheque</th>
                <th>idEtat</th>
                <th>daty</th>
                <th>beneficiaire</th>
                <th>Actions</th>
            </thead>
            </tr>

            <tbody>
                <% for(ChequeEtat ce : listeEtats){

                    %>
                <%
                    String delLink = "/BankWebsite/ChequeStatus/del/" + ce.getId();
                    String modLink = "/BankWebsite/ChequeStatus/mod/" + ce.getId();
                %>
                <tr>
                <td><% out.print(ce.getId());%></td>
                <td><% out.print(ce.getId_cheque());%></td>
                <form action=<% out.println(modLink); %> method="get">
                    <td><% out.print(ChequeService.HTMLStateOption(ce.getId_etat()));%></td>
                    <td><input type="date" name="daty" id="" value=<% out.print(ce.getDate_status_change() );%>  ></td>
                    <td>
                    <input type="text" name="beneficiaire" id="" placelholder="Vidé si non encaisse" value=<% out.print(ce.getBeneficiaire());%> >
                    <input type="hidden" name="idc" value=<% out.print(ce.getId_cheque());%> >
                    </td>
                    
                    <td>
                        <a href=<% out.println(delLink);%>>Supprimer </a> 
                        <input type="submit" value="Modifier">
                    </td>
                    
                </form>
                </tr>
                <%
                }%>

            </tbody>

        </table>

        <table class="cheque-table" id = "hidden-table" style="display:none">
            <h2>Ajout d'un etat</h2>
            <thead>
                <tr>
                    <th>idCheque</th>
                    <th>idEtat</th>
                    <th>Daty</th>
                    <th>Beneficiaire</th>
                    <th>Action(s)</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                <form action="/BankWebsite/ChequeStatus/add" method="get">
                    <td><input type="hidden" name="id" value= <% out.println(d.getId()); %> > <% out.println(d.getId()); %> </td>
                    <td><% out.println(ChequeService.HTMLStateOption()); %></td>
                    <td><input type="date" name="daty" id=""></td>
                    <td><input type="text" name="beneficiaire" placeholder="Sera vidé si le cheque non encaisse" id=""></td>
                    <td><input type="submit" value="Ajouter"></td>
                </form>
                </tr>
            </tbody>
        </table>

        <input type="button" value="Ajouter" class="addbtn">

    <script>
    var abuton = document.querySelector(".addbtn");
    var bd = document.querySelector("body");

    abuton.addEventListener("click", () => {
        var htable = document.getElementById("hidden-table");
        htable.style.display = "table";
    });
    </script>

        <%
        }
        else {

        
   %>
     <table class="cheque-table">
        <thead>
            <tr>
                
                <th>Numéro de Cheque</th>
                <th>Numéro de Compte</th>
                <th>Date de Validité</th>
                <th>Etat</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>

            <tr>
                
                <form action="Cheque/ajoutChequeAction" method="post">
                <td><input type="number" name="numero" id="num" value=0  ></td>
                <td><input type="number" name="numCompte" id="numcmpt" value=0  ></td>
                <td><input type="date" name="dateValidite" id="dtvld" value=0 ></td>
                <td><% out.println(ChequeService.HTMLStateOption()); %></td>
                <td><input type="submit" value="Submit"></td>
                </form>
            </tr>
           
        </tbody>
    </table>
    <%
        }
    %>

    
</body>
</html>

