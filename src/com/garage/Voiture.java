package com.garage;

public class Voiture extends Vehicule {

  private int nombreporte;	
  
  public Voiture(String ma,String mo,int a,int nbp) {
	  super(ma,mo,a);
	  this.nombreporte=nbp;
	  
  }
  
  @Override
  public void afficherdetails() {
	  System.out.println("infos sur voiture :");
	  super.afficherdetails();
	  System.out.println("nombre de portes : "+nombreporte);
  }
  
}
