package com.ahmad.module4.coba;

// import com.ahmad.module4.lat1.DefaultModifier;
// import com.ahmad.module4.lat1.PrivateModifier;
// import com.ahmad.module4.lat2.ProtectedModifier;
import com.ahmad.module4.lat3.PublicModifier;

public class Coba {
  public static void main(String[] args) {
    // DefaultModifier dfmodifier = new DefaultModifier();
    // PrivateModifier privatemodifier = new PrivateModifier();
    // ProtectedModifier protectedModifier = new ProtectedModifier();
    PublicModifier publicModifier = new PublicModifier();

    // privatemodifier.nama = "test";
    // privatemodifier.printInfo();

    // dfmodifier.c = 10;
    // dfmodifier.jumlah();

    // protectedModifier.printInfo();
    // protectedModifier.sendMessage();

    publicModifier.kali();
    publicModifier.tambah();
    publicModifier.kurang();
    publicModifier.rataRata();
    publicModifier.bagi();
  }
}
