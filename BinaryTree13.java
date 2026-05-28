package smt2.jobsheet14;

public class BinaryTree13 {
    Node13 root;

    public BinaryTree13() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // ─── ADD (iteratif) ───────────────────────────────────────────────────────
    public void add(Mahasiswa13 mahasiswa) {
        Node13 newNode = new Node13(mahasiswa);
        if (isEmpty()) {
            root = newNode;
        } else {
            Node13 current = root;
            Node13 parent = null;
            while (true) {
                parent = current;
                if (mahasiswa.ipk < current.mahasiswa.ipk) {
                    current = current.left;
                    if (current == null) {
                        parent.left = newNode;
                        return;
                    }
                } else {
                    current = current.right;
                    if (current == null) {
                        parent.right = newNode;
                        return;
                    }
                }
            }
        }
    }

    // ─── FIND ─────────────────────────────────────────────────────────────────
    boolean find(double ipk) {
        boolean result = false;
        Node13 current = root;
        while (current != null) {
            if (current.mahasiswa.ipk == ipk) {
                result = true;
                break;
            } else if (ipk > current.mahasiswa.ipk) {
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }

    // ─── TRAVERSE ─────────────────────────────────────────────────────────────
    void traversePreOrder(Node13 node) {
        if (node != null) {
            node.mahasiswa.tampilInformasi();
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    void traverseInOrder(Node13 node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.mahasiswa.tampilInformasi();
            traverseInOrder(node.right);
        }
    }

    void traversePostOrder(Node13 node) {
        if (node != null) {
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            node.mahasiswa.tampilInformasi();
        }
    }

    // ─── GET SUCCESSOR ───────────────────────────────────────────────────────
    Node13 getSuccessor(Node13 del) {
        Node13 successor = del.right;
        Node13 successorParent = del;
        while (successor.left != null) {
            successorParent = successor;
            successor = successor.left;
        }
        if (successor != del.right) {
            successorParent.left = successor.right;
            successor.right = del.right;
        }
        return successor;
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    void delete(double ipk) {
        if (isEmpty()) {
            System.out.println("Binary tree kosong");
            return;
        }
        // cari node (current) yang akan dihapus
        Node13 parent = root;
        Node13 current = root;
        boolean isLeftChild = false;
        while (current != null) {
            if (current.mahasiswa.ipk == ipk) {
                break;
            } else if (ipk < current.mahasiswa.ipk) {
                parent = current;
                current = current.left;
                isLeftChild = true;
            } else if (ipk > current.mahasiswa.ipk) {
                parent = current;
                current = current.right;
                isLeftChild = false;
            }
        }

        // penghapusan
        if (current == null) {
            System.out.println("Data tidak ditemukan");
            return;
        } else {
            // jika tidak ada anak (leaf), maka node dihapus
            if (current.left == null && current.right == null) {
                if (current == root) {
                    root = null;
                } else {
                    if (isLeftChild) {
                        parent.left = null;
                    } else {
                        parent.right = null;
                    }
                }
            } else if (current.left == null) { // jika hanya punya 1 anak (kanan)
                if (current == root) {
                    root = current.right;
                } else {
                    if (isLeftChild) {
                        parent.left = current.right;
                    } else {
                        parent.right = current.right;
                    }
                }
            } else if (current.right == null) { // jika hanya punya 1 anak (kiri)
                if (current == root) {
                    root = current.left;
                } else {
                    if (isLeftChild) {
                        parent.left = current.left;
                    } else {
                        parent.right = current.left;
                    }
                }
            } else { // jika punya 2 anak
                Node13 successor = getSuccessor(current);
                System.out.println("Jika 2 anak, current = ");
                successor.mahasiswa.tampilInformasi();
                if (current == root) {
                    root = successor;
                } else {
                    if (isLeftChild) {
                        parent.left = successor;
                    } else {
                        parent.right = successor;
                    }
                }
                successor.left = current.left;
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // TUGAS PRAKTIKUM
    // ═══════════════════════════════════════════════════════════════════════════

    // Tugas 1 – addRekursif
    // public void addRekursif(Mahasiswa13 mahasiswa) {
    //     root = addRekursifHelper(root, mahasiswa);
    // }

    // private Node13 addRekursifHelper(Node13 node, Mahasiswa13 mahasiswa) {
    //     if (node == null) {
    //         return new Node13(mahasiswa);
    //     }
    //     if (mahasiswa.ipk < node.mahasiswa.ipk) {
    //         node.left = addRekursifHelper(node.left, mahasiswa);
    //     } else {
    //         node.right = addRekursifHelper(node.right, mahasiswa);
    //     }
    //     return node;
    // }

    // Tugas 2 – cariMinIPK
    // public void cariMinIPK() {
    //     if (isEmpty()) {
    //         System.out.println("Tree kosong");
    //         return;
    //     }
    //     // Pada BST, node paling kiri adalah nilai terkecil
    //     Node13 current = root;
    //     while (current.left != null) {
    //         current = current.left;
    //     }
    //     System.out.print("Mahasiswa dengan IPK terkecil: ");
    //     current.mahasiswa.tampilInformasi();
    // }

    // Tugas 2 – cariMaxIPK
    // public void cariMaxIPK() {
    //     if (isEmpty()) {
    //         System.out.println("Tree kosong");
    //         return;
    //     }
    //     // Pada BST, node paling kanan adalah nilai terbesar
    //     Node13 current = root;
    //     while (current.right != null) {
    //         current = current.right;
    //     }
    //     System.out.print("Mahasiswa dengan IPK terbesar: ");
    //     current.mahasiswa.tampilInformasi();
    // }

    // Tugas 3 – tampilMahasiswaIPKdiAtas
    // public void tampilMahasiswaIPKdiAtas(double ipkBatas) {
    //     System.out.println("Mahasiswa dengan IPK di atas " + ipkBatas + ":");
    //     tampilIPKdiAtasHelper(root, ipkBatas);
    // }

    // private void tampilIPKdiAtasHelper(Node13 node, double ipkBatas) {
    //     if (node == null) return;
    //     // Kunjungi kiri dulu (in-order agar urut)
    //     tampilIPKdiAtasHelper(node.left, ipkBatas);
    //     if (node.mahasiswa.ipk > ipkBatas) {
    //         node.mahasiswa.tampilInformasi();
    //     }
    //     tampilIPKdiAtasHelper(node.right, ipkBatas);
    // }
}