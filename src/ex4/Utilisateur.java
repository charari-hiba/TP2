package ex4;

public class Utilisateur implements Notifiable {

	@Override
	public void recevoirnotification(String message) {
		System.out.println("l'utilisateur : "+nom+"a recu une notification : "+message);
	}
	
	private String nom;
	private String email;
	
	 public String getnom() {
		 return nom;
	 }
	 
	 public String getemail() {
		 return email;
	 }
	 
	public Utilisateur(String nom,String email) {
		this.nom=nom;
		this.email=email;
	}
	
	public String toString() {
		return "Utilisateur : "+nom+ ", mail : "+email;
	}
	
}
