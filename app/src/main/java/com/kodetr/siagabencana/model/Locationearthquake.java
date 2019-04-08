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
//            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("gempa");
            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);
                Element fstElmnt = (Element) node;

                NodeList Tanggal = fstElmnt.getElementsByTagName("Tanggal");
                Element TanggalElement = (Element) Tanggal.item(0);
                this.tanggal = String.valueOf(TanggalElement.getTextContent());

                NodeList Jam = fstElmnt.getElementsByTagName("Jam");
                Element JamElement = (Element) Jam.item(0);
                this.jam = String.valueOf(JamElement.getTextContent());

                NodeList coordinates = fstElmnt.getElementsByTagName("coordinates");
                Element coordinatesElement = (Element) coordinates.item(0);
                String data = String.valueOf(coordinatesElement.getTextContent());
                String[] hasil = data.split(",");
                this.coordinates = hasil[1] + "," + hasil[0];

                NodeList Lintang = fstElmnt.getElementsByTagName("Lintang");
                Element LintangElement = (Element) Lintang.item(0);
                this.lintang = String.valueOf(LintangElement.getTextContent());

                NodeList Bujur = fstElmnt.getElementsByTagName("Bujur");
                Element BujurElement = (Element) Bujur.item(0);
                this.bujur = String.valueOf(BujurElement.getTextContent());

                NodeList Magnitude = fstElmnt.getElementsByTagName("Magnitude");
                Element MagnitudeElement = (Element) Magnitude.item(0);
                this.magnitude = String.valueOf(MagnitudeElement.getTextContent());

                NodeList Kedalaman = fstElmnt.getElementsByTagName("Kedalaman");
                Element KedalamanElement = (Element) Kedalaman.item(0);
                this.kedalaman = String.valueOf(KedalamanElement.getTextContent());

                NodeList Wilayah1 = fstElmnt.getElementsByTagName("Wilayah1");
                Element Wilayah1Element = (Element) Wilayah1.item(0);
                this.wilayah1 = String.valueOf(Wilayah1Element.getTextContent());

                NodeList Wilayah2 = fstElmnt.getElementsByTagName("Wilayah2");
                Element Wilayah2Element = (Element) Wilayah2.item(0);
                this.wilayah2 = String.valueOf(Wilayah2Element.getTextContent());

                NodeList Wilayah3 = fstElmnt.getElementsByTagName("Wilayah3");
                Element Wilayah3Element = (Element) Wilayah3.item(0);
                this.wilayah3 = String.valueOf(Wilayah3Element.getTextContent());

                NodeList Wilayah4 = fstElmnt.getElementsByTagName("Wilayah4");
                Element Wilayah4Element = (Element) Wilayah4.item(0);
                this.wilayah4 = String.valueOf(Wilayah4Element.getTextContent());

                NodeList Wilayah5 = fstElmnt.getElementsByTagName("Wilayah5");
                Element Wilayah5Element = (Element) Wilayah5.item(0);
                this.wilayah5 = String.valueOf(Wilayah5Element.getTextContent());

                NodeList Potensi = fstElmnt.getElementsByTagName("Potensi");
                Element PotensiElement = (Element) Potensi.item(0);
                this.potensi = String.valueOf(PotensiElement.getChildNodes());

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

//    public static void main(String[] args) {
//        Locationearthquake locationearthquake = new Locationearthquake();
//
//        System.out.println(locationearthquake.getTanggal());
//        System.out.println(locationearthquake.getBujur());
//        System.out.println(locationearthquake.getCoordinates());
//        System.out.println(locationearthquake.getJam());
//        System.out.println(locationearthquake.getKedalaman());
//        System.out.println(locationearthquake.getLintang());
//        System.out.println(locationearthquake.getMagnitude());
//
//    }

}
