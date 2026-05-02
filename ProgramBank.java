class Bank {


    void transferUang(int jumlah, String rekeningTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah +
                " ke rekening " + rekeningTujuan);
    }

    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {
        System.out.println("Transfer sebesar Rp" + jumlah +
                " ke rekening " + rekeningTujuan +
                " bank " + bankTujuan);
    }

    void transferUang(int jumlah, String rekeningTujuan,
                      String bankTujuan, String berita) {
        System.out.println("Transfer sebesar Rp" + jumlah +
                " ke rekening " + rekeningTujuan +
                " bank " + bankTujuan +
                " dengan berita: " + berita);
    }

    
    void sukuBunga() {
        System.out.println("Suku Bunga standar adalah 3%");
    }

    
    int hitungBiayaTransfer(String bankTujuan) {
        if (bankTujuan.equalsIgnoreCase("BNI")) {
            return 2500;
        } else if (bankTujuan.equalsIgnoreCase("BCA")) {
            return 5000;
        } else {
            return 6500;
        }
    }
}


class BankBNI extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku Bunga BNI adalah 4%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {

        bankTujuan = "BNI";

        int biaya = hitungBiayaTransfer(bankTujuan);

        System.out.println("Transfer sebesar Rp" + jumlah +
                " ke rekening " + rekeningTujuan +
                " bank " + bankTujuan);

        System.out.println("Biaya transfer: Rp" + biaya);
    }
}


class BankBCA extends Bank {

    @Override
    void sukuBunga() {
        System.out.println("Suku Bunga BCA adalah 4.5%");
    }

    @Override
    void transferUang(int jumlah, String rekeningTujuan, String bankTujuan) {

        bankTujuan = "BCA";

        int biaya = hitungBiayaTransfer(bankTujuan);

        System.out.println("Transfer sebesar Rp" + jumlah +
                " ke rekening " + rekeningTujuan +
                " bank " + bankTujuan);

        System.out.println("Biaya transfer: Rp" + biaya);
    }
}


public class ProgramBank {

    public static void main(String[] args) {

        System.out.println("=== METHOD OVERLOADING ===");

        Bank bank = new Bank();

        bank.transferUang(500000, "123456789");

        bank.transferUang(750000,
                "987654321",
                "Mandiri");

        bank.transferUang(1000000,
                "111222333",
                "BRI",
                "Pembayaran Kuliah");

        bank.sukuBunga();

        System.out.println("\n=== METHOD OVERRIDING ===");

        BankBNI bni = new BankBNI();

        bni.sukuBunga();

        bni.transferUang(200000,
                "444555666",
                "ApaSaja");

        System.out.println();

        BankBCA bca = new BankBCA();

        bca.sukuBunga();

        bca.transferUang(300000,
                "777888999",
                "ApaSaja");
    }
}