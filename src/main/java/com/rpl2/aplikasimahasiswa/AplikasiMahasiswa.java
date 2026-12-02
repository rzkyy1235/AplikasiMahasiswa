/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.rpl2.aplikasimahasiswa;
import controller.MahasiswaController;
import view.MahasiswaView;

/**
 *
 * @author Raditya
 */
public class AplikasiMahasiswa {

    public static void main(String[] args) {
        // 1. Instansiasi jendela GUI View
        MahasiswaView view = new MahasiswaView();

        // 2. Hubungkan View ke Controller (otak logika CRUD di RAM)
        new MahasiswaController(view);

        // 3. Tampilkan jendela GUI ke layar komputer
        view.tampilkan();
    }
}
