package smt2.jobsheet14;

public class TugasMain13 {
    public static void main(String[] args) {
        BinaryTree13 bst = new BinaryTree13();

        // ── Tugas 1: addRekursif ──────────────────────────────────────────────
        System.out.println("=== Tugas 1: addRekursif ===");
        bst.addRekursif(new Mahasiswa13("244160121", "Ali",   "A", 3.57));
        bst.addRekursif(new Mahasiswa13("244160221", "Badar", "B", 3.85));
        bst.addRekursif(new Mahasiswa13("244160185", "Candra","C", 3.21));
        bst.addRekursif(new Mahasiswa13("244160220", "Dewi",  "B", 3.54));
        bst.addRekursif(new Mahasiswa13("244160131", "Devi",  "A", 3.72));
        bst.addRekursif(new Mahasiswa13("244160205", "Ehsan", "D", 3.37));
        bst.addRekursif(new Mahasiswa13("244160170", "Fizi",  "B", 3.46));
        System.out.println("InOrder setelah addRekursif:");
        bst.traverseInOrder(bst.root);

        // ── Tugas 2: cariMinIPK & cariMaxIPK ─────────────────────────────────
        System.out.println("\n=== Tugas 2: cariMinIPK & cariMaxIPK ===");
        bst.cariMinIPK();
        bst.cariMaxIPK();

        // ── Tugas 3: tampilMahasiswaIPKdiAtas ────────────────────────────────
        System.out.println("\n=== Tugas 3: tampilMahasiswaIPKdiAtas(3.50) ===");
        bst.tampilMahasiswaIPKdiAtas(3.50);
    }
}
