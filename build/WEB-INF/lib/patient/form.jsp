

<!DOCTYPE html>
<html lang="fr">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Formulaire patient</title>
  </head>
  <body>

    <h2>Formulaire patient</h2>

    <form action="/Sante_App/patient" method="post">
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
        <tr>
          <th>Contact</th>
          <td><input type="number" name="contact" /></td>
        </tr>
        <tr>
          <th>Numero CIN</th>
          <td><input type="number" name="cin" /></td>
        </tr>
        <tr>
          <th>Adresse</th>
          <td><input type="text" name="adresse" /></td>
        </tr>
        <tr>
          <th></th>
          <td><button type="submit">Enregistrer</button></td>
        </tr>
      </table>
      <a href="../patient">- Liste des patients</a><br /><br />
      <input type="hidden" name="action" value="A">
    </form>
  </body>
</html>
