package tests;

import java.util.Scanner;

public class collectionsTest {
	
	public static void main(String ... args) {
		//Scanner si = new Scanner(System.in);
		//while(si.hasNext()) {
		String str =""; //si.next();
		switch(str) {
			case "1": System.out.println("1");
				break;
			case "2": System.out.println("2");
				break;
			case "3": System.out.println("3");
				break;
			default: System.out.println("default");
				break;
		}
		//}
		int[] cnt = new int[11];
		
		for(int i=0;i<1000000; i++) {
			int k = (int)Math.round(Math.random()*100);
			if(k>=50 && k<=60) {
				cnt[k-50]++;
			}
			
		}
		int j=0;
		for(int i=0, l=1;i<=10 &&l<=10;i++, l++) {
			System.out.println("cnt "+i+" "+ cnt[i]);
		}
	}
	

}
