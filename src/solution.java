import java.util.Random;
import java.util.Scanner;

public class solution {
	public static void main(String[] args) {

		String string = "Sayı Tahmin Oyununa Hoşgeldiniz";
		System.out.println(string.toUpperCase());

		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.println("Sayı Aralığı Kaçta Başlasın ? ");
		int start = scanner.nextInt();
		System.out.println("Sayı Aralığı Kaçta Bitsin ? ");
		int last = scanner.nextInt();
		int rastgeleSayi = random.nextInt(start, last);
		System.out.println("Hak sayısını giriniz...");
		int haksayisi = scanner.nextInt();
		int syc = 0;

		while (haksayisi > 0) {
			syc++;
			System.out.println("Lütfen bir sayı giriniz: ");
			int sayi = scanner.nextInt();

			if (sayi == rastgeleSayi) {
				System.out.println("Tebrikler sayıyı doğru tahmin ettiniz! ===> " + sayi + " == " + rastgeleSayi);
				System.out.println(syc + ". denemede buldunuz.");
				break;
			}

			haksayisi--;

			if (sayi > rastgeleSayi) {
				System.out.println("Daha küçük bir sayı giriniz.");
			}

			else {
				System.out.println("Daha büyük bir sayı giriniz.");
			}

			if (haksayisi == 0) {

				System.out.println("Üzgünüm, hakkınız bitti. Doğru sayı: " + rastgeleSayi);
			} else {
				System.out.println("Kalan hakkınız: " + haksayisi);
			}
		}

		scanner.close();
	}
}
