/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modul;


import modul.Laundry_Akhir;
import java.util.ArrayList;

public interface CRUDLaundry_Akhir {
    // Menyimpan data laundry
    public void simpan(Laundry_Akhir laundry);

    // Mengubah data laundry
    public void ubah(Laundry_Akhir laundry);

    // Menghapus data laundry
    public void hapus(int idTransaksi);

    // Mencari data laundry berdasarkan ID
    public Laundry_Akhir cari(int idTransaksi);

    // Menampilkan seluruh data laundry
    public ArrayList<Laundry_Akhir> tampilSemua();
}
