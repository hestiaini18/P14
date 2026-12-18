/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul;

import javax.swing.SwingUtilities;
import modul.FormLaundry_Akhir;

public class Main_Akhir {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FormLaundry_Akhir().setVisible(true);
            }
        });
    }
}

