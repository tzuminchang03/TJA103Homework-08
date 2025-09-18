package hw2;

public class TestLottery {
	public static void main(String[] args) {
		/*
		 * 阿文很熱衷大樂透(1 ～ 49)，但他不喜歡有4的數字，不論是個位數或是十位數。請設計一隻程式， 
		 * 輸出結果為阿文可以選擇的數字有哪些？總共有幾個？
		 */

		int i = 1;
		int j = 0;
		for(; i <= 39; i++) {
			switch(i) {
			case 4:
				break;
			case 14:
				break;
			case 24:
				break;
			case 34:
				break;
			default:	
				System.out.print(i + " ");
				j++;
				
			}
			
			
		}
		System.out.println();
		System.out.print("可以選擇的數字總共有: " + j + "個");
	}

}
