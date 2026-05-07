package application;

import javafx.beans.property.*;

public class Customertotal implements Comparable<Customertotal> {
	private SimpleIntegerProperty id;
	private SimpleStringProperty name;
	private SimpleDoubleProperty total;

	public Customertotal(int id, String name, double total) {
		this.id = new SimpleIntegerProperty(id);
		this.name = new SimpleStringProperty(name);
		this.total = new SimpleDoubleProperty(total);
	}

	public int getId() {
		return id.get();
	}

	public SimpleIntegerProperty idProperty() {
		return id;
	}

	public void setId(int id) {
		this.id.set(id);
	}

	public String getName() {
		return name.get();
	}

	public SimpleStringProperty nameProperty() {
		return name;
	}

	public void setName(String name) {
		this.name.set(name);
	}

	

	public double getTotal() {
		return total.get();
	}

	public SimpleDoubleProperty totalProperty() {
		return total;
	}

	public void setTotal(double total) {
		this.total.set(total);
	}

	@Override
	public int compareTo(Customertotal o) {
		return Double.compare(this.getTotal(), o.getTotal());
	}

	@Override
	public String toString() {
		return "Customertotal [id=" + id.get() + ", name=" + name.get()  + ", total="
				+ total.get() + "]";
	}
}
