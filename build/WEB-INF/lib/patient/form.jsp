<%
    Exception exception = (Exception) request.getAttribute("exception");
%>
<!DOCTYPE html>
<html lang="fr">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Formulaire patient</title>
  </head>
  <body>

    <%
	// S'IL Y A UNE EXCEPTION
    if (exception != null) {
        %>
        <p style="color: red;"><%= exception.getMessage() %></p><br />
        <button onclick="window.location.href='<%= request.getContextPath() %>/consultation'">List des consultations</button>
    <%
    }
    %>
  
    <h2>Formulaire patient</h2>

    <form action="<%= request.getContextPath() %>/patient" method="post">
      <table border="1">
        <tr>
          <th>Nom</th>
          <td>
            <input type="text" name="nom" style="width: 200px" required />
          </td>
        </tr>
        <tr>
          <th>Prenom</th>
          <td>
            <input type="text" name="prenom" style="width: 200px" required />
          </td>
        </tr>
        <tr>
          <th>Date de naissance</th>
          <td>
            <input
              type="date"
              name="dateNaissance"
              style="width: 200px"
              required
            />
          </td>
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
        <tr>
          <th>Contact</th>
          <td><input type="number" name="contact" style="width: 200px" /></td>
        </tr>
        <tr>
          <th>Numero CIN</th>
          <td><input type="number" name="cin" style="width: 200px" /></td>
        </tr>
        <tr>
          <th>Adresse</th>
          <td><input type="text" name="adresse" style="width: 200px" /></td>
        </tr>
        <tr>
          <td colspan="2" style="text-align: center">
            <button style="width: 300px; "type="submit">Enregistrer</button>
          </td>
        </tr>
      </table>
      <button onclick="window.location.href = '<%= request.getContextPath()%>/patient'">- Liste des patients</button>
      <br /><br />
      <input type="hidden" name="action" value="A" />
    </form>
  </body>
</html>
