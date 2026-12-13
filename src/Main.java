import java.util.Random;

void sirala(int[] dizi) {
    for (int tur = 0; tur < 50; tur++) {
        int sira = 0;
        while (sira < 49) {
            if (dizi[sira] > dizi[sira + 1]) {
                int yedek = dizi[sira];
                dizi[sira] = dizi[sira + 1];
                dizi[sira + 1] = yedek;
            }
            sira++;
        }
    }
}

void main() {
    int[] sayilar = new int[50];
    Random rand = new Random();

    for (int tur = 0; tur < 50; tur++) {
        sayilar[tur] = rand.nextInt(1000);
    }

    sirala(sayilar);

    System.out.println("sıralanmış");
    for (int sayi : sayilar) {
        System.out.print(sayi + " ");
    }
}
