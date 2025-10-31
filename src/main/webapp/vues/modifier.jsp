<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.estn.dao.entities.Client" %>
<%
Client client = (Client) request.getAttribute("client");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Modifier Client</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5 d-flex justify-content-center">
    <div class="card w-50">
        <div class="card-header bg-primary text-white"><h4>Modifier Client</h4></div>
        <div class="card-body">
            <form method="POST" action="modifier.do">
                <input type="hidden" name="idClient" value="<%= client.getId() %>">
                <div class="mb-3">
                    <label class="form-label">Nom :</label>
                    <input type="text" name="nom" class="form-control" value="<%= client.getNom() %>" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Prénom :</label>
                    <input type="text" name="prenom" class="form-control" value="<%= client.getPrenom() %>" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Age :</label>
                    <input type="number" name="age" class="form-control" value="<%= client.getAge() %>" required>
                </div>
                <button type="submit" class="btn btn-primary">Modifier</button>
                <a href="acceuil.do" class="btn btn-secondary ms-2">Annuler</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>





