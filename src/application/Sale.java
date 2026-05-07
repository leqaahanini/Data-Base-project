package application;

import javafx.beans.property.*;

public class Sale implements Comparable<Sale> {
	private int id;
	private int cid;
	private String date;
	private double totalamount;
	private double totaldis;

	public Sale(int id, int cid, String date, double totalam, double totaldis) {
		this.cid = cid;
		this.id = id;
		this.totalamount = totalam;
		this.totaldis = totaldis;
		this.date = date;

	}

	public int getId() {
		return id;
	}

	public SimpleIntegerProperty getIdP() {
		return new SimpleIntegerProperty(id);
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCid() {
		return cid;
	}

	public SimpleIntegerProperty getCidP() {
		return new SimpleIntegerProperty(cid);
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getDate() {
		return date;
	}

	public SimpleStringProperty getDateP() {
		return new SimpleStringProperty(date);
	}

	public void setDate(String date) {
		this.date = date;
	}

	public double getTotalamount() {
		return totalamount;
	}

	public SimpleDoubleProperty getTotalamountP() {
		return new SimpleDoubleProperty(totalamount);
	}

	public void setTotalamount(double totalamount) {
		this.totalamount = totalamount;
	}

	public double getTotaldis() {
		return totaldis;
	}

	public SimpleDoubleProperty getTotaldisP() {
		return new SimpleDoubleProperty(totaldis);
	}

	public void setTotaldis(double totaldis) {
		this.totaldis = totaldis;
	}

	@Override
	public int compareTo(Sale obj) {
		return Integer.compare(this.id, obj.id);
	}

}
