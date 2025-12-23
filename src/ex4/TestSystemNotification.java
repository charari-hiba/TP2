package ex4;

public abstract class TestSystemNotification {

	public static void main(String[] args) {
	Utilisateur U1=new Utilisateur("hiba","hiba555@gmail.com");
	Utilisateur U2=new Utilisateur("asmaa","asmaa222@gmail.com");
	
	ServiceNotification S1=new ServiceNotification("emailsender");
	ServiceNotification S2=new ServiceNotification("smssender");
	
	SystemSurveillance S=new SystemSurveillance("systemSecurite");
	
	S.ajouterobservateur(S1);
	S.ajouterobservateur(S2);
	
	System.out.println(" ");
	
	S.notifierobservateur("alertecritique", U1);
	
	System.out.println(" ");
	
	S.notifierobservateur("nouvellecommande", U2);
	
	
		
	
	

	}

}
