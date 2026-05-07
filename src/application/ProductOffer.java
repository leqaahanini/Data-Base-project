package application;

import javafx.beans.property.*;

public class ProductOffer implements Comparable<ProductOffer> {
	@Override
	public String toString() {
		return "ProductOffer [id=" + id + ", pid=" + pid + ", dis=" + dis + ", start=" + start + ", end=" + end + "]";
	}

	private int id;
	private int pid;
	private double dis;
	private String start;
	private String end;

	public ProductOffer(int id, int pid, double dis, String start, String end) {
		this.id = id;
		this.end = end;
		this.pid = pid;
		this.start = start;
		this.dis = dis;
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


	public SimpleIntegerProperty getPidP() {
		return new SimpleIntegerProperty(pid);
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public SimpleDoubleProperty getDisP() {
		return new SimpleDoubleProperty(dis);
	}

	public void setDis(double dis) {
		this.dis = dis;
	}

	public SimpleStringProperty getStartP() {
		return new SimpleStringProperty(start);
	}

	public void setStart(String start) {
		this.start = start;
	}

	public SimpleStringProperty getEndP() {
		return new SimpleStringProperty(end);
	}


	public int getPid() {
		return pid;
	}

	public double getDis() {
		return dis;
	}

	public String getStart() {
		return start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	@Override
	public int compareTo(ProductOffer o) {
		return Integer.compare(this.id, o.id);
	}


}
