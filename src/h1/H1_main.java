package h1;

public class H1_main {
	public static void main(String[] args) {
		
		int [] myArray = {1,2,3,4,5,6};
		int [] myHilfsarray = new int [myArray.length];
		int b = myArray.length-1;
		
		for (int i=0; i<=myArray.length-1; i++) {
			
			myHilfsarray[i] = myArray[b];
			System.out.println (myHilfsarray[i]);
			b = b-1;
			
		}
		myArray = myHilfsarray;
	}

}
