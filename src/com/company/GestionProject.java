package com.company;

public class GestionProject {

	public static void main(String[] args) {
		
		Developer D1=new Developer("hiba");
		Developer D2=new Developer("mia");
		Developer D3=new Developer("reda");
		
		Project p=new Project("alpha");
		
		p.ajouterdev(D1);
		p.ajouterdev(D2);
		p.ajouterdev(D3);
		
		p.afficherequipe();
		

	}

}
