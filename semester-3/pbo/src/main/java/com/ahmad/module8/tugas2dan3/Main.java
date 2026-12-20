package com.ahmad.module8.tugas2dan3;

import java.util.Date;

public class Main {
        public static void main(String[] args) {
                CustomerData[] customers = {
                                new CustomerData("Ahmad", "Surakarta", new Date(95, 5, 15), "Programmer", 8000000),
                                new CustomerData("Budi", "Yogyakarta", new Date(92, 2, 10), "Guru", 5000000),
                                new CustomerData("Siti", "Semarang", new Date(98, 8, 20), "Dokter", 12000000),
                                new CustomerData("Andi", "Jakarta", new Date(90, 0, 5), "Designer", 7000000),
                                new CustomerData("Dewi", "Bandung", new Date(97, 4, 12), "Akuntan", 6500000),
                                new CustomerData("Rizky", "Malang", new Date(94, 10, 25), "Engineer", 9000000),
                                new CustomerData("Putri", "Solo", new Date(99, 6, 8), "Mahasiswa", 2000000),
                                new CustomerData("Fajar", "Depok", new Date(93, 1, 17), "Wiraswasta", 10000000),
                                new CustomerData("Nadia", "Bogor", new Date(96, 3, 30), "Perawat", 5500000),
                                new CustomerData("Dimas", "Surabaya", new Date(91, 11, 2), "Manajer", 15000000),
                                new CustomerData()
                };

                for (CustomerData customer : customers) {
                        customer.info();
                }
        }
}
