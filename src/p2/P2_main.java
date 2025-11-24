package p2;

public class P2_main {
	public static void main(String[] args) {
		
		int [] numbers = {67,1,3,67,8};
		int max = 0;
		int minIndex = 0;
		
		for (int i=0; i<= numbers.length-1; i++) {
			
			if (numbers[i] > max) {
				max = numbers[i];
				minIndex = i;
			}
			
		}
		System.out.println (max);
		System.out.println (minIndex);
	}

}
