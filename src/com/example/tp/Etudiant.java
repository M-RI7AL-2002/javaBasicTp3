package com.example.tp;

public class Etudiant {
	public Etudiant( String nom, String prenom) {
		super();
		this.id = ++compteur;
		this.nom = nom;
		this.prenom = prenom;
	
	}
	private static int compteur = 0;
    private final int id;
    private String nom;
    private String prenom;
    private double[] notes= new double [1];
    private int nbNotes=0;
    private Filiere filiere;
    
    
    
    
    public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public double[] getNotes() {
		return notes;
	}

	public void setNotes(double[] notes) {
		this.notes = notes;
	}

	public Filiere getFiliere() {
		return filiere;
	}

	public void setFiliere(Filiere filiere) {
		this.filiere = filiere;
	}

	public int getId() {
		return id;
	}

	public void ajouterNote(double note) {
 
        if (nbNotes == notes.length) {
            double[] tmp = new double[notes.length * 2];
            System.arraycopy(notes, 0, tmp, 0, notes.length);
            notes = tmp;
        }
        notes[nbNotes++] = note;
    }
    
    public double calculerMoyenne() {
        if (nbNotes == 0) return 0.0;
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }
    public void afficherNotes() {
        System.out.print("Notes de " + nom + " " + prenom + " : ");
        for (int i = 0; i < nbNotes; i++) {
            System.out.print(notes[i]);
            if (i < nbNotes - 1) System.out.print(", ");
        }
        System.out.println();
    }
    @Override
    public String toString() {
        return "Etudiant[id=" + id +
               ", nom=" + nom +
               ", prenom=" + prenom +
               ", moyenne=" + String.format("%.2f", calculerMoyenne()) +
               "]";
    }
    
}
