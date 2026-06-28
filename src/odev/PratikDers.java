package odev;

public class PratikDers extends Ders {
	private int dersID, dersKredi;
	private String durum;
	private static int counter=0;
	
	public PratikDers(int bolNo, String dersAd, int dersKredi) {
		super(bolNo, dersAd);
		this.dersKredi = dersKredi;
		this.dersID = ++counter;
		this.durum = "Pratik";
	}

	public int getDersID() {
		return dersID;
	}

	public void setDersID(int dersID) {
		this.dersID = dersID;
	}

	public int getDersKredi() {
		return dersKredi;
	}

	public void setDersKredi(int dersKredi) {
		this.dersKredi = dersKredi;
	}

	public String getDurum() {
		return durum;
	}

	public void setDurum(String durum) {
		this.durum = durum;
	}
	

}
