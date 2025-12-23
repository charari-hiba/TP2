package ex4;
import java.util.List;
import java.util.ArrayList;

public class SystemSurveillance implements SujetEvent {

	private String nomsysteme;
	private List<ObservateurEvent>Observateurs;
	
	public SystemSurveillance(String nomsystem) {
		this.nomsysteme=nomsystem;
		this.Observateurs=new ArrayList<>();
	}
	@Override
	public void ajouterobservateur(ObservateurEvent observateur) {
		Observateurs.add(observateur);
		System.out.println("l'observateur est ajoute au systeme :"+nomsysteme+" correctement");
	}
	
	@Override
	public void retirerobservateur(ObservateurEvent observateur) {
		Observateurs.remove(observateur);
		System.out.println("l'observateur : "+observateur+"est retire du systeme : "+nomsysteme+" correctement");
		
	}
	
	@Override
	public void notifierobservateur(String event,Object donne) {
		for(ObservateurEvent obs:Observateurs) {
			obs.mettreajour(event, donne);
		}
		System.out.println("les observateurs sont notifies pour l'evenement :"+event);
	}
}
