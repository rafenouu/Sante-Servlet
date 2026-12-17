<%@page import="model.Patient"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>

<%
    List<Patient> listPatients = (List<Patient>) request.getAttribute("listPatients");
    Exception exception = (Exception) request.getAttribute("exception");
%>

<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Liste medecin</title>
    </head>
    <body>
        <%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/patient'">Reesayer</button>
        <% 
        // --------------------------------------
        } else if (listPatients != null) {
        %>
            <h2>Liste des patients</h2>
            <table border="1">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prenom</th>
                        <TH></TH>
                        <TH></TH>
                    </tr>
                </thead>
                <tbody  id="tbody">
                <%
                // --------------------------------------
                if(!listPatients.isEmpty()) {
                    for (Patient p : listPatients) { 
                %>
                    <tr id="patient_<%= p.getId() %>">
                        <td><%= p.getId() %></td>
                        <td><%= p.getNom() %></td>
                        <td><%= p.getPrenom() %></td>
                        <td><button onclick="removeLine(<%= p.getId() %>)">Remove</button></td>
                        <td><button onclick="window.location.href='/Sante_App/patient?action=F&id=<%= p.getId()%>'">Fiche</button></td>
                    </tr>
                <% 
                // ---------------------------------------
                    }
                    if(request.getAttribute("removeError")!= null) {
                %>
                    <p style="color: red;"><%=request.getAttribute("removeError")%></p>
                <%
                    }
                // --------------------------------------
                
                } else { 
                %>
                    <tr>
                        <td colspan="9">
                            <center>
                                <span style="color: red;">Aucun patient enregistre</span>
                            </center>
                        </td>
                    </tr>
                <% 
                } 
                // --------------------------------------

                %>
                <tr>
                    <td colspan="9">
                        <center>
                            <button onclick=window.location.href="patient/form.jsp">+ Nouveau patient</button>
                        </center>
                    </td>
                </tr>
            </tbody>
        </table>
        <% 
        } 
        // --------------------------------------

        %>

        <!-- Script -->
        <script>
            async function removeLine(id) {
                const remove = confirm("Voulez-vous confirmer votre suppression ?");
                
                if (remove == true) {
                    const params = new URLSearchParams();
                    
                    params.append("action", "D");
                    params.append("id", id);
                    
                    try {
                        const url = "/Sante_App/patient";
                        const response = await fetch(url, {
                            method: "POST",
                            body: params
                        });
                        
                        const text = await response.text();
                        if (!response.ok) {
                            throw new Error("Erreur HTTP " + response.status + " : " + text);
                        }
                        
                        if (text.trim() == "success") {
                            const tbody = document.getElementById("tbody");
                            const child = document.getElementById("patient_" + id);
                            
                            if (child != null) {
                                tbody.removeChild(child);
                            }
                            alert("Patient supprimee !");
                        } else {
                            alert(text);
                        }
                    } catch (error) {
                        alert("Erreur : " + error.message);
                    }
                }
            }
        </script>
    </body>
</html>