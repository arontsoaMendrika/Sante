<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="main.java.model.Patient" %>
<%!
    String esc(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    Patient p = (Patient) request.getAttribute("patient");
    Boolean qrDisponible = (Boolean) request.getAttribute("qrDisponible");
    String qrUrl = (String) request.getAttribute("qrUrl");
    String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Fiche patient — <%= esc(p.getNom()) %> <%= esc(p.getPrenom()) %></title>
    <style>
        body { font-family: sans-serif; margin: 24px auto; max-width: 900px; padding: 0 16px; color: #202124; }
        .fiche { display: grid; grid-template-columns: minmax(0, 1fr) 220px; gap: 28px; align-items: start; }
        dl { display: grid; grid-template-columns: minmax(150px, 220px) 1fr; gap: 10px 16px; }
        dt { font-weight: 600; } dd { margin: 0; overflow-wrap: anywhere; }
        .qr { text-align: center; border: 1px solid #ddd; border-radius: 8px; padding: 16px; }
        .qr img { width: 180px; max-width: 100%; height: auto; }
        @media (max-width: 620px) { .fiche { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
    <p><a href="<%= ctx %>/patient/list">← Retour à la liste</a></p>
    <h1>Fiche détaillée du patient</h1>
    <div class="fiche">
        <dl>
            <dt>Identifiant</dt><dd><%= p.getIdPatient() %></dd>
            <dt>Nom</dt><dd><%= esc(p.getNom()) %></dd>
            <dt>Prénom</dt><dd><%= esc(p.getPrenom()) %></dd>
            <dt>Sexe</dt><dd><%= esc(p.getSexe() == null ? null : p.getSexe().getSexe()) %></dd>
            <dt>Date de naissance</dt><dd><%= esc(p.getDateNaissance() == null ? null : p.getDateNaissance().toString()) %></dd>
            <dt>Lieu de naissance</dt><dd><%= esc(p.getLieuNaissance()) %></dd>
            <dt>Nom du père</dt><dd><%= esc(p.getNomPere()) %></dd>
            <dt>Nom de la mère</dt><dd><%= esc(p.getNomMere()) %></dd>
            <dt>Nationalité</dt><dd><%= esc(p.getNationalite()) %></dd>
            <dt>Situation matrimoniale</dt><dd><%= esc(p.getSituation() == null ? null : p.getSituation().getSituation()) %></dd>
            <dt>Profession</dt><dd><%= esc(p.getProfession()) %></dd>
            <dt>Adresse</dt><dd><%= esc(p.getAdresse()) %></dd>
            <dt>Téléphone</dt><dd><%= esc(p.getTelephone()) %></dd>
            <dt>Email</dt><dd><%= esc(p.getEmail()) %></dd>
        </dl>
        <aside class="qr">
            <h2>QR code</h2>
            <% if (Boolean.TRUE.equals(qrDisponible)) { %>
                <img src="<%= esc(qrUrl) %>" alt="QR code de <%= esc(p.getNom()) %> <%= esc(p.getPrenom()) %>">
                <p>Scannez pour ouvrir cette fiche.</p>
            <% } else { %>
                <p>QR code absent pour ce patient. Relancez le générateur global si ce patient existait avant l'activation de la génération automatique.</p>
            <% } %>
        </aside>
    </div>
    <p><a href="<%= ctx %>/patient/edit?id_patient=<%= p.getIdPatient() %>">Modifier la fiche</a></p>
</body>
</html>
