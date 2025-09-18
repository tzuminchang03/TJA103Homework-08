package hw2;

public class PrintRequestedContent {
	public static void main(String[] args) {
		/*
		 * 請設計一隻Java程式，輸出結果為以下： 1 4 9 16 25 36 49 64 81 100
		 */

		
		for (int j = 0; j < 100;) {
			for (int i = 1; i <= 20; i++) {
				if (i % 2 != 0) {
					j = j + i;
					System.out.print(j + "\t");
					
				}
				
			}

		}
		

	}

}
