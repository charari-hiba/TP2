package ex4;

public class ServiceNotification implements ObservateurEvent{

	private String typeservice;
	
	
public ServiceNotification(String typeservice) {
	this.typeservice=typeservice;
}
@Override
public void mettreajour(String event,Object donne) {
switch(typeservice)	{
case "emailsender":
	System.out.println("service email : envoi d'un email pour l'evenement "+event);
	if(donne instanceof Utilisateur) {
		((Utilisateur)donne).recevoirnotification("message par email lie a l'evenement : "+event);
	}break;
case "smssender":
	System.out.println("service sms : envoi d'un sms pour l'evenement "+event);
	if(donne instanceof Utilisateur) {
		((Utilisateur)donne).recevoirnotification("message par sms lie a l'evenement : "+event);
	}break;
	default:
		System.out.println("service inconnu : type de service non reconnu");
	}
}
}

