
/*
 * ==========================================
 * DATA KELOMPOK 5
 * ==========================================
 *
 * Mata Kuliah : Data Structures and Algorithm Analysis
 * Kelas       : COSC6025036 - TCCA - LEC
 *
 * Anggota Kelompok:
 * 1. ENDRANIO PALUPI
 *    NIM: 2902851061
 *
 * 2. AZHA FABIAN FAIZARA
 *    NIM: 2902838684
 *
 * 3. RIVALDO HARDIANTO WIBOWO
 *    NIM: 2902871201
 *
 * 4. DINI SALSABILLA FEBRIKA PUTRI
 *    NIM: 2902858370
 *
 * ==========================================
 */

// Class Lagu: merepresentasikan satu lagu di playlist
class Lagu {
    // Atribut private (enkapsulasi)
    private String judul;
    private String artis;
    private double durasi; // menit

    // Constructor: mengisi judul, artis, dan durasi
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan setter
    public String getJudul() { return judul; }
    public String getArtis() { return artis; }
    public double getDurasi() { return durasi; }

    public void setJudul(String judul) { this.judul = judul; }
    public void setArtis(String artis) { this.artis = artis; }
    public void setDurasi(double durasi) { this.durasi = durasi; }

    // Menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
    }
}

// Class User: parent class untuk Admin dan Member
class User {
    private String userId;
    private String nama;

    // Constructor: mengisi id dan nama pengguna
    public User(String userId, String nama) {
        this.userId = userId;
        this.nama = nama;
    }

    // Getter dan setter
    public String getUserId() { return userId; }
    public String getNama() { return nama; }

    public void setUserId(String userId) { this.userId = userId; }
    public void setNama(String nama) { this.nama = nama; }

    // Di-override oleh Admin dan Member (polymorphism)
    public void tampilkanAkses() {
        System.out.println("[" + userId + "] " + nama + " adalah pengguna umum.");
    }
}

// Class Admin: turunan dari User yang memiliki akses untuk mengelola playlist
class Admin extends User {

    // Constructor: mengisi userId dan nama dengan memanggil constructor parent class
    public Admin(String userId, String nama) {
        super(userId, nama);
    }

    // Menambahkan lagu ke posisi kosong berikutnya pada array playlist
    // Mengembalikan jumlah lagu terbaru agar dapat digunakan pada operasi berikutnya.
    public int tambahLagu(Lagu lagu, Lagu[] playlist, int jumlahLagu) {
        if (playlist == null || lagu == null) {
            System.out.println("Playlist atau data lagu tidak valid.");
            return jumlahLagu;
        }

        if (jumlahLagu < 0 || jumlahLagu >= playlist.length) {
            System.out.println("Playlist penuh atau jumlah lagu tidak valid.");
            return jumlahLagu;
        }

        playlist[jumlahLagu] = lagu;
        System.out.println("Lagu berhasil ditambahkan: " + lagu.getJudul());
        return jumlahLagu + 1;
    }

    // Menampilkan seluruh lagu yang sudah tersimpan di playlist
    public void lihatDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        if (playlist == null || jumlahLagu <= 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        System.out.println("\n=== Daftar Lagu Playlist ===");
        for (int i = 0; i < jumlahLagu && i < playlist.length; i++) {
            System.out.println("\nLagu ke-" + (i + 1));
            playlist[i].tampilkanInfo();
        }
    }

    // Override method dari User untuk menampilkan hak akses khusus Admin
    @Override
    public void tampilkanAkses() {
        System.out.println("[" + getUserId() + "] " + getNama()
                + " memiliki akses untuk menambahkan lagu dan melihat daftar playlist.");
    }
}

// Class Member: turunan dari User yang memiliki akses untuk menelusuri playlist
class Member extends User {

    // Constructor: mengisi userId dan nama dengan memanggil constructor parent class
    public Member(String userId, String nama) {
        super(userId, nama);
    }

