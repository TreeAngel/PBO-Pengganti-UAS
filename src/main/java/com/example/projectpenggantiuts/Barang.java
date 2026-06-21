/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.projectpenggantiuts;

/**
 *
 * @author TreeAngel
 */
public class Barang {
    public String kodeBarang, namaBarang;
    public int jumlahBeli;
    public double hargaBarang, totalBeli, uangBayar, uangKembalian;
    
    public String getKodeBarang() {
        return kodeBarang;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getJumlahBeli() {
        return jumlahBeli;
    }

    public void setJumlahBeli(int jumlahBeli) {
        this.jumlahBeli = jumlahBeli;
    }

    public double getHargaBarang() {
        return hargaBarang;
    }

    public void setHargaBarang(double hargaBarang) {
        this.hargaBarang = hargaBarang;
    }

    public double getTotalBeli() {
        return this.hargaBarang * this.jumlahBeli;
    }

    public void setTotalBeli(double totalBeli) {
        this.totalBeli = totalBeli;
    }

    public double getUangBayar() {
        return uangBayar;
    }

    public void setUangBayar(double uangBayar) {
        this.uangBayar = uangBayar;
    }

    public double getUangKembalian() {
        return uangBayar - totalBeli;
    }

    public void setUangKembalian(double uangKembalian) {
        this.uangKembalian = uangKembalian;
    }
    
    public void setBarangByKode(String kode) {
        if (kode.equalsIgnoreCase("B001")) {
            kodeBarang = kode;
            namaBarang = "Pensil";
            hargaBarang = 3000;
        } else if (kode.equalsIgnoreCase("B002")) {
            kodeBarang = kode;
            namaBarang = "Buku";
            hargaBarang = 5000;
        } else if (kode.equalsIgnoreCase("B003")) {
            kodeBarang = kode;
            namaBarang = "Penggaris";
            hargaBarang = 1000;
        } else if (kode.equalsIgnoreCase("B004")) {
            kodeBarang = kode;
            namaBarang = "Penghapus";
            hargaBarang = 500;
        } else {
            kodeBarang = "";
            namaBarang = "Kode Barang tidak ada";
            hargaBarang = 0;
        }
    }
}
