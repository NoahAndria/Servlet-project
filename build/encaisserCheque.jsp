<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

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
    <h1>ETU003915</h1>
   <form action="/BankWebsite/ChequeAction/Encaisser">
   <label for="numCheque">Numero Cheque</label>
    <input type="number" name="numCheque" id="">
   <label for="montant">Montant</label>
    <input type="number" name="montant" id="">
   <label for="porteur">Porteur</label>
    <input type="text" name="porteur" id="">
    <input type="submit" value="submit">
   </form>
</body>
</html>
