package EX3;

public class TabPolym {

	public static void main(String[] args) {
	
		Form[] obj= {	new Rectangle(4,2),new Cercle(2)	};

		for(int i=0;i<obj.length;i++) {
			
			obj[i].affichertype();
			
			if(obj[i] instanceof Cercle) {
			System.out.println("rayon du cercle :"+((Cercle) obj[i]).getrayon());
			}
			if(obj[i] instanceof Rectangle) {
				System.out.println("longeur du rectangle :"+((Rectangle) obj[i]).getlongeur());
				System.out.println("largeur du rectangle :"+((Rectangle) obj[i]).getlargeur());
				}
			
			System.out.println("surface :"+obj[i].calculeraire());
			
			
		}
		testercast();
		
}
	
	public static void testercast() {
		Form c=new Cercle(3);
		if(c instanceof Cercle) {
			Cercle c1=(Cercle) c;
			System.out.println("downcast reussie !!");
		}else {
			System.out.println("downcast echoue !!");
		}
		Rectangle  rg=(Rectangle)c;
		
	}
	
	
	
	
}