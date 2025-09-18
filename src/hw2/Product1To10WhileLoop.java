package hw2;

public class Product1To10WhileLoop {
	public static void main(String[] args) {
		// 請設計一隻Java程式，計算1～10的連乘積(1*2*3*…*10) (用while迴圈)
		int product = 1;
		int i = 1;
		while (i <= 10) {
			product *= i;
			System.out.println(product);
			i ++;
		}

	}

}
