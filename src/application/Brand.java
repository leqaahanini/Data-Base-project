package application;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Brand implements Comparable <Brand>{
	private int id;
	private String name;

	public Brand(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public SimpleIntegerProperty getIDP(){
		return new SimpleIntegerProperty(id);
	}
	public SimpleStringProperty getNameP(){
		return new SimpleStringProperty(name);
	}

	@Override
	public int compareTo(Brand o) {
		return Integer.compare(this.id, o.id);
	}

	

}
