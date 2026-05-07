package application;

import javafx.beans.property.*;

public class CategoryOffer implements Comparable<CategoryOffer> {
	private int id;
	private int cid;
	private double dis;
	private String sdate;
	private String edate;

	public CategoryOffer(int originId, int catId, double discount, String startDate, String endDate) {
		this.id = originId;
		this.cid = catId;
		this.dis = discount;
		this.sdate = startDate;
		this.edate = endDate;

	}

	public SimpleIntegerProperty getIdP() {
		return new SimpleIntegerProperty(id);
	}

	public void setId(int id) {
		this.id = id;
	}

	public SimpleIntegerProperty getCidP() {
		return new SimpleIntegerProperty(cid);
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public SimpleDoubleProperty getDisP() {
		return new SimpleDoubleProperty(dis);
	}

	public void setDis(double dis) {
		this.dis = dis;
	}

	public SimpleStringProperty getSdateP() {
		return new SimpleStringProperty(sdate);
	}

	public void setSdate(String sdate) {
		this.sdate = sdate;
	}

	public SimpleStringProperty getEdateP() {
		return new SimpleStringProperty(edate);
	}

	public int getId() {
		return id;
	}

	public int getCid() {
		return cid;
	}

	public double getDis() {
		return dis;
	}

	public String getSdate() {
		return sdate;
	}

	public String getEdate() {
		return edate;
	}

	public void setEdate(String edate) {
		this.edate = edate;
	}

	@Override
	public int compareTo(CategoryOffer o) {
		return Integer.compare(this.id, o.id);
	}

}
