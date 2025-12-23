package EX3;
import static java.lang.Math.*;

public class Cercle extends Form{
	
	private double rayon;
	
	public double getrayon() {
		return rayon;
	}
	
	public Cercle(double r) {
		this.rayon=r;

	}
	
	public double calculeraire() {
		return PI * pow(rayon,2);
	}
	
	public void affichertype() {
		super.affichertype();
		System.out.println("Cercle");
	}
	

}
