package personnages;

public class humain {

	private String nom;
	private String boissonFavorite;
	private int argents;
	
	public humain(String nom, String boissonFavorite, int argents) {
		super();
		this.nom = nom;
		this.boissonFavorite = boissonFavorite;
		this.argents = argents;
	}
	
	public void parler(String texte) {
		System.out.println("(" + this.nom +") - " + texte);
	}
	
	public void direBonjour() {
		parler("Bonjour! Je m'appelle " + getNom() + " et j'aime boire du "+ getBoissonFavorite());
	}

	public String getNom() {
		return nom;
	}

	public String getBoissonFavorite() {
		return boissonFavorite;
	}

	public int getArgents() {
		return argents;
	}
	
	public void boire() {
		parler("Mmmm, un bon verre de " + getBoissonFavorite() + "! GLOUPS !");
	}
	
	private void gagnerArgent(int gain) {
		this.argents += gain;
	}
	
	private void perdreArgent(int perte) {
		this.argents -= perte;
	}
	
	public void acheter(String bien, int prix) {
		if(argents < prix) {
			parler("Je n'ai plus que " + this.argents + " sous en poche. Je ne peux même pas m'offrir "+bien+" à "+prix+" sous.");
		} else {
			parler("J'ai " + this.argents + ". Je vais pouvoir m'offrir " + bien + " à " + prix + "sous.");
			this.perdreArgent(prix);
		}
	}
	
}
