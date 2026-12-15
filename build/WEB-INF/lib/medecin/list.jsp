<%@page import="model.Medecin"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="model.Specialite" %>

<%
    List<Specialite> listSpecialites = (List<Specialite>) request.getAttribute("listSpecialites");
    List<Medecin> listMedecins = (List<Medecin>) request.getAttribute("listMedecins");  
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Liste patient</title>
    </head>
    <body>
    <h2>Liste des medecins</h2>
        
        <%
            if (listSpecialites != null) {
            %>
                <h2>Filtre Medecin</h2>
    <form action="/Sante_App/medecin" method="get">
        <input type="hidden" name="action" value="F">
      <label for="nom">Nom:</label>
      <input type="text" id="nom" name="nom" /><br>
      <br />
      <label for="specialite">Specialite:
      <% 
      for (Specialite specialite : listSpecialites) {
          %>
              <input name="specialite" type="checkbox" value="<%= specialite.getId() %>"><%= specialite.getLibelle() %></option>
              <% 
            } 
            %>
        </label>
        <br /><br>
      <input type="submit" value="Filtrer" />
    </select>
    </form>
        <hr>
            <%
            }
            if (exception != null) {
            %>
            <p class="error" style="color: red;"><%= exception.getMessage() %></p>
            <a href="/Sante_App/medecin"></a>
            <%
            }
            else if (listMedecins != null) {
            %>
            <h2>Liste des Medecins</h2>
            <table border="1">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prenom</th>
                        <th>Specialite</th>

                    </tr>
                </thead>
                <tbody  id="tbody">
                    <%if(!listMedecins.isEmpty()) {
                    for (Medecin m : listMedecins) { %>
                    <tr id="patient_<%= m.getId() %>">
                        <td><%= m.getId() %></td>
                        <td><%= m.getNom() %></td>
                        <td><%= m.getPrenom() %></td>
                        <td>
                        <% 
                        for (int i = 0; i < m.getListSpecialites().size(); i++) {
                            out.print(m.getListSpecialites().get(i).getLibelle());
                            if (i < m.getListSpecialites().size() - 1) {
                                out.print(", ");
                            }
                        } 
                        %>
                        </td>
                    </tr>
                    <%
                    } //fin boucle for
                } else {
                %>
                <tr>
                    <td colspan="9">
                        <center>
                            <span style="color: red;">Aucun</span>
                        </center>
                    </td>
                </tr>
                <%
                }
            %>
            <tr>
                <td colspan="9">
                    <center>
                        <button onclick="window.location.href='medecin?action=S'">+ Nouveau Medecin</button>
                    </center>
                </td>
            </tr>
        </tbody>
    </table>
    <% } %>
</body>
</html>