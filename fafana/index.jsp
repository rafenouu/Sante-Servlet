<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Consultations - _sante</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <header>
        <div class="container">
            <h1>Gestion Médicale — _sante</h1>
        </div>
    </header>

    <main class="container">
        <div class="card">
            <h2 class="card-title">Liste des consultations</h2>
            <div class="table-responsive">
                <table>
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Patient</th>
                            <th>Médecin</th>
                            <th>Établissement</th>
                            <th>Diagnostic</th>
                            <th>Constantes</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            String url = "jdbc:mysql://localhost:3306/_sante?useSSL=false&serverTimezone=UTC";
              String user = "root";
                            String password = "";

                            String sql = "SELECT c.dateConsultation, c.symptome, c.diagnostic, " +
                                         "c.temperature, c.pulsation, c.pressionSystolique, c.pressionDiastolique, " +
                                         "p.nom AS patient_nom, p.prenom AS patient_prenom, " +
                                         "m.nom AS medecin_nom, m.prenom AS medecin_prenom, " +
                                         "e.libelle AS etablissement " +
                                         "FROM consultations c " +
                                         "INNER JOIN patients p ON c.patient_id = p.id " +
                                         "INNER JOIN medecins m ON c.medecin_id = m.id " +
                                         "INNER JOIN etablissements_medicaux e ON c.etablissement_id = e.id " +
                                         "ORDER BY c.dateConsultation DESC";

                            try {
                                Class.forName("com.mysql.cj.jdbc.Driver");
                                try (Connection conn = DriverManager.getConnection(url, user, password);
                                     Statement stmt = conn.createStatement();
                                     ResultSet rs = stmt.executeQuery(sql)) {

                                    while (rs.next()) {
                        %>
                        <tr>
                            <td><%= rs.getDate("dateConsultation") %></td>
                            <td><%= rs.getString("patient_nom") %> <%= rs.getString("patient_prenom") %></td>
                            <td>Dr. <%= rs.getString("medecin_nom") %> <%= rs.getString("medecin_prenom") %></td>
                            <td><%= rs.getString("etablissement") %></td>
                            <td>
                                <strong><%= rs.getString("diagnostic") %></strong><br>
                                <small><%= rs.getString("symptome") %></small>
                            </td>
                            <td>
                                <span class="badge"><%= rs.getBigDecimal("temperature") %> °C</span>
                                <span class="badge"><%= rs.getBigDecimal("pulsation") %> bpm</span>
                                <span class="badge"><%= rs.getBigDecimal("pressionSystolique") %>/<%= rs.getBigDecimal("pressionDiastolique") %> mmHg</span>
                            </td>
                        </tr>
                        <%
                                    }
                                }
                            } catch (Exception e) {
                        %>
                        <tr>
                            <td colspan="6" style="color: red;">Erreur : <%= e.getMessage() %></td>
                        </tr>
                        <%
                            }
                        %>
                    </tbody>
                </table>
            </div>
        </div>
    </main>
</body>
</html>
