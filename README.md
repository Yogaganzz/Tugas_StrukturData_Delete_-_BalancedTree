#  **Tugas Struktur Data — Delete & Balanced Tree**

## **Implementasi Binary Search Tree (BST Delete) & AVL Balanced Tree**

### **Oleh:**

* **Yoga Fatiqurrahman — 2415101019**
* **I Putu Abimada Nugraha — 2415101065**

---

##  **Deskripsi Tugas**

Program ini dibuat sebagai pemenuhan tugas mata kuliah **Struktur Data** dengan topik:

* **Operasi Delete pada Binary Search Tree (BST)**
* **Implementasi AVL Tree dengan balancing otomatis menggunakan rotasi**
  (LL, RR, LR, RL Case)

Program terdiri dari dua file Java yang terpisah:

1. **BST_Delete.java** — menjalankan proses delete pada BST dengan 3 kemungkinan kasus:

   * Node tanpa anak
   * Node dengan satu anak
   * Node dengan dua anak (menggunakan inorder successor)

2. **AVL_Balanced.java** — melakukan proses insert dengan pengecekan balance factor, dan melakukan rotasi otomatis bila tree tidak seimbang.

---

##  **Cara Menjalankan Program**

### **Melalui CMD (Command Prompt – Windows)**

1. Masuk ke folder tugas:

```cmd
cd %USERPROFILE%\Downloads\Tugas_StrukturData_Delete_&_BalancedTree_2415101019_2415101065
```

2. Compile program:

```cmd
javac BST_Delete.java
javac AVL_Balanced.java
```

3. Jalankan program:

```cmd
java BST_Delete
java AVL_Balanced
```

---

##  **Output Utama yang Ditampilkan**

### **Output untuk BST_Delete**

* Traversal inorder sebelum dan sesudah delete
* Demonstrasi delete pada node yang memiliki dua anak

### **Output untuk AVL_Balanced**

* Proses rotasi (LL, RR, LR, RL)
* Traversal preorder untuk melihat perubahan struktur tree

---

##  **Struktur Folder**

```
Tugas_StrukturData_Delete_&_BalancedTree_2415101019_2415101065/
│── BST_Delete.java
│── AVL_Balanced.java
│── Output_Hasil_Run.txt
│── README.md
└── Screenshot_Output/
```

---

##  **Kesimpulan**

* **BST** melakukan operasi delete tanpa perawatan struktur otomatis.
* **AVL Tree** menjaga keseimbangan pohon secara otomatis dengan rotasi sehingga
  performa pencarian tetap optimal **O(log n)**.
* Kedua program dapat dijalankan untuk melihat perbedaan struktur tree setelah operasi insert dan delete.

---
