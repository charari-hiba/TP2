package EX3;

public class Rectangle extends Form{
	
	private double largeur;
	private double longeur;
	
	public double getlargeur() {
		return largeur;
	}
	
	public double getlongeur() {
		return longeur;
	}
	
	public Rectangle(double la,double lo) {
		this.largeur=la;
		this.longeur=lo;

	}
	
	public double calculeraire() {
		return  (largeur*longeur);
	}
	
	public void affichertype() {
		super.affichertype();
		System.out.println("Rectangle");
	}
	

}
