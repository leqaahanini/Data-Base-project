package application;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Product implements Comparable<Product> {
	@Override
	public String toString() {
		return "Product [name=" + name + ", id=" + id + ", date=" + date + ", q=" + q + ", catid=" + catid
				+ ", brandid=" + brandid + ", price=" + price + ", cost=" + cost + "]";
	}

	private String name;
	private int id;
	private String date;
	private int q;
	private int catid;
	private int brandid;
	private double price;
	private double cost;

	public Product(int id, String name, String date, int q, int catid, int brandid, double price, double cost) {
		this.brandid = brandid;
		this.catid = catid;
		this.cost = cost;
		this.name = name;
		this.id = id;
		this.price = price;
		this.q = q;
		this.date = date;

	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getQ() {
		return q;
	}

	public void setQ(int q) {
		this.q = q;
	}

	public int getCatid() {
		return catid;
	}

	public void setCatid(int catid) {
		this.catid = catid;
	}

	public int getBrandid() {
		return brandid;
	}

	public void setBrandid(int brandid) {
		this.brandid = brandid;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public SimpleStringProperty getNameP() {
		return new SimpleStringProperty(name);
	}

	public SimpleStringProperty getDateP() {
		return new SimpleStringProperty(date);
	}

	public SimpleIntegerProperty getCatIDP() {
		return new SimpleIntegerProperty(catid);
	}

	public SimpleIntegerProperty getBrandID() {
		return new SimpleIntegerProperty(brandid);
	}

	public SimpleIntegerProperty getQP() {
		return new SimpleIntegerProperty(q);

	}

	public SimpleIntegerProperty getIDP() {
		return new SimpleIntegerProperty(id);
	}

	public SimpleDoubleProperty getCostP() {
		return new SimpleDoubleProperty(cost);
	}

	public SimpleDoubleProperty getPriceP() {
		return new SimpleDoubleProperty(price);
	}

	@Override
	public int compareTo(Product o) {
		return Integer.compare(this.id, o.id);
	}
}
