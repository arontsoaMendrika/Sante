<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, main.java.model.Patient" %>
<%!
    // échappe le HTML pour éviter les injections dans l'affichage
    String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    @SuppressWarnings("unchecked")
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des patients</title>
    <style>
        body { font-family: sans-serif; margin: 24px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 6px 10px; text-align: left; }
        th { background: #f0f0f0; }
        form.inline { display: inline; }
    </style>
</head>
<body>
    <h1>Patients</h1>
    <p><a href="<%= ctx %>/patient/form">+ Nouveau patient</a></p>
    <table>
        <tr>
            <th>ID</th><th>Nom</th><th>Prénom</th><th>Sexe</th><th>Date de naissance</th>
            <th>Situation</th><th>Téléphone</th><th>Actions</th>
        </tr>
        <% if (patients == null || patients.isEmpty()) { %>
        <tr><td colspan="8">Aucun patient enregistré.</td></tr>
        <% } else { for (Patient p : patients) { %>
        <tr>
            <td><%= p.getIdPatient() %></td>
            <td><%= esc(p.getNom()) %></td>
            <td><%= esc(p.getPrenom()) %></td>
            <td><%= esc(p.getSexe() == null ? null : p.getSexe().getSexe()) %></td>
            <td><%= esc(p.getDateNaissance() == null ? null : p.getDateNaissance().toString()) %></td>
            <td><%= esc(p.getSituation() == null ? null : p.getSituation().getSituation()) %></td>
            <td><%= esc(p.getTelephone()) %></td>
            <td>
                <a href="<%= ctx %>/patient/details?id_patient=<%= p.getIdPatient() %>">Fiche détaillée</a>
                <a href="<%= ctx %>/patient/edit?id_patient=<%= p.getIdPatient() %>">Modifier</a>
                <form class="inline" action="<%= ctx %>/patient/delete" method="POST"
                      onsubmit="return confirm('Supprimer ce patient ?');">
                    <input type="hidden" name="id_patient" value="<%= p.getIdPatient() %>">
                    <button type="submit">Supprimer</button>
                </form>
            </td>
        </tr>
        <% } } %>
    </table>
</body>
</html>
