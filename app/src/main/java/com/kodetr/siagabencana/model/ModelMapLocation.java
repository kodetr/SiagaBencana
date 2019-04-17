package com.kodetr.siagabencana.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by kodetr on 01/04/19.
 */
public class ModelMapLocation {

    private String title;
    private String address;
    private double latitude;
    private double longitude;

    public ModelMapLocation() {
    }

    public ModelMapLocation(String title, String address, double latitude, double longitude) {
        this.title = title;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public List<ModelMapLocation> listMaplocation() {
        List<ModelMapLocation> ms = new ArrayList<>();
        //mataram
        ms.add(0, new ModelMapLocation("Jl. Langko 58-70", "Dasan Agung, Selaparang, Kota Mataram, Nusa Tenggara Bar. 83114", -8.579892, 116.095239));
        ms.add(1, new ModelMapLocation("Jl. Majapahit 54", "Kekalik Jaya, Sekarbela, Kota Mataram, Nusa Tenggara Bar. 83115", -8.591231, 116.094158));
        ms.add(2, new ModelMapLocation("Jl. Udayana", "Dasan Agung, Selaparang, Kota Mataram, Nusa Tenggara Bar. 83125", -8.577507, 116.102211));
        ms.add(3, new ModelMapLocation("Jl. Bung Karno No.8b", "Mataram Tim., Kec. Mataram, Kota Mataram, Nusa Tenggara Bar. 83127", -8.590094, 116.116228));
        ms.add(4, new ModelMapLocation("Jl. Raya Meninting 26", "Dayan Peken, Ampenan, Kota Mataram, Nusa Tenggara Bar. 83511",-8.568420, 116.076435 ));
        // klu
        ms.add(5, new ModelMapLocation("Jl. Raya Bayan", "Bayan, Kabupaten Lombok Utara, Nusa Tenggara Bar. 83354",-8.268393, 116.426488));
        ms.add(6, new ModelMapLocation("Jl. Raya Gondang 16", "Gondang, Gangga, Kabupaten Lombok Utara, Nusa Tenggara Bar. 83353", -8.330299, 116.193623));
        ms.add(7, new ModelMapLocation("Jl. Raya Mataram - Tj.", "Pemenang Tim., Pemenang, Kabupaten Lombok Utara, Nusa Tenggara Bar. 83352", -8.403699, 116.104974));
        ms.add(8, new ModelMapLocation("Jl. Raya Senggigi", "Pemenang Bar., Pemenang, Kabupaten Lombok Utara, Nusa Tenggara Bar. 83352", -8.403219, 116.090549));
        ms.add(9, new ModelMapLocation("Jl. Raya Mataram - Tj", "Pemenang Bar., Pemenang, Kabupaten Lombok Utara, Nusa Tenggara Bar. 83352", -8.410161, 116.099736));
        //lotim
        ms.add(10, new ModelMapLocation("Jl. Raya Sembalun Lawang", "Sajang, Sembalun, Kabupaten Lombok Timur, Nusa Tenggara Bar. 83656", -8.317778, 116.489195));
        ms.add(11, new ModelMapLocation("Jl. Wisata Gn. Rinjani", "Suela, Kabupaten Lombok Timur, Nusa Tenggara Bar. 83653", -8.513044, 116.561803));
        ms.add(12, new ModelMapLocation("Jl. Raya Keruak", "Jerowaru, Kabupaten Lombok Timur, Nusa Tenggara Bar. 83672", -8.773700, 116.466554));
        ms.add(13, new ModelMapLocation("Jl. Raya Labuhan Lombok", "Pringgabaya, Kabupaten Lombok Timur, Nusa Tenggara Bar. 83654", -8.554978, 116.631458));
        ms.add(14, new ModelMapLocation("Jl. Raya Obel-Obel", "Belanting, Sambelia, Kabupaten Lombok Timur, Nusa Tenggara Bar. 83656",-8.305004, 116.628163 ));
        //loteng
        ms.add(15, new ModelMapLocation("Jl. Raya Mataram - Sikur", "Aik Dareq, Batukliang, Kabupaten Lombok Tengah, Nusa Tenggara Bar. 83352",-8.608702, 116.304946 ));
        ms.add(16, new ModelMapLocation("Jl. Pejanggik", "Jontlak, Praya Tengah, Kabupaten Lombok Tengah, Nusa Tenggara Bar.",-8.717372, 116.290402 ));
        ms.add(17, new ModelMapLocation("Jl. Bypass Bandara Int. Lombok", "Labulia, Jonggat, Kabupaten Lombok Tengah, Nusa Tenggara Bar. 83561",-8.681611, 116.184660 ));
        ms.add(18, new ModelMapLocation("Jl. Selong Belanak", "Mangkung, Praya Bar., Kabupaten Lombok Tengah, Nusa Tenggara Bar. 83571", -8.818864, 116.213617));
        ms.add(19, new ModelMapLocation("Jl. Raya Kuta", "Kuta, Pujut, Kabupaten Lombok Tengah, Nusa Tenggara Bar. 83573",-8.876078, 116.276249 ));
        //lobar
        ms.add(20, new ModelMapLocation("Jl. Raya Sekotong - Lembar", "Sekotong Tim., Lembar, Kabupaten Lombok Barat, Nusa Tenggara Bar. 83364", -8.765320, 116.075385));
        ms.add(21, new ModelMapLocation("Jl. Raya Labuan Poh", "Batu Putih, Sekotong Tengah, Kabupaten Lombok Barat, Nusa Tenggara Bar. 83365", -8.752673, 115.868250));
        ms.add(22, new ModelMapLocation("Jl. Tgh. Abdul Karim", "Gelogor, Kediri, Kabupaten Lombok Barat, Nusa Tenggara Bar. 83362", -8.636011, 116.144440));
        ms.add(23, new ModelMapLocation("Jl. Gatot Subroto", "Gerung Utara, Gerung, Kabupaten Lombok Barat, Nusa Tenggara Bar. 83363",-8.679548, 116.125396 ));
        ms.add(24, new ModelMapLocation("JL. Yos Sudarso", "Lawang Kuta, Lembar, Lembar, Gerung, Kabupaten Lombok Barat, Nusa Tenggara Bar. 83364",-8.712391, 116.076038 ));
        return ms;
    }

    public String getTitle() {
        return title;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
