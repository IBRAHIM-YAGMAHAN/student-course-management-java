package odev;

public class Ders {

	private int bolNo;
	private String dersAd;
	public Ders(int bolNo, String dersAd) {
		super();
		this.bolNo = bolNo;
		this.dersAd = dersAd;
		
	}
	public int getBolNo() {
		return bolNo;
	}
	public void setBolNo(int bolNo) {
		this.bolNo = bolNo;
	}
	public String getdersAd() {
		return dersAd;
	}
	public void setdersAd(String dersAd) {
		this.dersAd = dersAd;
	}
	
	
}
