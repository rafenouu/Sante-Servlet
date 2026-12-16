// Exemple d'utilisation des données JSON de _sante
const santeData = {
    patients: [
        { id: 1, nom: "Andria", prenom: "Hery", genre: "H", adresse: "Analakely" },
        { id: 2, nom: "Rasoamanarivo", prenom: "Soa", genre: "F", adresse: "Ivandry" },
        { id: 5, nom: "Randrianarisoa", prenom: "Lova", genre: "F", adresse: "Isotry" }
    ],
    medecins: [
        { id: 1, nom: "Rakoto", prenom: "Jean" },
        { id: 3, nom: "Rabe", prenom: "Marc" },
        { id: 7, nom: "Raharison", prenom: "Faly" }
    ],
    consultations: [
        { id: 1, patient_id: 5, medecin_id: 1, dateConsultation: "2026-11-10", diagnostic: "Hypertension artérielle légère", temperature: 36.8 },
        { id: 2, patient_id: 6, medecin_id: 7, dateConsultation: "2026-11-18", diagnostic: "Bronchite aiguë", temperature: 38.4 }
    ]
};

// 1. Fonction pour afficher les consultations avec les noms complets
function afficherConsultations(data) {
    data.consultations.forEach(consult => {
        const patient = data.patients.find(p => p.id === consult.patient_id);
        const medecin = data.medecins.find(m => m.id === consult.medecin_id);

        const nomPatient = patient ? `${patient.nom} ${patient.prenom}` : "Patient inconnu";
        const nomMedecin = medecin ? `Dr. ${medecin.nom}` : "Médecin inconnu";

        console.log(`[${consult.dateConsultation}] ${nomPatient} -> ${nomMedecin} : ${consult.diagnostic} (${consult.temperature}°C)`);
    });
}

// 2. Fonction de recherche d'un patient par nom ou prénom
function rechercherPatient(terme) {
    const recherche = terme.toLowerCase();
    return santeData.patients.filter(p =>
        p.nom.toLowerCase().includes(recherche) ||
        p.prenom.toLowerCase().includes(recherche)
    );
}

// Exécution
afficherConsultations(santeData);
console.log("Résultat recherche :", rechercherPatient("Soa"));
