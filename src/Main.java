
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import java.util.Random;
public class Main {
    static Scanner input = new Scanner(System.in);
    static int aktifKullaniciID = -1;
    static String aktifKullaniciIsim = "";
    public static void main(String[] args) {

        anaMenu();

    }
    public static void anaMenu() {
        while (true) {
            System.out.println("\n1- Giriş Yap\n2- Üye Ol\n0- Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = input.nextInt();
            switch (secim) {
                case 1:
                    girisYap();
                    break;
                case 2:
                    uyeOl();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Geçersiz giriş!");
            }
        }
    }
    public static void girisYap() {
        System.out.print("Öğrenci No: ");
        String no = input.next();
        System.out.print("Şifre: ");
        String sifre = input.next();

        try (Connection con = veritabani.connect()) {
            PreparedStatement st = con.prepareStatement("SELECT * FROM kullanicilar WHERE ogrenciNo=? AND sifre=?");
            st.setString(1, no);
            st.setString(2, sifre);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                aktifKullaniciID = rs.getInt("id");
                aktifKullaniciIsim = rs.getString("isim");
                System.out.println("Hoş geldiniz, " + aktifKullaniciIsim + "!");
                menu();
            } else {
                System.out.println("Hatalı giriş.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void uyeOl() {
        System.out.print("İsim: ");
        String isim = input.next();
        System.out.print("Öğrenci No: ");
        String no = input.next();
        System.out.print("Şifre: ");
        String sifre = input.next();

        try (Connection con = veritabani.connect()) {
            PreparedStatement st = con.prepareStatement("INSERT INTO kullanicilar (isim, ogrenciNo, sifre) VALUES (?, ?, ?)");
            st.setString(1, isim);
            st.setString(2, no);
            st.setString(3, sifre);
            st.executeUpdate();
            System.out.println("Kayıt başarılı!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void menu() {
        while (true) {
            System.out.println("\n1- Kalori Hesapla\n2- Spor Önerisi\n3- Haftalık Program\n0- Çıkış");
            System.out.print("Seçiminiz: ");
            int secim = input.nextInt();
            switch (secim) {
                case 1:
                    System.out.print("Kaç dakika spor yaptınız?: ");
                    int dakika = input.nextInt();
                    if (dakika > 0) {
                        int kalori = kaloriHesapla(dakika);
                        System.out.println("Yakılan kalori: " + kalori);
                        veritabaninaEkle(kalori);
                    }
                    break;
                case 2:
                    System.out.print("Kaç kalori yaktınız?: ");
                    int kalori = input.nextInt();
                    if (kalori >= 0) sporOnerisiYap(kalori);
                    break;
                case 3:
                    haftalikPlaniGoster();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Hatalı işlem.");
            }
        }
    }

    public static int kaloriHesapla(int dakika) {
        return dakika * 5;
    }

    public static void sporOnerisiYap(int kalori) {
        if (kalori <= 100) System.out.println("Öneri: Yürüyüş");
        else if (kalori <= 200) System.out.println("Öneri: Koşu");
        else if (kalori <= 300) System.out.println("Öneri: Bisiklet");
        else if (kalori <= 400) System.out.println("Öneri: Yüzme");
        else if (kalori <= 500) System.out.println("Öneri: Fonksiyonel Antrenman");
        else if (kalori <= 600) System.out.println("Öneri: Kuvvet Antrenmanı");
        else System.out.println("Öneri: HIIT");
    }

    public static void haftalikPlaniGoster() {
        String[] gunler = {"Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"};
        for (String gun : gunler) {
            System.out.println(gun + " → " + rastgeleSporSec());
        }
    }

    public static String rastgeleSporSec() {
        String[] sporlar = {"Yürüyüş", "Koşu", "Bisiklet", "Yüzme", "Fonksiyonel Antrenman", "Kuvvet Antrenmanı", "HIIT"};
        Random rand = new Random();
        return sporlar[rand.nextInt(sporlar.length)];
    }

    public static void veritabaninaEkle(int kalori) {
        try (Connection con = veritabani.connect()) {
            PreparedStatement st = con.prepareStatement("INSERT INTO egzersiz_verileri (kullanici_id, kalori, tarih) VALUES (?, ?, NOW())");
            st.setInt(1, aktifKullaniciID);
            st.setInt(2, kalori);
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


