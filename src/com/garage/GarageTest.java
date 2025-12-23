package com.garage;

public class GarageTest {

	public static void main(String[] args) {
		
		Voiture V=new Voiture("Porcshe","911 turbo s",2027,2);
		Moto M=new Moto("Kawasaki","Ninja h2r",2027,4);
		
		V.afficherdetails();
		M.afficherdetails();
		
		//en montrons le polymorphisme
        Vehicule V1=new Voiture("Porcshe","911 turbo s",2027,2);
		Vehicule V2=new Moto("Kawasaki","Ninja h2r",2027,4);
		
		V1.afficherdetails();
		V2.afficherdetails();
		

	}

}
