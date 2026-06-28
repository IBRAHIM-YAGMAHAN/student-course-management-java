package odev;

public class Ogrenci {
	private int bolNo ,ogrID, ogrSinif;
	private String ogrAd,ogrSoyad;
	private static int counter =100;
	public Ogrenci(int bolNo, int ogrSinif, String ogrAd, String ogrSoyad) {

		this.bolNo = bolNo;
		this.ogrSinif = ogrSinif;
		this.ogrAd = ogrAd;
		this.ogrSoyad = ogrSoyad;
		this.ogrID = ++counter;
		
	}
	public int getBolNo() {
		return bolNo;
	}
	public void setBolNo(int bolNo) {
		this.bolNo = bolNo;
	}
	public int getOgrID() {
		return ogrID;
	}
	public void setOgrID(int ogrID) {
		this.ogrID = ogrID;
	}
	public int getOgrSinif() {
		return ogrSinif;
	}
	public void setOgrSinif(int ogrSinif) {
		this.ogrSinif = ogrSinif;
	}
	public String getOgrAd() {
		return ogrAd;
	}
	public void setOgrAd(String ogrAd) {
		this.ogrAd = ogrAd;
	}
	public String getOgrSoyad() {
		return ogrSoyad;
	}
	public void setOgrSoyad(String ogrSoyad) {
		this.ogrSoyad = ogrSoyad;
	}
	
}
