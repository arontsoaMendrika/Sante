<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, main.java.model.Patient, main.java.model.SituationMatrimoniale, main.java.model.Sexe" %>
<%!
    String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    Patient p = (Patient) request.getAttribute("patient");
    @SuppressWarnings("unchecked")
    List<SituationMatrimoniale> situations = (List<SituationMatrimoniale>) request.getAttribute("situations");
    @SuppressWarnings("unchecked")
    List<Sexe> sexes = (List<Sexe>) request.getAttribute("sexes");
    String erreur = (String) request.getAttribute("erreur");
    String ctx = request.getContextPath();
    boolean modification = p.getIdPatient() > 0;
    String action = ctx + (modification ? "/patient/update" : "/patient/save");
    String dateNaissance = p.getDateNaissance() == null ? "" : p.getDateNaissance().toString();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier" : "Nouveau" %> patient</title>
    <style>
        body { font-family: sans-serif; margin: 24px; }
        label { display: block; margin-top: 10px; }
        input, select { padding: 5px; width: 320px; }
        .erreur { color: #b00020; font-weight: bold; }
    </style>
</head>
<body>
    <h1><%= modification ? "Modifier le patient" : "Nouveau patient" %></h1>
    <% if (erreur != null) { %><p class="erreur"><%= esc(erreur) %></p><% } %>

    <%-- Les name="" sont EXACTEMENT les noms des champs de la classe Patient (situation.id_situation pour l'objet imbriqué) --%>
    <form action="<%= action %>" method="POST">
        <% if (modification) { %>
        <input type="hidden" name="id_patient" value="<%= p.getIdPatient() %>">
        <% } %>

        <label>Nom *<input type="text" name="nom" value="<%= esc(p.getNom()) %>" required></label>
        <label>Prénom *<input type="text" name="prenom" value="<%= esc(p.getPrenom()) %>" required></label>

        <label>Sexe *
            <select name="sexe.id_sexe" required>
                <option value="">-- choisir --</option>
                <% if (sexes != null) { for (Sexe sx : sexes) { %>
                <option value="<%= sx.getIdSexe() %>"
                    <%= p.getSexe() != null && sx.getIdSexe() == p.getSexe().getIdSexe() ? "selected" : "" %>>
                    <%= esc(sx.getSexe()) %></option>
                <% } } %>
            </select>
        </label>

        <label>Date de naissance *<input type="date" name="date_naissance" value="<%= esc(dateNaissance) %>" required></label>
        <label>Lieu de naissance<input type="text" name="lieu_naissance" value="<%= esc(p.getLieuNaissance()) %>"></label>
        <label>Nom du père<input type="text" name="nom_pere" value="<%= esc(p.getNomPere()) %>"></label>
        <label>Nom de la mère<input type="text" name="nom_mere" value="<%= esc(p.getNomMere()) %>"></label>
        <label>Nationalité<input type="text" name="nationalite" value="<%= p.getNationalite() == null ? "Malagasy" : esc(p.getNationalite()) %>"></label>

        <label>Situation matrimoniale
            <select name="situation.id_situation">
                <option value="">-- non précisée --</option>
                <% if (situations != null) { for (SituationMatrimoniale s : situations) { %>
                <option value="<%= s.getIdSituation() %>"
                    <%= p.getSituation() != null && s.getIdSituation() == p.getSituation().getIdSituation() ? "selected" : "" %>>
                    <%= esc(s.getSituation()) %></option>
                <% } } %>
            </select>
        </label>

        <label>Profession<input type="text" name="profession" value="<%= esc(p.getProfession()) %>"></label>
        <label>Adresse<input type="text" name="adresse" value="<%= esc(p.getAdresse()) %>"></label>
        <label>Téléphone<input type="text" name="telephone" value="<%= esc(p.getTelephone()) %>"></label>
        <label>Email<input type="text" name="email" value="<%= esc(p.getEmail()) %>"></label>

        <p>
            <button type="submit">Enregistrer</button>
            <a href="<%= ctx %>/patient/list">Annuler</a>
        </p>
    </form>
</body>
</html>
