<%@page import="model.Medecin"%>
<%@page import="model.Specialite"%>
<%@page import="java.util.List"%>
<%
    List<Specialite> listSpecialites = (List<Specialite>) request.getAttribute("listSpecialites");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Formulaire Medecin</title>
    </head> 
    <body>
        <h2>Formulaire Medecin</h2>

        <%
            if (exception != null){
            %>
            <span style="color : red;"><%= exception.getMessage()%></span>
            <%
            }
        %>

        <form action="/Sante_App/medecin" method="post">
            <table border="0">
                <tr>
                    <th>Nom</th>
                    <td><input type="text" name="nom" required /></td>
                </tr>
                <tr>
                    <th>Prenom</th>
                    <td><input type="text" name="prenom" required /></td>
                </tr>
                <tr>
                    <th>Date de naissance</th>
                    <td><input type="date" name="dateNaissance" required /></td>
                </tr>
                <tr>
                    <th>Lieu de naissance</th>
                    <td><input type="text" name="lieuNaissance" required /></td>
                </tr>
                <tr>
                    <th>Genre</th>
                    <td>
                        <select name="genre" required>
                            <option value="" disabled selected>-- Choisir --</option>
                            <option value="H">Homme</option>
                            <option value="F">Femme</option>
                        </select>
                    </td>
                </tr>
                <tr><hr>
                            <th>Specialite</th>
                            <td>
                <%
                    if (listSpecialites != null) {
                        for (Specialite specialites : listSpecialites) {
                        %>
                                    <input type="checkbox" name="specialites" value="<%= specialites.getId() %>" />
                                    <%= specialites.getLibelle().trim() %>
                        <%
                        } //fin de for specialites
                    } //fin de if
                %>
                            </td>
                        </tr>
                <tr>
                    <th></th>
                    <td><button type="submit">Enregistrer</button></td>
                </tr>
            </table>
        </form>
    </body>
</html>