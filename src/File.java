class File {
    // Inisialisasi file
    String kategori;
    String nama;
    double size;
    String format;
    String tanggalDibuat;
    String namaPemesan; // Atribut baru

    // Konstruktor
    public File(String kategori, String nama, double size, String format, String tanggalDibuat, String namaPemesan) {
        this.kategori = kategori;
        this.nama = nama;
        this.size = size;
        this.format = format;
        this.tanggalDibuat = tanggalDibuat;
        this.namaPemesan = namaPemesan; // Inisialisasi namaPemesan
    }

    // Override toString
    @Override
    public String toString() {
        return "Type: " + kategori + 
               ", FileName: " + nama + 
               ", FileSize: " + size + "MB" +
               ", Format: " + format + 
               ", OrderDate: " + tanggalDibuat + 
               ", Nama Pemesan: " + namaPemesan;
    }

    // Format output dengan indeks
    public String toFormattedString(int index) {
        return String.format(
            "%d | Kategori: %s   Nama: %s   Size: %.2f MB   Format: %s   Tanggal: %s   Pemesan: %s\n" +
            "____________________________________________________",
            index, kategori, nama, size, format, tanggalDibuat, namaPemesan
        );
    }
}
