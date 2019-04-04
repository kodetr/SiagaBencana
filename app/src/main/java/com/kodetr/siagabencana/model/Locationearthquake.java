package com.kodetr.siagabencana.model;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import java.net.URL;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class Locationearthquake {

    private String tanggal;
    private String jam;
    private String coordinates;
    private String lintang;
    private String bujur;
    private String magnitude;
    private String kedalaman;
    private String wilayah1;
    private String wilayah2;
    private String wilayah3;
    private String wilayah4;
    private String wilayah5;
    private String potensi;

    public Locationearthquake() {

        try {
            URL url = new URL("http://data.bmkg.go.id/autogempa.xml");
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new InputSource(url.openStream()));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("gempa");

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);

                Element fstElmnt = (Element) node;
                NodeList Tanggal = fstElmnt.getElementsByTagName("Tanggal");
                Element TanggalElement = (Element) Tanggal.item(0);
                Tanggal = TanggalElement.getChildNodes();
//                this.tanggal = String.valueOf(Tanggal);

                System.out.println(Tanggal);

//                NodeList Jam = fstElmnt.getElementsByTagName("Jam");
//                Element JamElement = (Element) Jam.item(0);
//                Jam = JamElement.getChildNodes();
//                this.jam = String.valueOf(Jam);
//
//                NodeList coordinates = fstElmnt.getElementsByTagName("coordinates");
//                Element coordinatesElement = (Element) coordinates.item(0);
//                coordinates = coordinatesElement.getChildNodes();
//
//                NodeList Lintang = fstElmnt.getElementsByTagName("Lintang");
//                Element LintangElement = (Element) Lintang.item(0);
//                Lintang = LintangElement.getChildNodes();
//
//                NodeList Bujur = fstElmnt.getElementsByTagName("Bujur");
//                Element BujurElement = (Element) Bujur.item(0);
//                Bujur = BujurElement.getChildNodes();
//
//                NodeList Magnitude = fstElmnt.getElementsByTagName("Magnitude");
//                Element MagnitudeElement = (Element) Magnitude.item(0);
//                Magnitude = MagnitudeElement.getChildNodes();
//
//                NodeList Kedalaman = fstElmnt.getElementsByTagName("Kedalaman");
//                Element KedalamanElement = (Element) Kedalaman.item(0);
//                Kedalaman = KedalamanElement.getChildNodes();
//
//                NodeList Wilayah1 = fstElmnt.getElementsByTagName("Wilayah1");
//                Element Wilayah1Element = (Element) Wilayah1.item(0);
//                Wilayah1 = Wilayah1Element.getChildNodes();
//
//                NodeList Wilayah2 = fstElmnt.getElementsByTagName("Wilayah2");
//                Element Wilayah2Element = (Element) Wilayah2.item(0);
//                Wilayah2 = Wilayah2Element.getChildNodes();
//
//                NodeList Wilayah3 = fstElmnt.getElementsByTagName("Wilayah3");
//                Element Wilayah3Element = (Element) Wilayah3.item(0);
//                Wilayah3 = Wilayah3Element.getChildNodes();
//
//                NodeList Wilayah4 = fstElmnt.getElementsByTagName("Wilayah4");
//                Element Wilayah4Element = (Element) Wilayah4.item(0);
//                Wilayah4 = Wilayah4Element.getChildNodes();
//
//                NodeList Wilayah5 = fstElmnt.getElementsByTagName("Wilayah5");
//                Element Wilayah5Element = (Element) Wilayah5.item(0);
//                Wilayah5 = Wilayah5Element.getChildNodes();
//
//                NodeList Potensi = fstElmnt.getElementsByTagName("Potensi");
//                Element PotensiElement = (Element) Potensi.item(0);
//                Potensi = PotensiElement.getChildNodes();
//

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    public String getTanggal() {
        return tanggal;
    }

    public String getJam() {
        return jam;
    }

    public String getCoordinates() {
        return coordinates;
    }

    public String getLintang() {
        return lintang;
    }

    public String getBujur() {
        return bujur;
    }

    public String getMagnitude() {
        return magnitude;
    }

    public String getKedalaman() {
        return kedalaman;
    }

    public String getWilayah1() {
        return wilayah1;
    }

    public String getWilayah2() {
        return wilayah2;
    }

    public String getWilayah3() {
        return wilayah3;
    }

    public String getWilayah4() {
        return wilayah4;
    }

    public String getWilayah5() {
        return wilayah5;
    }

    public String getPotensi() {
        return potensi;
    }

    public static void main(String[] args) {
        Locationearthquake locationearthquake = new Locationearthquake();

//        for (int i = 0; i < locationearthquake.location_eartquake().size(); i++)
//        System.out.println(locationearthquake.location_eartquake().get(0).getTanggal());

    }


}
