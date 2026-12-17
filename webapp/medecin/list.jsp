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
        <%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/medecin'">Reesayer</button>
        <%
        }
        if (listMedecins != null && listSpecialites != null) {
        %>

            <%-- FILTRE MEDECIN --%>
            <h2>Filtre Medecin</h2>
            <form action="<%= request.getContextPath() %>/medecin">
                <input type="hidden" name="action" value="F" />
                <label for="nom">Nom:</label>
                <input type="text" name="nom" /><br /><br />
                
                <label for="specialite">Specialite:
                <% 
                for (Specialite specialite : listSpecialites) {
                %>
                    <input name="specialite" type="checkbox" value="<%= specialite.getId() %>"><%= specialite.getLibelle() %>
                <% 
                } 
                %>
                </label>
                <br /><br />
                <input type="submit" value="Filtrer" />
            </form>
            <hr>

            <%-- LISTE MEDECINS --%>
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
                    <% 
                    if(!listMedecins.isEmpty()) {

                        // BOUCLE MEDECIN
                        for (Medecin m : listMedecins) {
                    %>
                        <tr id="medecin_<%= m.getId() %>">
                            <td><%= m.getId() %></td>
                            <td><%= m.getNom() %></td>
                            <td><%= m.getPrenom() %></td>
                            <td>
                            <%
                            if(m.getListSpecialites()!=null) {
                                if (!m.getListSpecialites().isEmpty()) {
                                    // BOUCLE SPECIALITE DE CHACUN MEDECIN
                                    for (int i = 0; i < m.getListSpecialites().size(); i++) {
                                        out.print(m.getListSpecialites().get(i).getLibelle());
                                        if (i < m.getListSpecialites().size() - 1) {
                                            out.print(", ");
                                        }
                                    }
                                }else{
                                %>
                                <span style="color: red;">Aucune Specialite</span>
                                <%
                                }
                            }
                            %>
                            </td>
                            <td><button onclick="window.location.href='<%= request.getContextPath() %>/medecin?action=FICHE&id=<%= m.getId() %>'">Fiche</button></td>
                        </tr>
                    <%
                    } //FIN BOUCLE MEDECIN
                    
                    // S'IL N'Y A PAS DE MEDECIN
                    } else {
                    %>
                        <tr>
                            <td style="text-align: center;" colspan="4">
                                <span style="color: red;">Aucun Medecin</span>
                            </td>
                        </tr>
                    <%
                    }
                    %>

                    <%-- BOUTON AJOUTER MEDECIN  --%>
                    <tr>
                        <td colspan="5" style="text-align: center;">
                            <button type="button" style="width: 300px;" onclick="window.location.href='<%= request.getContextPath() %>/medecin?action=S'">
                                + Nouveau Medecin
                            </button>
                        </td>
                    </tr>
                </tbody>
            </table>
        <%
        }
        %>
</body>
</html>