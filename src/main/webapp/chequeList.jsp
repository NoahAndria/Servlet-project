<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="java.time.*" %>
<%@ page import="java.util.*" %>
<%@ page import="info.Cheque" %>
<%@ page import="dao.ChequeDAO" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link rel="stylesheet" href="assets/chequeList.css">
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
    <a href="form">ShowForm</a><br><br>
    <a href="../encaisserCheque.jsp">Encaisser un Cheque</a>
    <a href="/BankWebsite/ChequeAction/liste"></a>
    <table class="cheque-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Numéro de Cheque</th>
                <th>Numéro de Compte</th>
                <th>Date de Validité</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
                ArrayList<Cheque> cheques = (ArrayList<Cheque>) request.getAttribute("liste");
                if (cheques != null && !cheques.isEmpty()) {
                    for (Cheque c : cheques) {
            %>
            <tr>
                <td><%= c.getId() %></td>
                <td><%= c.getNumero() %></td>
                <td><%= c.getnumCompte() %></td>
                <td><%= c.getDateValidite() %></td>
                <%
                    String modifyUrl = "form/" + c.getId();
                    String deleteUrl = "supprimer/" + c.getId();
                %>
                
                <td>
                    <a href="<%= modifyUrl %>">Modifier</a>
                    <a href="<%= deleteUrl %>" onclick="alert('You are about to delete it')">Supprimer</a>
                </td>

            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="4">Aucun cheque trouvé</td>
            </tr>
            <%
                }
            %>
        </tbody>
    </table>
</body>
</html>
