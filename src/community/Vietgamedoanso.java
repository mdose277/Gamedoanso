package community;
import java.util.Random;
import java.util.Scanner;


public class Vietgamedoanso {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();
		
		boolean choiTiep = true ;
		
		while(choiTiep) {
			int soMay = rd.nextInt(101);
			int soLanDoan = 0;
			boolean win = false;
			System.out.println("=== Game Doan So ===");
			
			while(soLanDoan <7) {
				System.out.print("Nhap so bann doan (0-100): ");
				int doan = sc.nextInt();
				soLanDoan++;
				
				if(doan == soMay) {
					System.out.println("Win!Ban doan dung");
					win = true;
					break;
				}else if (doan < soMay) {
					System.out.println("Sai!So ban doan nho hon.");
				}else {
					System.out.println("Sai!So ban doan lon hon");
				}
				System.out.println("Con lai"+(7 - soLanDoan)+"lan");
			
				}
			if (!win) {
				System.out.println("LOST!Game Over");
				System.out.println("So dung la: " + soMay);
				
				
			}
			System.out.print("Ban co muon choi tiep?");
			String tl = sc.next();
			choiTiep = tl.equalsIgnoreCase("y");
			
		}
		System.out.println("Cam on ban da choi!");
		sc.close();
		
		
	}
	

}
