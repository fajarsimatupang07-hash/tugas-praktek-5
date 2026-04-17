public class MainGateway {
    public static void main(String[] args) {
        // Pembuatan Array bertipe Payment (Upcasting)
        // Upcasting: Mengubah objek anak menjadi referensi bapak
        Payment[] daftarPembayaran = {
            new EWallet(),    // Upcasting otomatis
            new CreditCard()  // Upcasting otomatis
        };

        // Looping untuk menjalankan Polimorfisme
        for (Payment p : daftarPembayaran) {
            p.process(100000);

            // Pengecekan wujud asli menggunakan instanceof
            if (p instanceof EWallet) {
                // Downcasting: Mengembalikan referensi bapak ke tipe anak
                EWallet dompet = (EWallet) p;
                dompet.inputPin();
            }
            System.out.println("------------------------------------");
        }
    }
}