    // Menampilkan seluruh lagu yang sudah tersimpan di playlist
    public void lihatDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        if (playlist == null || jumlahLagu <= 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }

        System.out.println("\n=== Daftar Lagu Playlist ===");
        for (int i = 0; i < jumlahLagu && i < playlist.length; i++) {
            System.out.println("\nLagu ke-" + (i + 1));
            playlist[i].tampilkanInfo();
        }
    }

    // Mencari lagu berdasarkan judul (tidak peka huruf besar/kecil) dan menampilkan detailnya
    public void cariLagu(Lagu[] playlist, int jumlahLagu, String judul) {
        if (playlist == null || judul == null || jumlahLagu <= 0) {
            System.out.println("Playlist kosong atau judul pencarian tidak valid.");
            return;
        }

        for (int i = 0; i < jumlahLagu && i < playlist.length; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {
                System.out.println("\nLagu ditemukan:");
                playlist[i].tampilkanInfo();
                return;
            }
        }
        System.out.println("Lagu dengan judul \"" + judul + "\" tidak ditemukan.");
    }

    // Menghitung rata-rata durasi seluruh lagu di playlist (0 jika playlist kosong)
    public double hitungRataRataDurasi(Lagu[] playlist, int jumlahLagu) {
        if (playlist == null || jumlahLagu <= 0) {
            return 0;
        }

        double total = 0;
        int banyak = 0;
        for (int i = 0; i < jumlahLagu && i < playlist.length; i++) {
            total += playlist[i].getDurasi();
            banyak++;
        }
        return total / banyak;
    }

    // Override method dari User untuk menampilkan hak akses khusus Member
    @Override
    public void tampilkanAkses() {
        System.out.println("[" + getUserId() + "] " + getNama()
                + " memiliki akses untuk melihat daftar, mencari lagu, dan menghitung rata-rata durasi playlist.");
    }
}

// Class utama: menjalankan program dan memperlihatkan semua fitur
public class PlaylistOOP {
    public static void main(String[] args) {
        // Playlist disimpan di array, jumlahLagu = banyak lagu yang sudah terisi
        Lagu[] playlist = new Lagu[10];
        int jumlahLagu = 0;

        Admin admin = new Admin("A001", "Andi");
        Member member = new Member("M001", "Sinta");

        // Polymorphism: satu array bertipe User, tampilkanAkses() menjalankan versi masing-masing
        System.out.println("=== Hak Akses Pengguna ===");
        User[] daftarUser = { admin, member };
        for (User u : daftarUser) {
            u.tampilkanAkses();
        }

        // Admin menambahkan lagu
        System.out.println("\n=== Admin Menambah Lagu ===");
        jumlahLagu = admin.tambahLagu(new Lagu("Hati-Hati di Jalan", "Tulus", 4.12), playlist, jumlahLagu);
        jumlahLagu = admin.tambahLagu(new Lagu("Sempurna", "Andra and The Backbone", 4.35), playlist, jumlahLagu);
        jumlahLagu = admin.tambahLagu(new Lagu("Pamit", "Tulus", 4.05), playlist, jumlahLagu);

        // Admin melihat daftar lagu
        admin.lihatDaftarLagu(playlist, jumlahLagu);

        // Member melihat daftar lagu
        member.lihatDaftarLagu(playlist, jumlahLagu);

        // Member mencari lagu
        System.out.println("\n=== Member Mencari Lagu ===");
        member.cariLagu(playlist, jumlahLagu, "sempurna");
        member.cariLagu(playlist, jumlahLagu, "Lagu Tidak Ada");

        // Member menghitung rata-rata durasi
        System.out.println("\n=== Rata-rata Durasi ===");
        double rata = member.hitungRataRataDurasi(playlist, jumlahLagu);
        System.out.printf("Rata-rata durasi playlist: %.2f menit%n", rata);
    }
}
