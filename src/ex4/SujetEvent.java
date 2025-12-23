package ex4;

public interface SujetEvent {

	void ajouterobservateur(ObservateurEvent observateur);
	void retirerobservateur(ObservateurEvent observateur);
	void notifierobservateur(String event,Object donne);
}
