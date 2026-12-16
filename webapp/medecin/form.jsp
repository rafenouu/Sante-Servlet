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
<%
		// S'IL Y A UNE EXCEPTION
        if (exception != null) {
        %>
            <p style="color: red;"><%= exception.getMessage() %></p><br />
            <button onclick="window.location.href='<%= request.getContextPath() %>/medecin'">Liste des medecins</button>
		<%
		}
		%>

		<%
		// FORMULAIRE
		if (listSpecialites != null) {
		%>
			<h2>Formulaire Medecin</h2>
			<form action="/Sante_App/medecin" method="post">
				<table border="1">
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
								<option disabled>-- Choisir --</option>
								<option value="H">Homme</option>
								<option value="F">Femme</option>
							</select>
						</td>
					</tr>
					<tr>
						<th>Specialite</th>
						<td>
							<%
							// BOUCLE DE TOUS LES SPECIALITES DANS LA BDD
							for (Specialite specialites : listSpecialites) {
							%>
								<input type="checkbox" name="specialites" value="<%= specialites.getId() %>" /><%= specialites.getLibelle() %>
							<%
							}
							%>
						</td>
					</tr>
					<tr>
						<td colspan="2"><button style="width: 300px" type="submit">Enregistrer</button></td>
					</tr>
				</table>
			</form>
		<%
		}
		%>
	</body>
</html>