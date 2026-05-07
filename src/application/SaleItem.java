package application;

import javafx.beans.property.*;

public class SaleItem implements Comparable<SaleItem> {
	@Override
	public String toString() {
	    return String.format("SaleItemID: %d, SaleID: %d, ProductID: %d, Price: %.2f, Quantity: %d, Discount: %.2f, Profit: %.2f", 
	                          id, sid, pid, price, q, discount, profit);
	}


	private int sid;

	private int pid;
	private int id;
	private double price;
	private int q;
	private double profit;
	private double discount;

	public SaleItem(int sid, int pid, int id, double price, int q, double profit, double discount) {
		this.sid = sid;
		this.pid = pid;
		this.id = id;
		this.price = price;
		this.q = q;
		this.profit = profit;
		this.discount = discount;
	}

	public int getSid() {
		return sid;
	}
	public SimpleIntegerProperty getSidP() {
		return new SimpleIntegerProperty(sid);
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public int getPid() {
		return pid;
	}
	public SimpleIntegerProperty getPidP() {
		return new SimpleIntegerProperty(pid);
	}

	public void setPid(int pid) {
		this.pid = pid;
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

	public double getPrice() {
		return price;
	}
	public SimpleDoubleProperty getPriceP() {
		return new SimpleDoubleProperty(price);
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQ() {
		return q;
	}
	public SimpleIntegerProperty getQP() {
		return new SimpleIntegerProperty(q);
	}

	public void setQ(int q) {
		this.q = q;
	}

	public double getProfit() {
		return profit;
	}
	public SimpleDoubleProperty getProfitP() {
		return new SimpleDoubleProperty(profit);
	}

	public void setProfit(double profit) {
		this.profit = profit;
	}

	public double getDiscount() {
		return discount;
	}
	public SimpleDoubleProperty getDiscountP() {
		return new SimpleDoubleProperty(discount);
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	@Override
	public int compareTo(SaleItem o) {
		return Integer.compare(this.id, o.id);
	}
	
}
