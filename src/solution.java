import java.util.Random;
import java.util.Scanner;

public class solution {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Random random = new Random();

		System.out.println("SAYI TAHMİN OYUNUNA HOŞGELDİNİZ");

		while (true) {
			System.out.print("Sayı aralığı kaçta başlasın? ");
			int start = scanner.nextInt();
			System.out.print("Sayı aralığı kaçta bitsin? ");
			int last = scanner.nextInt();

			int rastgeleSayi = random.nextInt(last,start);

			System.out.print("Hak sayısını giriniz: ");
			int haksayisi = scanner.nextInt();
			int syc = 0;

			while (haksayisi > 0) {
				syc++;
				System.out.print("Lütfen bir sayı giriniz: ");
				int sayi = scanner.nextInt();

				if (sayi == rastgeleSayi) {
					System.out.println("Tebrikler, doğru tahmin! ==> " + sayi);
					System.out.println(syc + ". denemede buldunuz.");
					break;
				}

				haksayisi--;

				if (sayi > rastgeleSayi) {
					System.out.println("Daha küçük bir sayı giriniz.");
				} else {
					System.out.println("Daha büyük bir sayı giriniz.");
				}

				if (haksayisi == 0) {
					System.out.println("Üzgünüm, hakkınız bitti. Doğru sayı: " + rastgeleSayi);
				} else {
					System.out.println("Kalan hakkınız: " + haksayisi);
				}
			}

			System.out.print("Tekrar oynamak ister misiniz? (e/h): ");
			scanner.nextLine(); // buffer temizle
			String cevap = scanner.nextLine();

			if (cevap.equalsIgnoreCase("h")) {
				System.out.println("Oyun bitti. Görüşmek üzere!");
				break;
			}
		}

		scanner.close();
	}
}
