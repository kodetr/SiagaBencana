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
        ms.add(0, new ModelMapLocation("1", "Jl. Gn. Renjani", -8.581488, 116.098107));
        ms.add(1, new ModelMapLocation("2", "Jl. Gn. Kerinci", -8.581080, 116.097286));
        ms.add(2, new ModelMapLocation("3", "Jl. Pendidikan ", -8.581837, 116.095775));
        ms.add(3, new ModelMapLocation("4", "Jl. Langko", -8.579727, 116.094556));
        ms.add(4, new ModelMapLocation("5", "Jl. Pejanggik", -8.581991, 116.105248));
        ms.add(5, new ModelMapLocation("6", "Jl. Majapahit", -8.593900, 116.099222));
        ms.add(6, new ModelMapLocation("7", "Jl. Jenderal Sudirman", -8.565837, 116.127730));
        ms.add(7, new ModelMapLocation("8", "Jl. Panji Tilar Negara",-8.591918, 116.084973 ));
        ms.add(8, new ModelMapLocation("9", "Jl. Gajah Mada", -8.612413, 116.099430));
        ms.add(9, new ModelMapLocation("10", "Jl. Sriwijaya",-8.594323, 116.115107 ));
        ms.add(10, new ModelMapLocation("11", "Jl. Cemp", -8.580647, 116.104586));
        ms.add(11, new ModelMapLocation("12", "Jl. Sultan Hasanuddin", -8.580698, 116.129884));
        ms.add(12, new ModelMapLocation("13", "Jl. Jend. Sudirman", -8.564234, 116.120361));
        ms.add(13, new ModelMapLocation("14", "Jl. A. A Gede Ngurah", -8.589764, 116.129465));
        ms.add(14, new ModelMapLocation("15", "Jl. Selaparang",-8.587386, 116.130796 ));
        ms.add(15, new ModelMapLocation("16", "Jl. Panji Tilar Negara", -8.585243, 116.086080));
        ms.add(16, new ModelMapLocation("17", "Jl. Sriwijaya",-8.594313, 116.110812 ));
        ms.add(17, new ModelMapLocation("18", "Jl. Sunan Drajat",-8.612041, 116.095835 ));
        ms.add(18, new ModelMapLocation("19", " Jl. Lingkar Selatan",-8.607507, 116.075304 ));
        ms.add(19, new ModelMapLocation("20", "Jl. Bangau",-8.584897, 116.121345 ));
        ms.add(20, new ModelMapLocation("21", "Jl. Soedjono Lingkar Selatan",-8.619709, 116.083752 ));
        ms.add(21, new ModelMapLocation("22", "Jl. Bung Karno", -8.590059, 116.116168));
        ms.add(22, new ModelMapLocation("23", "Jl. Panca Usaha",-8.589251, 116.121389 ));
        ms.add(23, new ModelMapLocation("24", "Jl. Flamboyan", -8.583457, 116.107545));
        ms.add(24, new ModelMapLocation("25", "Jl. Panca Usaha ",-8.589365, 116.124346 ));
        ms.add(25, new ModelMapLocation("26", "Jl. Prabu Rangkasari", -8.605879, 116.128554));
        ms.add(26, new ModelMapLocation("27", "Jl. Ahmad Yani", -8.566738, 116.135808));
        ms.add(27, new ModelMapLocation("28", "Jl. Adi Sucipto", -8.565941, 116.088477));
        ms.add(28, new ModelMapLocation("29", "Jl. Pemuda",-8.582038, 116.087714));
        ms.add(29, new ModelMapLocation("30", "Jl. Udayana",-8.578203, 116.102119));
        ms.add(30, new ModelMapLocation("31", "Jl. Amir Hamzah",-8.588089, 116.109798));
        ms.add(31, new ModelMapLocation("32", "Jl. Sandubaya",-8.593267, 116.155978));
        ms.add(32, new ModelMapLocation("33", "Jl. Panji Tilar Negara",-8.586426, 116.085746));
        ms.add(33, new ModelMapLocation("34", "Jl. Ismail Marzuki, ",-8.591331, 116.117174));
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
