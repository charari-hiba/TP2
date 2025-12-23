package com.company;

public class Project {

	private String nomproject;
	private Developer[] equipe;
	private int nombredeveloppeurs;
	
	public Project(String np) {
		this.nomproject=np;
		this.equipe=new Developer[5];
		this.nombredeveloppeurs=0;
	}
	
	public void ajouterdev(Developer dev) {
		if(equipe.length>nombredeveloppeurs) {
			equipe[nombredeveloppeurs]=dev;
			nombredeveloppeurs++;
		}else {
			System.out.println("equipe pleine !!");
		}
	}
	
	public void afficherequipe() {
		System.out.println("nom du project : "+nomproject);
		for(int i=0;i<nombredeveloppeurs;i++) {
		System.out.println("developer "+(i+1)+" : "+equipe[i].getnom());
				
	}
}
	
}
