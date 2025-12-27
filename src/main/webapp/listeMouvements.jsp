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
   </style>
</head>
<body>
    <%
        ArrayList<Mouvement> liste = (ArrayList<Mouvement>) request.getParameter("mvtlist");
    %>
</body>
</html>
