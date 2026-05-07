package application;

import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class MainTab extends Tab {
	private BorderPane mainpane;
	private Button back;
	private static SLL<Customer> custlist;
	private SLL<Customer> copy;
	private Customer obj = null;
	private SLL<Product> prlist;
	private SLL<Brand> brlist;
	private SLL<Category> catlist;
	private Product temp = null;
	private SLL<Sale> salelist;
	private SLL<SaleItem> itemlist;
	private SaleItem upditem;
	private SLL<ProductOffer> pofferlist;
	private SLL<CategoryOffer> cofferlist;

	public MainTab() {
		cofferlist = new SLL();
		pofferlist = new SLL();
		ImageView image1 = new ImageView(new Image("file:src/customer.png"));
		image1.setFitHeight(80);
		image1.setFitWidth(80);
		ImageView image2 = new ImageView(new Image("file:src/checklist.png"));
		image2.setFitHeight(80);
		image2.setFitWidth(80);
		ImageView image3 = new ImageView(new Image("file:src/shopping-bag (1).png"));
		image3.setFitHeight(80);
		image3.setFitWidth(80);
		ImageView image4 = new ImageView(new Image("file:src/economy.png"));
		image4.setFitHeight(80);
		image4.setFitWidth(80);

		itemlist = new SLL();
		salelist = new SLL();
		brlist = new SLL();
		catlist = new SLL();
		prlist = new SLL<Product>();
		copy = new SLL();
		custlist = new SLL();
		readFromMysql();
		readBrandsFromMysql();
		readCategoriesFromMysql();
		readProductsFromMysql();
		readSalesFromMysql();
		readSaleItemsFromMysql();
		readFromProductOffer();
		readFromCategoryOffer();
		back = new Button("", new ImageView(new Image("file:src/icons8-back-50.png")));
		ImageView image = new ImageView(new Image("file:src/unnamed.png"));
		image.setFitHeight(250);
		image.setFitWidth(350);

		mainpane = new BorderPane();
		mainpane.setStyle("-fx-background-color: #ADD8E6;");
		mainpane.setPadding(new Insets(50));
		Button salit = new Button("", image3);
		Button cus = new Button("", image1);
		cus.setPrefSize(50, 50);
		cus.setOnAction(e -> this.setContent(customer()));
		Button pr = new Button(" ", image2);
		pr.setPrefSize(50, 50);
		pr.setOnAction(e -> this.setContent(product()));
		Button sales = new Button("", image4);
		sales.setPrefSize(50, 50);
		sales.setOnAction(e -> this.setContent(Sales()));

		VBox button = new VBox(30, cus, pr, sales, salit);
		salit.setOnAction(e -> this.setContent(SaleItem()));
		button.setAlignment(Pos.CENTER);
		HBox main = new HBox(80, button, image);
		main.setAlignment(Pos.CENTER);
		mainpane.setCenter(main);
		this.setContent(mainpane);
		ImageView i = new ImageView(new Image("file:src/homepage.png"));
		i.setFitHeight(35);
		i.setFitWidth(35);
		this.setGraphic(i);

	}

	public BorderPane customer() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #FFFFE0;");
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-50.png")));
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		Button view = new Button("", new ImageView(new Image("file:src/icons8-view-50.png")));
		HBox hbox1 = new HBox(30, add, view);
		delete.setOnAction(e -> this.setContent(deleteCustomer()));
		view.setOnAction(e -> this.setContent(viewCustomers()));
		add.setOnAction(e -> this.setContent(addCustomer()));
		HBox hbox2 = new HBox(30, delete, back);
		VBox vbox = new VBox(30, hbox1, hbox2);
		vbox.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(mainpane));
		ImageView image = new ImageView(new Image("file:src/rating.png"));
		image.setFitWidth(300);
		image.setFitHeight(300);
		HBox hbox = new HBox(80, vbox, image);
		hbox.setAlignment(Pos.CENTER);
		pane.setCenter(hbox);
		return pane;
	}

	public BorderPane addCustomer() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFFFE0;");
		Label id = labelStyle("The Customer ID :");
		TextField idtf = new TextField();
		HBox hbox = new HBox(20, id, idtf);
		idtf.setPromptText("Enter Customer ID:");
		Label name = labelStyle("The Customer Name:");
		TextField nametf = new TextField();
		nametf.setPromptText("Enter Customer Name:");

		HBox hbox2 = new HBox(20, name, nametf);

		Label email = labelStyle("The Customer Email :");
		TextField emailtf = new TextField();
		emailtf.setPromptText("Enter Customer Email:");

		HBox hbox3 = new HBox(20, email, emailtf);
		VBox mainvbox = new VBox(30, hbox, hbox2, hbox3);
		mainvbox.setAlignment(Pos.CENTER);
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		HBox bottom = new HBox(30, add, back);
		bottom.setAlignment(Pos.CENTER);
		add.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || nametf.getText().trim().isEmpty()
					|| emailtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please write all the Data", "");
			} else {
				try {
					int cusid = Integer.parseInt(idtf.getText().trim());
					Node node = custlist.FindByID(cusid);
					if (node == null) {
						if (insertmysql(String.valueOf(cusid), nametf.getText().trim(), emailtf.getText().trim())) {
							Customer c = new Customer(cusid, nametf.getText().trim(), emailtf.getText().trim());
							custlist.insert(c);
							showalert(AlertType.INFORMATION, "Done !", "Add Process is Done", "");

						} else {
							showalert(AlertType.ERROR, "Error", "Failed to add customer: " + idtf.getText().trim(), "");
						}

					} else {
						showalert(AlertType.ERROR, "ERROR!", "The Customer is Already exist", "");
					}
				} catch (Exception m) {
					showalert(AlertType.ERROR, "Exception ", m.getMessage(), "");

				}
			}
		});
		back.setOnAction(e -> this.setContent(customer()));
		ImageView image = new ImageView(new Image("file:src/add-user.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		HBox main = new HBox(80, image, mainvbox);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	public BorderPane updateCustomer() {
		BorderPane pane = new BorderPane();
		Button check = new Button("", new ImageView(new Image("file:src/icons8-check-50.png")));

		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFFFE0;");
		Label id = labelStyle("The Customer ID :");
		TextField idtf = new TextField();
		HBox hbox = new HBox(20, id, idtf);
		idtf.setPromptText("Enter Customer ID:");
		Label name = labelStyle("The Customer Name:");
		TextField nametf = new TextField();
		nametf.setPromptText("Enter Customer Name:");

		HBox hbox2 = new HBox(20, name, nametf);

		Label email = labelStyle("The Customer Email :");
		TextField emailtf = new TextField();
		emailtf.setPromptText("Enter Customer Email:");

		HBox hbox3 = new HBox(20, email, emailtf);
		VBox mainvbox = new VBox(30, hbox, hbox2, hbox3);
		mainvbox.setAlignment(Pos.CENTER);
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		HBox bottom = new HBox(30, check, update, back);

		bottom.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(viewCustomers()));
		ImageView image = new ImageView(new Image("file:src/update.png"));
		check.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Enter the Customer ID", "");

			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = custlist.FindByID(num);
				if (node == null) {
					showalert(AlertType.ERROR, "ERROR!", "The Customer Does not exist", "");
				} else {
					obj = (Customer) node.data;
					nametf.setText(obj.getName());
					emailtf.setText(obj.getEmail());
					idtf.setEditable(false);
				}

			}
		});
		update.setOnAction(e -> {
			if (nametf.getText().trim().isEmpty() || emailtf.getText().trim().isEmpty()
					|| idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please enter all the data", "");
			} else {
				if (updateCustomerById(idtf.getText().trim(), nametf.getText().trim(), emailtf.getText().trim())) {
					int num = Integer.parseInt(idtf.getText().trim());
					Customer c = new Customer(num, nametf.getText().trim(), emailtf.getText().trim());
					custlist.remove(obj);
					custlist.insert(c);
					showalert(AlertType.INFORMATION, "Done", "Update Process is Done", "");

				} else {
					showalert(AlertType.WARNING, "Warning", "Error Happened", "");
				}
			}
		});

		image.setFitHeight(300);
		image.setFitWidth(300);
		HBox main = new HBox(80, image, mainvbox);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	private Label labelStyle(String text) {
		Label label = new Label(text);
		label.setStyle("-fx-text-fill: black; -fx-font-weight: bold; -fx-font-style: italic; -fx-font-size: 16px;");
		return label;
	}

	private boolean insertmysql(String id, String name, String email) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "INSERT INTO Customer (CustomerID, Name, email) VALUES (?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, id);
			stmt.setString(2, name);
			stmt.setString(3, email);

			int rowsInserted = stmt.executeUpdate();
			if (rowsInserted > 0) {
				return true;
			}
		} catch (SQLException e) {

			showalert(AlertType.ERROR, "Error", "Failed to add customer: " + e.getMessage(), "");
		}
		return false;
	}

	public Alert showalert(AlertType type, String s1, String s2, String s3) {
		Alert addalert = new Alert(type);
		addalert.setTitle(s1);
		addalert.setHeaderText(s2);
		addalert.setContentText(s2);
		addalert.showAndWait();
		return addalert;
	}

	public BorderPane viewCustomers() {
		BorderPane pane = new BorderPane();

		pane.setStyle("-fx-background-color: #FFFFE0;");
		pane.setPadding(new Insets(50));

		TableView<Customer> table = new TableView();
		TableColumn<Customer, Integer> c1 = new TableColumn("Customer ID:");
		c1.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
		TableColumn<Customer, String> c2 = new TableColumn("Customer Name :");
		c2.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
		Label id = labelStyle("Customer ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Customer ID");
		HBox hbox = new HBox(20, id, idtf);

		TableColumn<Customer, String> c3 = new TableColumn("Customer Email :");
		c3.setCellValueFactory(cellData -> cellData.getValue().emailProperty());
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		c1.setPrefWidth(200);
		c2.setPrefWidth(200);
		c3.setPrefWidth(200);
		update.setOnAction(e -> this.setContent(updateCustomer()));
		table.getColumns().addAll(c1, c2, c3);
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please enter the Customer ID", "");
			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = custlist.FindByID(num);
				if (node == null) {
					showalert(AlertType.ERROR, "ERROR!", "The Customer ID does not exist", "");
				} else {
					SLL c = selectByIdMysql(idtf.getText().trim());
					if (c != null) {
						table.getItems().clear();
						table.setItems(c.getList());
					}
				}
			}
		});
		if (custlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(custlist.getList());
		}
		HBox top = new HBox(40, hbox, back, update);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(customer()));
		pane.setTop(top);
		pane.setCenter(table);
		return pane;
	}

	private boolean updateCustomerById(String customerId, String newName, String newEmail) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "UPDATE Customer SET Name = ?, email = ? WHERE CustomerID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, newName);
			stmt.setString(2, newEmail);
			stmt.setString(3, customerId);

			int rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
				return true;
			} else {
				return false;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public BorderPane deleteCustomer() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #FFFFE0;");
		Label id = labelStyle("Customer ID:");
		pane.setPadding(new Insets(50));
		TextField idtf = new TextField();
		idtf.setPromptText("Enter Customer ID:");
		HBox hbox = new HBox(20, id, idtf);
		HBox top = new HBox(40, hbox, back);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(customer()));
		TableView<Customer> table = new TableView();
		TableColumn<Customer, Integer> c1 = new TableColumn("Customer ID:");
		c1.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
		TableColumn<Customer, String> c2 = new TableColumn("Customer Name:");
		c2.setCellValueFactory(cellData -> cellData.getValue().nameProperty());
		TableColumn<Customer, String> c3 = new TableColumn("Customer Email:");
		c3.setCellValueFactory(cellData -> cellData.getValue().emailProperty());
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "PLease write the Customer ID", "");

			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = custlist.FindByID(num);
				if (node == null) {
					showalert(AlertType.ERROR, "ERROR!", "The Customer ID does not exist", "");
				} else {
					Customer c = (Customer) node.data;
					if (deletemysql(String.valueOf(num))) {
						custlist.remove(c);
						if (custlist.isEmpty()) {

						} else {
							table.getItems().clear();
							table.setItems(custlist.getList());
						}
						showalert(AlertType.INFORMATION, "Done ", "Delete Process is Done", "");

					}
				}
			}
		});
		table.getColumns().addAll(c1, c2, c3);
		if (custlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(custlist.getList());
		}
		pane.setCenter(table);
		pane.setTop(top);
		return pane;
	}

	public void readFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Customer";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int customerId = rs.getInt("CustomerID");
				String name = rs.getString("Name");
				String email = rs.getString("email");
				custlist.insert(new Customer(customerId, name, email));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private boolean deletemysql(String id) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String deleteCustomerQuery = "DELETE FROM Customer WHERE CustomerID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement deleteCustomerStmt = conn.prepareStatement(deleteCustomerQuery)) {

			deleteCustomerStmt.setString(1, id);
			int rowsDeleted = deleteCustomerStmt.executeUpdate();

			if (rowsDeleted > 0) {
				return true;
			} else {
				showalert(AlertType.WARNING, "Warning", "No customer found with the given ID.", "");
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to delete customer: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane product() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-50.png")));
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		Button view = new Button("", new ImageView(new Image("file:src/icons8-view-50.png")));
		HBox hbox1 = new HBox(30, add, view);
		add.setOnAction(e -> this.setContent(addProduct()));
		delete.setOnAction(e -> this.setContent(deleteProduct()));
		hbox1.setAlignment(Pos.CENTER);
		HBox hbox2 = new HBox(30, delete, back);
		hbox2.setAlignment(Pos.CENTER);
		view.setOnAction(e -> this.setContent(viewProduct()));
		back.setOnAction(e -> this.setContent(mainpane));
		VBox btn = new VBox(30, hbox1, hbox2);
		btn.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/products.png"));
		image.setFitWidth(300);
		image.setFitHeight(300);
		HBox main = new HBox(80, btn, image);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		return pane;
	}

	private SLL selectByIdMysql(String customerId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Customer WHERE CustomerID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, customerId);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("CustomerID");
					String name = rs.getString("Name");
					String email = rs.getString("email");
					Customer c = new Customer(id, name, email);
					copy.insert(c);
					return copy;
				} else {
					System.out.println("No customer found with ID: " + customerId);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public BorderPane addProduct() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		Label id = labelStyle("Porduct ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter Product ID");
		HBox hbox1 = new HBox(20, id, idtf);
		Label name = labelStyle("Porduct Name:");
		TextField nametf = new TextField();
		nametf.setPromptText("Enter Product Name");
		HBox hbox2 = new HBox(20, name, nametf);
		Label price = labelStyle("Porduct Price:");
		TextField pricetf = new TextField();
		pricetf.setPromptText("Enter the Price");

		HBox hbox3 = new HBox(20, price, pricetf);
		Label cost = labelStyle("Porduct Cost:");
		TextField costtf = new TextField();
		costtf.setPromptText("Enter the Cost");

		HBox hbox4 = new HBox(20, cost, costtf);
		Label brand = labelStyle("Porduct Brand ID:");
		TextField brandtf = new TextField();
		brandtf.setPromptText("Enter the Brand ID");

		HBox hbox5 = new HBox(20, brand, brandtf);
		Label catid = labelStyle("Porduct Category:");
		TextField catidtf = new TextField();
		catidtf.setPromptText("Enter the Category ID");
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));

		HBox hbox6 = new HBox(20, catid, catidtf);
		Label q = labelStyle("Porduct Quantity:");
		TextField qtf = new TextField();
		qtf.setPromptText("Enter the Quantity ");

		HBox hbox7 = new HBox(20, q, qtf);
		Label exp = labelStyle("Porduct Expiration:");
		DatePicker exptf = new DatePicker();
		exptf.setPromptText("Enter the Expiration ");

		HBox hbox8 = new HBox(20, exp, exptf);
		VBox v1 = new VBox(30, hbox1, hbox2, hbox3, hbox4);
		v1.setAlignment(Pos.CENTER);
		VBox v2 = new VBox(30, hbox5, hbox6, hbox7, hbox8);
		v2.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/add-to-cart.png"));
		image.setFitHeight(300);
		Button viewcat = new Button("", new ImageView(new Image("file:src/icons8-category-50.png")));
		Button viewbrand = new Button("", new ImageView(new Image("file:src/icons8-add-tag-50.png")));
		viewcat.setOnAction(e -> this.setContent(CategoryView()));
		viewbrand.setOnAction(e -> this.setContent(BrandView()));
		image.setFitWidth(300);
		HBox bottom = new HBox(30, back, add, viewcat, viewbrand);
		bottom.setAlignment(Pos.CENTER);
		HBox labels = new HBox(30, v1, v2);
		labels.setAlignment(Pos.CENTER);
		HBox main = new HBox(50, image, labels);
		add.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || nametf.getText().trim().isEmpty() || exptf.getValue() == null
					|| brandtf.getText().trim().isEmpty() || catidtf.getText().trim().isEmpty()
					|| pricetf.getText().trim().isEmpty() || costtf.getText().trim().isEmpty()
					|| qtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please Write all the Data", "");
			} else {
				LocalDate date = exptf.getValue();

				String str = (date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
				if (isAvailable(str)) {
					if (prlist.isEmpty()) {
						try {
							int num1 = Integer.parseInt(catidtf.getText().trim());
							Node node1 = catlist.findByC(num1);
							if (node1 == null) {
								showalert(AlertType.ERROR, "ERROR!", "The Category ID does not exist", "");
							} else {
								int num2 = Integer.parseInt(brandtf.getText().trim());
								Node node2 = brlist.findByB(num2);
								if (node2 == null) {
									showalert(AlertType.ERROR, "ERROR!", "The Brand ID does not exist", "");

								} else {
									int prid = Integer.parseInt(idtf.getText().trim());
									int prq = Integer.parseInt(qtf.getText().trim());
									double prprice = Double.parseDouble(pricetf.getText().trim());
									double prcost = Double.parseDouble(costtf.getText().trim());

									if (insertProduct(prid, nametf.getText().trim(), prprice, prcost, prq, str, num2,
											num1)) {
										Product pr = new Product(prid, nametf.getText().trim(), str, prq, num1, num2,
												prprice, prcost);
										prlist.insert(pr);
										showalert(AlertType.INFORMATION, "Done", "Add Process is Done", "");
									} else {
										showalert(AlertType.WARNING, "Warning", "Error occured ", "");
									}

								}
							}
						} catch (Exception m) {
							showalert(AlertType.ERROR, "Exception ", m.getMessage(), "");

						}
					} else {
						try {
							int num = Integer.parseInt(idtf.getText().trim());
							Node node = prlist.findByP(num);
							if (node == null) {
								int num1 = Integer.parseInt(catidtf.getText().trim());
								Node node1 = catlist.findByC(num1);
								if (node1 == null) {
									showalert(AlertType.ERROR, "ERROR!", "The Category ID does not exist", "");
								} else {
									int num2 = Integer.parseInt(brandtf.getText().trim());
									Node node2 = brlist.findByB(num2);
									if (node2 == null) {
										showalert(AlertType.ERROR, "ERROR!", "The Brand ID does not exist", "");

									} else {
										int prid = Integer.parseInt(idtf.getText().trim());
										int prq = Integer.parseInt(qtf.getText().trim());
										double prprice = Double.parseDouble(pricetf.getText().trim());
										double prcost = Double.parseDouble(costtf.getText().trim());

										if (insertProduct(prid, nametf.getText().trim(), prprice, prcost, prq, str,
												num2, num1)) {
											Product pr = new Product(prid, nametf.getText().trim(), str, prq, num1,
													num2, prprice, prcost);
											prlist.insert(pr);
											showalert(AlertType.INFORMATION, "Done", "Add Process is Done", "");
										} else {
											showalert(AlertType.WARNING, "Warning", "Error occured ", "");
										}
									}
								}
							} else {
								showalert(AlertType.ERROR, "ERROR!", "Product ID already exist", "");
							}
						} catch (Exception m) {
							showalert(AlertType.ERROR, "Exception ", m.getMessage(), "");

						}
					}
				} else {
					showalert(AlertType.WARNING, "Warning", "The date is Expired Date for the product", "");
				}
			}
		});
		back.setOnAction(e -> this.setContent(product()));
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	public boolean isAvailable(String date) {
		if (date == null || date.trim().isEmpty()) {
			return false;
		}

		try {
			String[] part = date.split("\\-");
			if (part.length != 3) {
				return false;
			}

			int year = Integer.parseInt(part[0].trim());
			int month = Integer.parseInt(part[1].trim()) - 1;

			int day = Integer.parseInt(part[2].trim());

			Calendar inputDate = new GregorianCalendar(year, month, day);

			if (inputDate.get(Calendar.YEAR) != year || inputDate.get(Calendar.MONTH) != month
					|| inputDate.get(Calendar.DAY_OF_MONTH) != day) {
				return false;
			}

			Calendar currentDate = Calendar.getInstance();

			inputDate.set(Calendar.HOUR_OF_DAY, 0);
			inputDate.set(Calendar.MINUTE, 0);
			inputDate.set(Calendar.SECOND, 0);
			inputDate.set(Calendar.MILLISECOND, 0);

			currentDate.set(Calendar.HOUR_OF_DAY, 0);
			currentDate.set(Calendar.MINUTE, 0);
			currentDate.set(Calendar.SECOND, 0);
			currentDate.set(Calendar.MILLISECOND, 0);

			return inputDate.after(currentDate);

		} catch (NumberFormatException e) {
			return false;
		}
	}

	public BorderPane viewProduct() {
		BorderPane pane = new BorderPane();
		Button offer = new Button("", new ImageView(new Image("file:src/icons8-offer-50.png")));
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #D2B48C;");
		TableView<Product> table = new TableView<>();
		TableColumn<Product, Integer> c1 = new TableColumn<>("Product ID:");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIDP().asObject());
		TableColumn<Product, String> c2 = new TableColumn<>("Product Name:");
		c2.setCellValueFactory(cellData -> cellData.getValue().getNameP());
		TableColumn<Product, Integer> c3 = new TableColumn<>("Product Quantity:");
		c3.setCellValueFactory(cellData -> cellData.getValue().getQP().asObject());
		TableColumn<Product, String> c4 = new TableColumn<>("Product Expiration:");
		c4.setCellValueFactory(cellData -> cellData.getValue().getDateP());
		TableColumn<Product, Integer> c5 = new TableColumn<>("Category ID:");
		c5.setCellValueFactory(cellData -> cellData.getValue().getCatIDP().asObject());
		TableColumn<Product, Integer> c6 = new TableColumn<>("Brand ID:");
		c6.setCellValueFactory(cellData -> cellData.getValue().getBrandID().asObject());
		TableColumn<Product, Double> c7 = new TableColumn<>("Product Price:");
		c7.setCellValueFactory(cellData -> cellData.getValue().getPriceP().asObject());
		TableColumn<Product, Double> c8 = new TableColumn<>("Product Cost:");
		c8.setCellValueFactory(cellData -> cellData.getValue().getCostP().asObject());
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		Label id = labelStyle("Product ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Product ID");
		HBox hbox = new HBox(20, id, idtf);
		update.setOnAction(e -> this.setContent(updateProduct()));
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please enter the Product ID", "");
			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = prlist.findByP(num);
				if (node == null) {
					showalert(AlertType.ERROR, "ERROR ", "The product Id does not exist", "");
				} else {

					SLL s1 = selectProductByIdMysql(idtf.getText().trim());
					if (s1.isEmpty()) {
						showalert(AlertType.WARNING, "Warning", "there is no such product id ", "");
					} else {
						table.getItems().clear();
						table.setItems(s1.getList());
					}
				}

			}
		});
		offer.setOnAction(e -> this.setContent(viewProductoffer()));
		HBox top = new HBox(40, hbox, back, update, offer);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		table.getColumns().addAll(c1, c2, c3, c4, c5, c6, c7, c8);
		if (prlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(prlist.getList());
		}
		back.setOnAction(e -> this.setContent(product()));

		pane.setTop(top);
		pane.setCenter(table);
		return pane;
	}

	public void readProductsFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Product";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int productId = rs.getInt("ProductID");
				String name = rs.getString("Name");
				double price = rs.getDouble("price");
				double cost = rs.getDouble("cost");
				int quantity = rs.getInt("quantity");
				String expiration = rs.getString("expiration");
				int brandId = rs.getInt("BrandID");
				int catId = rs.getInt("CatID");

				if (isAvailable(expiration)) {
					Node node = catlist.findByC(catId);
					if (node != null) {
						Node node2 = brlist.findByB(brandId);
						if (node2 != null) {
							Product pr = new Product(productId, name, expiration, quantity, catId, brandId, price,
									cost);
							System.out.println("the product is" + pr.toString());
							prlist.insert(pr);
						} else {
							showalert(AlertType.ERROR, "ERROR", "The Brand  ID does not exist ", "");

						}

					} else {
						showalert(AlertType.ERROR, "ERROR", "The Category ID does not exist ", "");

					}
				} else {
					showalert(AlertType.ERROR, "ERROR", "The Product is already expired ", "");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void readBrandsFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Brand";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int brandid = rs.getInt("BrandID");
				String name = rs.getString("Name");

				if (brlist.isEmpty()) {
					Brand b = new Brand(brandid, name);
					brlist.insert(b);
				} else {
					Node node = brlist.findByB(brandid);
					if (node == null) {
						Brand b = new Brand(brandid, name);
						brlist.insert(b);
					} else {
						showalert(AlertType.ERROR, "ERROR", "The Bramd  ID already exist" + brandid, "");
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void readCategoriesFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Category";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int catid = rs.getInt("CatID");
				String name = rs.getString("Name");

				if (catlist.isEmpty()) {
					Category c = new Category(catid, name);
					catlist.insert(c);
				} else {
					Node node = catlist.findByC(catid);
					if (node == null) {
						Category c = new Category(catid, name);
						catlist.insert(c);
					} else {
						showalert(AlertType.ERROR, "ERROR", "The Category ID already exist" + catid, "");
					}

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public BorderPane BrandView() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		TableView<Brand> table = new TableView<>();
		TableColumn<Brand, Integer> c1 = new TableColumn<>("Brand ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIDP().asObject());
		TableColumn<Brand, String> c2 = new TableColumn<>("Brand Name");
		c2.setCellValueFactory(cellData -> cellData.getValue().getNameP());
		c1.setPrefWidth(400);
		c2.setPrefWidth(400);
		table.getColumns().addAll(c1, c2);
		if (brlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(brlist.getList());
		}
		back.setOnAction(e -> this.setContent(addProduct()));
		pane.setCenter(table);
		back.setAlignment(Pos.CENTER);
		pane.setTop(back);
		return pane;
	}

	public BorderPane CategoryView() {
		BorderPane pane = new BorderPane();
		Button offer = new Button("", new ImageView(new Image("file:src/icons8-offer-50.png")));

		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		TableView<Category> table = new TableView<>();
		TableColumn<Category, Integer> c1 = new TableColumn<>("Category ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIDP().asObject());
		TableColumn<Category, String> c2 = new TableColumn<>("Category Name");
		c2.setCellValueFactory(cellData -> cellData.getValue().getNameP());
		c1.setPrefWidth(400);
		c2.setPrefWidth(400);
		table.getColumns().addAll(c1, c2);
		if (catlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(catlist.getList());
		}
		back.setOnAction(e -> this.setContent(addProduct()));
		pane.setCenter(table);
		back.setAlignment(Pos.CENTER);
		HBox top = new HBox(40, back, offer);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		offer.setOnAction(e -> this.setContent(viewCategoryOffer()));
		pane.setTop(top);
		return pane;
	}

	private boolean insertProduct(int id, String name, double price, double cost, int quantity, String expiration,
			int brandId, int categoryId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "INSERT INTO Product (ProductID, Name, price, cost, quantity, expiration, BrandID, CatID) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, id);
			stmt.setString(2, name);
			stmt.setDouble(3, price);
			stmt.setDouble(4, cost);
			stmt.setInt(5, quantity);
			stmt.setString(6, expiration);
			stmt.setInt(7, brandId);
			stmt.setInt(8, categoryId);

			int rowsInserted = stmt.executeUpdate();
			if (rowsInserted > 0) {
				return true;
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to add product: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane deleteProduct() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		TableView<Product> table = new TableView<>();
		TableColumn<Product, Integer> c1 = new TableColumn<>("Product ID:");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIDP().asObject());
		TableColumn<Product, String> c2 = new TableColumn<>("Product Name:");
		c2.setCellValueFactory(cellData -> cellData.getValue().getNameP());
		TableColumn<Product, Integer> c3 = new TableColumn<>("Product Quantity:");
		c3.setCellValueFactory(cellData -> cellData.getValue().getQP().asObject());
		TableColumn<Product, String> c4 = new TableColumn<>("Product Expiration:");
		c4.setCellValueFactory(cellData -> cellData.getValue().getDateP());
		TableColumn<Product, Integer> c5 = new TableColumn<>("Category ID:");
		c5.setCellValueFactory(cellData -> cellData.getValue().getCatIDP().asObject());
		TableColumn<Product, Integer> c6 = new TableColumn<>("Brand ID:");
		c6.setCellValueFactory(cellData -> cellData.getValue().getBrandID().asObject());
		TableColumn<Product, Double> c7 = new TableColumn<>("Product Price:");
		c7.setCellValueFactory(cellData -> cellData.getValue().getPriceP().asObject());
		TableColumn<Product, Double> c8 = new TableColumn<>("Product Cost:");
		c8.setCellValueFactory(cellData -> cellData.getValue().getCostP().asObject());
		table.getColumns().addAll(c1, c2, c3, c4, c5, c6, c7, c8);
		if (prlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(prlist.getList());
		}
		Label id = labelStyle("Product ID:");
		TextField idtf = new TextField();

		idtf.setPromptText("Enter Product ID:");
		HBox hbox = new HBox(20, id, idtf);
		HBox top = new HBox(40, hbox, back);
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please enter the product ID", "");
			} else {
				if (prlist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "The porduct list is empty", "");

				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = prlist.findByP(num);
					if (node == null) {
						showalert(AlertType.ERROR, "ERROR!", "Product ID does not exist", "");

					} else {
						if (deleteProduct(num)) {
							Product p = (Product) node.data;
							prlist.remove(p);
							if (prlist.isEmpty()) {

							} else {
								table.getItems().clear();
								table.setItems(prlist.getList());
							}
							showalert(AlertType.INFORMATION, "Done", "Delete Process is Done", "");
						}
					}
				}
			}
		});
		top.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(product()));
		top.setPadding(new Insets(20));
		pane.setTop(top);
		pane.setCenter(table);
		return pane;
	}

	private boolean deleteProduct(int id) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String deleteProductQuery = "DELETE FROM Product WHERE ProductID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement deleteProductStmt = conn.prepareStatement(deleteProductQuery)) {

			deleteProductStmt.setInt(1, id);
			int rowsDeleted = deleteProductStmt.executeUpdate();

			if (rowsDeleted > 0) {
				return true;
			} else {
				showalert(AlertType.WARNING, "Warning", "No product found with the given ID.", "");
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to delete product: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane updateProduct() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");
		pane.setPadding(new Insets(50));
		Label id = labelStyle("Porduct ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter Product ID");
		HBox hbox1 = new HBox(20, id, idtf);
		Label name = labelStyle("Porduct Name:");
		TextField nametf = new TextField();
		nametf.setPromptText("Enter Product Name");
		HBox hbox2 = new HBox(20, name, nametf);
		Label price = labelStyle("Porduct Price:");
		TextField pricetf = new TextField();
		pricetf.setPromptText("Enter the Price");

		HBox hbox3 = new HBox(20, price, pricetf);
		Label cost = labelStyle("Porduct Cost:");
		TextField costtf = new TextField();
		costtf.setPromptText("Enter the Cost");

		HBox hbox4 = new HBox(20, cost, costtf);
		Label brand = labelStyle("Porduct Brand ID:");
		TextField brandtf = new TextField();
		brandtf.setPromptText("Enter the Brand ID");

		HBox hbox5 = new HBox(20, brand, brandtf);
		Label catid = labelStyle("Porduct Category:");
		TextField catidtf = new TextField();
		catidtf.setPromptText("Enter the Category ID");
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));

		HBox hbox6 = new HBox(20, catid, catidtf);
		Label q = labelStyle("Porduct Quantity:");
		TextField qtf = new TextField();
		qtf.setPromptText("Enter the Quantity ");

		HBox hbox7 = new HBox(20, q, qtf);
		Label exp = labelStyle("Porduct Expiration:");
		DatePicker exptf = new DatePicker();
		exptf.setPromptText("Enter the Expiration ");

		HBox hbox8 = new HBox(20, exp, exptf);
		VBox v1 = new VBox(30, hbox1, hbox2, hbox3, hbox4);
		v1.setAlignment(Pos.CENTER);
		VBox v2 = new VBox(30, hbox5, hbox6, hbox7, hbox8);
		v2.setAlignment(Pos.CENTER);
		HBox labels = new HBox(30, v1, v2);
		labels.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/product.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		Button viewcat = new Button("", new ImageView(new Image("file:src/icons8-category-50.png")));
		Button viewbrand = new Button("", new ImageView(new Image("file:src/icons8-add-tag-50.png")));
		viewcat.setOnAction(e -> this.setContent(CategoryView()));
		viewbrand.setOnAction(e -> this.setContent(BrandView()));
		Button check = new Button("", new ImageView(new Image("file:src/icons8-check-50.png")));
		check.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR!", "Please enter Product ID", "");

			} else {
				if (prlist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "There is no product to be updated", "");
				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = prlist.findByP(num);
					if (node == null) {
						showalert(AlertType.WARNING, "Warning", "The Product ID does not exist", "");
					} else {
						temp = (Product) node.data;
						idtf.setEditable(false);
						nametf.setText(temp.getName());
						catidtf.setText(String.valueOf(temp.getCatid()));
						brandtf.setText(String.valueOf(temp.getBrandid()));
						qtf.setText(String.valueOf(temp.getQ()));
						LocalDate d = LocalDate.parse(temp.getDate());
						exptf.setValue(d);
						pricetf.setText(String.valueOf(temp.getPrice()));
						costtf.setText(String.valueOf(temp.getCost()));

					}
				}
			}
		});
		update.setOnAction(e -> {
			if (nametf.getText().trim().isEmpty() || costtf.getText().trim().isEmpty() || qtf.getText().trim().isEmpty()
					|| catidtf.getText().trim().isEmpty() || pricetf.getText().trim().isEmpty()
					|| brandtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "Error!", " please enter all the data ", "");

			} else {
				int num1 = Integer.parseInt(catidtf.getText().trim());
				Node node1 = catlist.findByC(num1);
				if (node1 == null) {
					showalert(AlertType.WARNING, "Warning", "The Category ID does not exist", "");
				} else {
					int num2 = Integer.parseInt(brandtf.getText().trim());
					Node node2 = brlist.findByB(num2);
					if (node2 == null) {
						showalert(AlertType.WARNING, "Warning", "The Brand ID does not exist", "");
					} else {
						LocalDate date = exptf.getValue();

						String str = (date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
						if (isAvailable(str)) {

							int num = Integer.parseInt(idtf.getText().trim());
							int prq = Integer.parseInt(qtf.getText().trim());
							double prprice = Double.parseDouble(pricetf.getText().trim());
							double prcost = Double.parseDouble(costtf.getText().trim());

							if (updateProductById(num, nametf.getText().trim(), prprice, prcost, prq, str, num2,
									num1)) {
								Product npr = new Product(num, nametf.getText().trim(), str, prq, num1, num2, prprice,
										prcost);
								prlist.remove(temp);
								prlist.insert(npr);
								showalert(AlertType.INFORMATION, "Done", "update Process is Done", "");
							} else {
								showalert(AlertType.WARNING, "Warning", "Error Occured ", "");
							}

						} else {
							showalert(AlertType.WARNING, "Warning ", "The date of the product is expired", "");
						}
					}
				}
			}
		});
		HBox main = new HBox(50, labels, image);
		main.setAlignment(Pos.CENTER);
		HBox btns = new HBox(30, check, update, viewcat, viewbrand, back);
		back.setOnAction(e -> this.setContent(viewProduct()));
		btns.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		pane.setBottom(btns);
		return pane;
	}

	private boolean updateProductById(int productId, String newName, double newPrice, double newCost, int newQuantity,
			String newExpiration, int newBrandID, int newCatID) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "UPDATE Product SET Name = ?, Price = ?, Cost = ?, Quantity = ?, Expiration = ?, BrandID = ?, CatID = ? "
				+ "WHERE ProductID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, newName);
			stmt.setDouble(2, newPrice);
			stmt.setDouble(3, newCost);
			stmt.setInt(4, newQuantity);
			stmt.setString(5, newExpiration);
			stmt.setInt(6, newBrandID);
			stmt.setInt(7, newCatID);
			stmt.setInt(8, productId);

			int rowsUpdated = stmt.executeUpdate();
			return rowsUpdated > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	private SLL selectProductByIdMysql(String productId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Product WHERE ProductID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, productId);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("ProductID");
					String name = rs.getString("Name");
					String expiration = rs.getString("expiration");
					int quantity = rs.getInt("quantity");
					int categoryId = rs.getInt("CatID");
					int brandId = rs.getInt("BrandID");
					double price = rs.getDouble("price");
					double cost = rs.getDouble("cost");

					Product product = new Product(id, name, expiration, quantity, categoryId, brandId, price, cost);
					SLL list = new SLL();
					list.addLast(product);
					return list;
				} else {
					System.out.println("No product found with ID: " + productId);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public BorderPane Sales() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));

		pane.setStyle("-fx-background-color: #FFDAB9;");
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-50.png")));
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		Button view = new Button("", new ImageView(new Image("file:src/icons8-view-50.png")));
		HBox hbox1 = new HBox(30, add, view);
		delete.setOnAction(e -> this.setContent(deleteSale()));
		add.setOnAction(e -> this.setContent(addSale()));
		HBox hbox2 = new HBox(30, delete, back);
		back.setOnAction(e -> this.setContent(mainpane));
		view.setOnAction(e -> this.setContent(viewSale()));
		VBox btn = new VBox(30, hbox1, hbox2);
		btn.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/sale.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		HBox main = new HBox(80, btn, image);
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		return pane;
	}

	public BorderPane addSale() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFDAB9;");

		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		HBox bottom = new HBox(30, back, add);
		back.setOnAction(e -> this.setContent(Sales()));
		bottom.setAlignment(Pos.CENTER);
		Label id = labelStyle("Sale ID:");
		TextField idtf = new TextField();
		HBox hbox1 = new HBox(20, id, idtf);
		idtf.setPromptText("Enter the Sale ID");
		Label cid = labelStyle("Customer ID:");
		TextField cidtf = new TextField();
		HBox hbox2 = new HBox(20, cid, cidtf);
		cidtf.setPromptText("Enter the Customer ID");

		Label date = labelStyle("Date:");
		DatePicker datetf = new DatePicker();
		HBox hbox3 = new HBox(20, date, datetf);
		datetf.setPromptText("Enter the Date");
		Label am = labelStyle("The Total Amount");
		TextField amtf = new TextField();
		HBox hbox4 = new HBox(20, am, amtf);
		amtf.setPromptText("Enter the Total Amount");
		Label dis = labelStyle("The Total Discount");
		TextField distf = new TextField();
		HBox hbox5 = new HBox(20, dis, distf);
		distf.setPromptText("Enter the Total Discount");
		VBox mainvbox = new VBox(20, hbox1, hbox2, hbox3, hbox4, hbox5);
		mainvbox.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/acquisition.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		HBox main = new HBox(60, mainvbox, image);
		main.setAlignment(Pos.CENTER);
		add.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || distf.getText().trim().isEmpty() || cidtf.getText().trim().isEmpty()
					|| amtf.getText().trim().isEmpty() || datetf.getValue() == null) {
				showalert(AlertType.ERROR, "ERROR", "Please Enter all the data", "");
			} else {
				if (salelist.isEmpty()) {
					if (!custlist.isEmpty()) {
						int cusid = Integer.parseInt(cidtf.getText().trim());
						Node node = custlist.FindByID(cusid);
						if (node == null) {
							showalert(AlertType.ERROR, "ERROR", "The Category ID does not exits", "");
						} else {
							LocalDate d = datetf.getValue();

							String str = (d.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

							if (isAvailable(str)) {
								double totalam = Double.parseDouble(amtf.getText().trim());
								double totaldis = Double.parseDouble(distf.getText().trim());
								int num = Integer.parseInt(idtf.getText().trim());
								if (insertSale(num, cusid, str, totalam, totaldis)) {
									Sale s = new Sale(num, cusid, str, totalam, totaldis);
									salelist.insert(s);
									showalert(AlertType.INFORMATION, "Done", "Add Process is Done", "");
								} else {
									showalert(AlertType.WARNING, "Warning", "Error Occured", "");
								}

							} else {
								showalert(AlertType.WARNING, "Warning", "The sale date is expired", "");
							}
						}
					} else {
						showalert(AlertType.WARNING, "Warning", "There is not Customer ", "");
					}

				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = salelist.FindByS(num);
					if (node == null) {
						if (!custlist.isEmpty()) {
							int cusid = Integer.parseInt(cidtf.getText().trim());
							Node node1 = custlist.FindByID(cusid);
							if (node1 == null) {
								showalert(AlertType.ERROR, "ERROR", "The Customer ID does not exits", "");
							} else {
								LocalDate d = datetf.getValue();

								String str = (d.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));

								if (isAvailable(str)) {
									double totalam = Double.parseDouble(amtf.getText().trim());
									double totaldis = Double.parseDouble(distf.getText().trim());
									if (insertSale(num, cusid, str, totalam, totaldis)) {
										Sale s = new Sale(num, cusid, str, totalam, totaldis);
										salelist.insert(s);
										showalert(AlertType.INFORMATION, "Done", "Add Process is Done", "");
									} else {
										showalert(AlertType.WARNING, "Warning", "Error Occured", "");
									}

								} else {
									showalert(AlertType.WARNING, "Warning", "The sale date is expired", "");
								}
							}
						} else {
							showalert(AlertType.WARNING, "Warning", "There is not Categories ", "");
						}
					} else {
						showalert(AlertType.ERROR, "Error", "The Sale ID is already exist", "");
					}
				}
			}
		});
		pane.setBottom(bottom);
		pane.setCenter(main);
		return pane;
	}

	public void readSalesFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Sale";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int saleId = rs.getInt("SaleID");
				int customerId = rs.getInt("CustomerID");
				String date = rs.getString("date");
				double totalAmount = rs.getDouble("total_amount");
				double totalDiscount = rs.getDouble("total_discount");

				Node node = custlist.FindByID(customerId);
				if (node == null) {
					showalert(AlertType.ERROR, "ERROR", "The Customer ID does not exist", "");

				} else {
					if (isAvailable(date)) {
						Sale sale = new Sale(saleId, customerId, date, totalAmount, totalDiscount);
						System.out.println("The sale is: " + sale.toString());
						salelist.insert(sale);
					} else {
						showalert(AlertType.WARNING, "Warning", "The Sale is Expired", "");
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean insertSale(int saleId, int customerId, String date, double totalAmount, double totalDiscount) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "INSERT INTO Sale (SaleID, CustomerID, date, total_amount, total_discount) VALUES (?, ?, ?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, saleId);
			stmt.setInt(2, customerId);
			stmt.setString(3, date);
			stmt.setDouble(4, totalAmount);
			stmt.setDouble(5, totalDiscount);

			int rowsInserted = stmt.executeUpdate();
			if (rowsInserted > 0) {
				return true;
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to add sale: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane viewSale() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFDAB9;");
		Label id = labelStyle("Enter the Sale ID :");
		TextField idtf = new TextField();
		HBox hbox = new HBox(20, id, idtf);
		idtf.setPromptText("Enter the Sale ID");
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		HBox top = new HBox(30, hbox, back, update);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		update.setOnAction(e -> this.setContent(updateSale()));
		TableView<Sale> table = new TableView<>();

		TableColumn<Sale, Integer> c1 = new TableColumn<>("Sale ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<Sale, Integer> c2 = new TableColumn<>("Customer ID");
		c2.setCellValueFactory(cellData -> cellData.getValue().getCidP().asObject());
		TableColumn<Sale, String> c3 = new TableColumn<>("Date");
		c3.setCellValueFactory(cellData -> cellData.getValue().getDateP());
		TableColumn<Sale, Double> c4 = new TableColumn<>("Total Amount");
		c4.setCellValueFactory(cellData -> cellData.getValue().getTotalamountP().asObject());
		TableColumn<Sale, Double> c5 = new TableColumn<>("Total Discount");
		c5.setCellValueFactory(cellData -> cellData.getValue().getTotaldisP().asObject());
		table.getColumns().addAll(c1, c2, c3, c4, c5);
		if (salelist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(salelist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "Error", "please enter the Sale id", "");
			} else {
				if (salelist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "The Sale list is empty", "");
				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = salelist.FindByS(num);
					if (node == null) {
						showalert(AlertType.WARNING, "Warning", "The Sale ID does not exist", "");
					} else {
						SLL copy = selectSaleByIdMysql(num);
						if (copy.isEmpty()) {

						} else {
							table.getItems().clear();
							table.setItems(copy.getList());
						}
					}

				}
			}
		});
		back.setOnAction(e -> this.setContent(Sales()));
		pane.setCenter(table);

		pane.setTop(top);
		return pane;
	}

	private SLL selectSaleByIdMysql(int saleId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM Sale WHERE SaleID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, saleId);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("SaleID");
					int customerId = rs.getInt("CustomerID");
					String date = rs.getString("date");
					double totalAmount = rs.getDouble("total_amount");
					double totalDiscount = rs.getDouble("total_discount");

					Sale sale = new Sale(id, customerId, date, totalAmount, totalDiscount);
					SLL list = new SLL();
					list.addLast(sale);
					return list;
				} else {
					System.out.println("No sale found with ID: " + saleId);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public BorderPane deleteSale() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFDAB9;");
		Label id = labelStyle("Enter the Sale ID :");
		TextField idtf = new TextField();
		HBox hbox = new HBox(20, id, idtf);
		idtf.setPromptText("Enter the Sale ID");
		HBox top = new HBox(30, hbox, back);
		top.setPadding(new Insets(20));
		top.setAlignment(Pos.CENTER);
		TableView<Sale> table = new TableView<>();

		TableColumn<Sale, Integer> c1 = new TableColumn<>("Sale ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<Sale, Integer> c2 = new TableColumn<>("Customer ID");
		c2.setCellValueFactory(cellData -> cellData.getValue().getCidP().asObject());
		TableColumn<Sale, String> c3 = new TableColumn<>("Date");
		c3.setCellValueFactory(cellData -> cellData.getValue().getDateP());
		TableColumn<Sale, Double> c4 = new TableColumn<>("Total Amount");
		c4.setCellValueFactory(cellData -> cellData.getValue().getTotalamountP().asObject());
		TableColumn<Sale, Double> c5 = new TableColumn<>("Total Discount");
		c5.setCellValueFactory(cellData -> cellData.getValue().getTotaldisP().asObject());
		table.getColumns().addAll(c1, c2, c3, c4, c5);
		if (salelist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(salelist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "PLease enter the sale id ", "");
			} else {
				if (!salelist.isEmpty()) {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = salelist.FindByS(num);

					if (node == null) {
						showalert(AlertType.ERROR, "ERROR", "The sale id does not exist ", "");

					} else {
						if (deleteSaleMysql(num)) {
							Sale del = (Sale) node.data;
							salelist.remove(del);
							if (salelist.isEmpty()) {

							} else {

								table.getItems().clear();
								table.setItems(salelist.getList());
								showalert(AlertType.INFORMATION, "Done", "Delete Process is Done", "");

							}
						}
					}
				} else {
					showalert(AlertType.WARNING, "Warning", "There is no sales to be deleted ", "");

				}
			}
		});
		pane.setCenter(table);
		pane.setTop(top);
		return pane;
	}

	private boolean deleteSaleMysql(int saleId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String deleteSaleQuery = "DELETE FROM Sale WHERE SaleID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement deleteSaleStmt = conn.prepareStatement(deleteSaleQuery)) {

			deleteSaleStmt.setInt(1, saleId);
			int rowsDeleted = deleteSaleStmt.executeUpdate();

			if (rowsDeleted > 0) {
				return true;
			} else {
				showalert(AlertType.WARNING, "Warning", "No sale found with the given ID.", "");
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to delete sale: " + e.getMessage(), "");
		}
		return false;
	}

	private Sale up;

	public BorderPane updateSale() {
		BorderPane pane = new BorderPane();

		pane.setPadding(new Insets(50));

		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));
		HBox bottom = new HBox(30, back, update);
		bottom.setAlignment(Pos.CENTER);
		pane.setStyle("-fx-background-color: #FFDAB9;");
		Label id = labelStyle("Sale ID:");
		TextField idtf = new TextField();
		HBox hbox1 = new HBox(20, id, idtf);
		idtf.setPromptText("Enter the Sale ID");
		Label cid = labelStyle("Customer ID:");
		TextField cidtf = new TextField();
		HBox hbox2 = new HBox(20, cid, cidtf);
		cidtf.setPromptText("Enter the Customer ID");

		Label date = labelStyle("Date:");
		DatePicker datetf = new DatePicker();
		HBox hbox3 = new HBox(20, date, datetf);
		datetf.setPromptText("Enter the Date");
		Label am = labelStyle("The Total Amount");
		TextField amtf = new TextField();
		HBox hbox4 = new HBox(20, am, amtf);
		amtf.setPromptText("Enter the Total Amount");
		Label dis = labelStyle("The Total Discount");
		TextField distf = new TextField();
		HBox hbox5 = new HBox(20, dis, distf);
		distf.setPromptText("Enter the Total Discount");
		VBox mainvbox = new VBox(20, hbox1, hbox2, hbox3, hbox4, hbox5);
		mainvbox.setAlignment(Pos.CENTER);
		ImageView image = new ImageView(new Image("file:src/sales.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		back.setOnAction(e -> this.setContent(viewSale()));
		HBox main = new HBox(60, mainvbox, image);
		main.setAlignment(Pos.CENTER);
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.WARNING, "Warning", "Please enter the Sale id", "");
			} else {
				if (salelist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "There is no sale to be updated", "");

				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = salelist.FindByS(num);
					if (node == null) {
						showalert(AlertType.ERROR, "ERROR", "The Sale id does not exist", "");
					} else {
						up = (Sale) node.data;
						idtf.setEditable(false);
						LocalDate d = LocalDate.parse(up.getDate());
						datetf.setValue(d);
						cidtf.setText(String.valueOf(up.getCid()));
						amtf.setText(String.valueOf(up.getTotalamount()));
						distf.setText(String.valueOf(up.getTotaldis()));
					}
				}
			}
		});
		update.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || amtf.getText().trim().isEmpty() || distf.getText().trim().isEmpty()
					|| datetf.getValue() == null || cidtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "Please write all the data", "");
			} else {
				if (salelist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "There is no sale to be updated", "");

				} else {
					int num = Integer.parseInt(cidtf.getText().trim());
					Node node = custlist.FindByID(num);
					if (node == null) {
						showalert(AlertType.ERROR, "ERROR", "The Customer id does not exist", "");
					} else {
						LocalDate d = datetf.getValue();

						String str = (d.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
						if (isAvailable(str)) {
							int sid = Integer.parseInt(idtf.getText().trim());
							double totalam = Double.parseDouble(amtf.getText().trim());
							double totaldis = Double.parseDouble(distf.getText().trim());
							if (updateSaleById(sid, num, str, totalam, totaldis)) {
								Sale s = new Sale(sid, num, str, totalam, totaldis);
								salelist.remove(up);
								salelist.insert(s);
								showalert(AlertType.INFORMATION, "Done", "Update process is Done", "");

							}

						} else {
							showalert(AlertType.WARNING, "Warning", "The Sale date is expired", "");
						}

					}

				}
			}
		});
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	private boolean updateSaleById(int saleId, int newCustomerId, String newDate, double newTotalAmount,
			double newTotalDiscount) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "UPDATE Sale SET CustomerID = ?, Date = ?, Total_Amount = ?, Total_Discount = ? WHERE SaleID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, newCustomerId);
			stmt.setString(2, newDate);
			stmt.setDouble(3, newTotalAmount);
			stmt.setDouble(4, newTotalDiscount);
			stmt.setInt(5, saleId);

			int rowsUpdated = stmt.executeUpdate();
			return rowsUpdated > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public BorderPane SaleItem() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFE4E1;");
		Button delete = new Button("", new ImageView(new Image("file:src/icons8-remove-50.png")));
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		Button view = new Button("", new ImageView(new Image("file:src/icons8-view-50.png")));
		HBox hbox1 = new HBox(30, add, view);
		HBox hbox2 = new HBox(30, delete, back);
		view.setOnAction(e -> this.setContent(viewsaleitem()));
		hbox1.setAlignment(Pos.CENTER);
		hbox2.setAlignment(Pos.CENTER);
		delete.setOnAction(e -> this.setContent(deleteSaleItem()));
		add.setOnAction(e -> this.setContent(addSaleitem()));
		ImageView image = new ImageView(new Image("file:src/procurement.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		VBox labels = new VBox(30, hbox1, hbox2);
		labels.setAlignment(Pos.CENTER);
		HBox main = new HBox(80, labels, image);
		main.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(mainpane));
		pane.setCenter(main);
		return pane;
	}

	public BorderPane addSaleitem() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFE4E1;");
		Button add = new Button("", new ImageView(new Image("file:src/icons8-add-50.png")));
		HBox bottom = new HBox(30, add, back);
		bottom.setAlignment(Pos.CENTER);
		Label id = labelStyle("Sale item ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Item ID");

		HBox hbox1 = new HBox(20, id, idtf);

		Label sid = labelStyle("Sale  ID:");
		TextField sidtf = new TextField();
		sidtf.setPromptText("Enter the Sale ID");

		HBox hbox2 = new HBox(20, sid, sidtf);
		Label pid = labelStyle("Product ID:");
		TextField pidtf = new TextField();
		pidtf.setPromptText("Enter the Product ID");
		HBox hbox3 = new HBox(20, pid, pidtf);
		Label price = labelStyle("Item Price:");
		TextField pricetf = new TextField();
		pricetf.setPromptText("Enter the Item Price");

		HBox hbox4 = new HBox(20, price, pricetf);
		Label q = labelStyle("item Quantity:");
		TextField qtf = new TextField();
		qtf.setPromptText("Enter the Item Quantity");

		HBox hbox5 = new HBox(20, q, qtf);
		Label prof = labelStyle("item Profit:");
		TextField proftf = new TextField();
		proftf.setPromptText("Enter item Profit");

		HBox hbox6 = new HBox(20, prof, proftf);
		Label dis = labelStyle("Item Discount:");
		TextField distf = new TextField();
		distf.setPromptText("Enter item Discount");

		HBox hbox7 = new HBox(20, dis, distf);
		ImageView image = new ImageView(new Image("file:src/shopping-bag.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		VBox labels = new VBox(30, hbox1, hbox2, hbox3, hbox4, hbox5, hbox6, hbox7);
		labels.setAlignment(Pos.CENTER);
		HBox main = new HBox(80, labels, image);
		add.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || qtf.getText().trim().isEmpty() || sidtf.getText().trim().isEmpty()
					|| pidtf.getText().trim().isEmpty() || distf.getText().trim().isEmpty()
					|| proftf.getText().trim().isEmpty() || pricetf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "Please write all the info ", "");
			} else {
				if (itemlist.isEmpty()) {
					if (prlist.isEmpty()) {
						showalert(AlertType.ERROR, "ERROR", "There is no products", "");
					} else {
						if (salelist.isEmpty()) {
							showalert(AlertType.ERROR, "ERROR", "There is no sales ", "");
						} else {
							int num = Integer.parseInt(pidtf.getText().trim());
							Node node1 = prlist.findByP(num);
							if (node1 == null) {
								showalert(AlertType.ERROR, "ERROR", "The Product id does not exist", "");
							} else {
								Product pr = (Product) node1.data;
								int num2 = Integer.parseInt(sidtf.getText().trim());
								Node node2 = salelist.FindByS(num2);
								if (node2 == null) {
									showalert(AlertType.ERROR, "ERROR", "The Sale id does not exit", "");
								} else {
									int itemid = Integer.parseInt(idtf.getText().trim());
									int itemq = Integer.parseInt(qtf.getText().trim());
									double itemdis = Double.parseDouble(distf.getText().trim());

									double itempr = Double.parseDouble(pricetf.getText().trim());
									double itempro = Double.parseDouble(proftf.getText().trim());
									if (itemq <= pr.getQ()) {
										if (insertSaleItem(itemid, num2, num, itempr, itemq, itemdis, itempro)) {
											SaleItem item = new SaleItem(num2, num, itemid, itempr, itemq, itempro,
													itemdis);
											itemlist.insert(item);
											showalert(AlertType.INFORMATION, "Done", "Add process is Done", "");
										}
									} else {
										showalert(AlertType.WARNING, "Waning",
												"The Porudct Quantity should be more than sale items ", "");
									}
								}
							}
						}
					}
				} else {
					if (prlist.isEmpty()) {
						showalert(AlertType.ERROR, "ERROR", "There is no products", "");
					} else {
						if (salelist.isEmpty()) {
							showalert(AlertType.ERROR, "ERROR", "There is no sales ", "");
						} else {
							int n = Integer.parseInt(idtf.getText().trim());
							Node node = itemlist.FindByI(n);
							if (node != null) {
								showalert(AlertType.WARNING, "Warning", "Item is already exist", "");
							} else {
								int num = Integer.parseInt(pidtf.getText().trim());
								Node node1 = prlist.findByP(num);
								if (node1 == null) {
									showalert(AlertType.ERROR, "ERROR", "The Product id does not exist", "");
								} else {
									Product pr = (Product) node1.data;
									int num2 = Integer.parseInt(sidtf.getText().trim());
									Node node2 = salelist.FindByS(num2);
									if (node2 == null) {
										showalert(AlertType.ERROR, "ERROR", "The Sale id does not exit", "");
									} else {
										int itemid = Integer.parseInt(idtf.getText().trim());
										int itemq = Integer.parseInt(qtf.getText().trim());
										double itemdis = Double.parseDouble(distf.getText().trim());

										double itempr = Double.parseDouble(pricetf.getText().trim());
										double itempro = Double.parseDouble(proftf.getText().trim());
										if (itemq <= pr.getQ()) {
											if (insertSaleItem(itemid, num2, num, itempr, itemq, itemdis, itempro)) {
												SaleItem item = new SaleItem(num2, num, itemid, itempr, itemq, itempro,
														itemdis);
												itemlist.insert(item);
												showalert(AlertType.INFORMATION, "Done", "Add process is Done", "");
											}
										} else {
											showalert(AlertType.WARNING, "Waning",
													"The Porudct Quantity should be more than sale items ", "");
										}
									}
								}
							}

						}
					}
				}

			}
		});
		main.setAlignment(Pos.CENTER);
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	public void readSaleItemsFromMysql() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM SaleItem";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int saleItemId = rs.getInt("SaleItemID");
				int saleId = rs.getInt("SaleID");
				int productId = rs.getInt("ProductID");
				double price = rs.getDouble("price");
				int quantity = rs.getInt("Quantity");
				double discount = rs.getDouble("discount");
				double profit = rs.getDouble("profit");

				Node node1 = salelist.FindByS(saleId);
				Node node2 = prlist.findByP(productId);

				if (node1 == null) {
					showalert(AlertType.ERROR, "ERROR", "The Sale ID does not exist", "");
				} else {
					if (node2 == null) {
						showalert(AlertType.ERROR, "ERROR", "The Product ID does not exist", "");
					} else {
						if (quantity <= ((Product) node2.getData()).getQ()) {

							SaleItem saleItem = new SaleItem(saleId, productId, saleItemId, price, quantity, discount,
									profit);
							itemlist.insert(saleItem);
						} else {
							showalert(AlertType.WARNING, "Warning",
									"The Sale Item quantity exceeds product availability", "");
						}
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public BorderPane viewsaleitem() {
		itemlist.print();
		BorderPane pane = new BorderPane();
		Label id = labelStyle("The Sale Item ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Sale Item ");
		HBox hbox = new HBox(20, id, idtf);
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));

		hbox.setAlignment(Pos.CENTER);
		HBox top = new HBox(30, hbox, back, update);
		top.setPadding(new Insets(20));
		update.setOnAction(e -> this.setContent(updateSaleItem()));
		top.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(SaleItem()));
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFE4E1;");
		TableView<SaleItem> table = new TableView<>();
		TableColumn<SaleItem, Integer> c1 = new TableColumn<>("Sale Item ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<SaleItem, Integer> c2 = new TableColumn<>("Sale  ID");
		c2.setCellValueFactory(cellData -> cellData.getValue().getSidP().asObject());
		TableColumn<SaleItem, Integer> c3 = new TableColumn<>("Product  ID");
		c3.setCellValueFactory(cellData -> cellData.getValue().getPidP().asObject());
		TableColumn<SaleItem, Double> c4 = new TableColumn<>("Item Price");
		c4.setCellValueFactory(cellData -> cellData.getValue().getPriceP().asObject());
		TableColumn<SaleItem, Integer> c5 = new TableColumn<>("Item Quantity");
		c5.setCellValueFactory(cellData -> cellData.getValue().getQP().asObject());
		TableColumn<SaleItem, Double> c6 = new TableColumn<>("Item Profit");
		c6.setCellValueFactory(cellData -> cellData.getValue().getProfitP().asObject());
		TableColumn<SaleItem, Double> c7 = new TableColumn<>("Item Discount");
		c7.setCellValueFactory(cellData -> cellData.getValue().getDiscountP().asObject());
		table.getColumns().addAll(c1, c2, c3, c4, c5, c6, c7);
		if (itemlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(itemlist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "Please enter the Item ID", "");
			} else {
				if (itemlist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "There is no Items ", "");

				} else {
					int num = Integer.parseInt(idtf.getText().trim());

					Node node = itemlist.FindByI(num);
					if (node == null) {
						showalert(AlertType.WARNING, "Warning", "Item ID does not exist ", "");

					} else {

						SLL copy = selectSaleItemsBySaleId(num);
						if (copy.isEmpty()) {

						} else {
							table.getItems().clear();
							table.setItems(copy.getList());
						}
					}
				}
			}
		});
		pane.setTop(top);
		pane.setCenter(table);
		back.setOnAction(e -> this.setContent(SaleItem()));
		return pane;
	}

	private boolean insertSaleItem(int saleItemId, int saleId, int productId, double price, int quantity,
			double discount, double profit) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "INSERT INTO SaleItem (SaleItemID, SaleID, ProductID, price, Quantity, discount, profit) VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, saleItemId);
			stmt.setInt(2, saleId);
			stmt.setInt(3, productId);
			stmt.setDouble(4, price);
			stmt.setInt(5, quantity);
			stmt.setDouble(6, discount);
			stmt.setDouble(7, profit);

			int rowsInserted = stmt.executeUpdate();

			return rowsInserted > 0;

		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to add sale item: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane deleteSaleItem() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFE4E1;");
		Label id = labelStyle("The Sale Item ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Sale Item ");
		HBox hbox = new HBox(20, id, idtf);

		hbox.setAlignment(Pos.CENTER);
		HBox top = new HBox(30, hbox, back);

		top.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(SaleItem()));
		TableView<SaleItem> table = new TableView<>();
		TableColumn<SaleItem, Integer> c1 = new TableColumn<>("Sale Item ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<SaleItem, Integer> c2 = new TableColumn<>("Sale  ID");
		c2.setCellValueFactory(cellData -> cellData.getValue().getSidP().asObject());
		TableColumn<SaleItem, Integer> c3 = new TableColumn<>("Product  ID");
		c3.setCellValueFactory(cellData -> cellData.getValue().getPidP().asObject());
		TableColumn<SaleItem, Double> c4 = new TableColumn<>("Item Price");
		c4.setCellValueFactory(cellData -> cellData.getValue().getPriceP().asObject());
		TableColumn<SaleItem, Integer> c5 = new TableColumn<>("Item Quantity");
		c5.setCellValueFactory(cellData -> cellData.getValue().getQP().asObject());
		TableColumn<SaleItem, Double> c6 = new TableColumn<>("Item Profit");
		c6.setCellValueFactory(cellData -> cellData.getValue().getProfitP().asObject());
		TableColumn<SaleItem, Double> c7 = new TableColumn<>("Item Discount");
		c7.setCellValueFactory(cellData -> cellData.getValue().getDiscountP().asObject());
		table.getColumns().addAll(c1, c2, c3, c4, c5, c6, c7);
		if (itemlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(itemlist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "Error", "Please enter the Sale Item ID", "");
			} else {
				if (itemlist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning ", "There is no items to be deleted ", "");
				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = itemlist.FindByI(num);
					if (node == null) {
						showalert(AlertType.ERROR, "Error", "Item ID does not exist", "");

					} else {
						SaleItem s = (SaleItem) node.data;
						if (deleteSaleItem(num)) {
							itemlist.remove(s);
							showalert(AlertType.INFORMATION, "Done", "Delete process is Done", "");
							if (itemlist.isEmpty()) {

							} else {
								table.getItems().clear();
								table.setItems(itemlist.getList());
							}
						}
					}
				}
			}
		});
		pane.setTop(top);
		pane.setCenter(table);
		return pane;
	}

	private boolean deleteSaleItem(int saleItemId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String deleteSaleItemQuery = "DELETE FROM SaleItem WHERE SaleItemID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement deleteSaleItemStmt = conn.prepareStatement(deleteSaleItemQuery)) {

			deleteSaleItemStmt.setInt(1, saleItemId);
			int rowsDeleted = deleteSaleItemStmt.executeUpdate();

			if (rowsDeleted > 0) {
				return true;
			} else {
				showalert(AlertType.WARNING, "Warning", "No sale item found with the given ID.", "");
			}
		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Error", "Failed to delete sale item: " + e.getMessage(), "");
		}
		return false;
	}

	public BorderPane updateSaleItem() {
		BorderPane pane = new BorderPane();
		pane.setPadding(new Insets(50));
		pane.setStyle("-fx-background-color: #FFE4E1;");
		Button update = new Button("", new ImageView(new Image("file:src/icons8-update-50.png")));

		HBox bottom = new HBox(30, back, update);

		bottom.setAlignment(Pos.CENTER);
		back.setOnAction(e -> this.setContent(viewsaleitem()));
		Label id = labelStyle("Sale item ID:");
		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Item ID");

		HBox hbox1 = new HBox(20, id, idtf);

		Label sid = labelStyle("Sale  ID:");
		TextField sidtf = new TextField();
		sidtf.setPromptText("Enter the Sale ID");

		HBox hbox2 = new HBox(20, sid, sidtf);
		Label pid = labelStyle("Product ID:");
		TextField pidtf = new TextField();
		pidtf.setPromptText("Enter the Product ID");
		HBox hbox3 = new HBox(20, pid, pidtf);
		Label price = labelStyle("Item Price:");
		TextField pricetf = new TextField();
		pricetf.setPromptText("Enter the Item Price");

		HBox hbox4 = new HBox(20, price, pricetf);
		Label q = labelStyle("item Quantity:");
		TextField qtf = new TextField();
		qtf.setPromptText("Enter the Item Quantity");

		HBox hbox5 = new HBox(20, q, qtf);
		Label prof = labelStyle("item Profit:");
		TextField proftf = new TextField();
		proftf.setPromptText("Enter item Profit");

		HBox hbox6 = new HBox(20, prof, proftf);
		Label dis = labelStyle("Item Discount:");
		TextField distf = new TextField();
		distf.setPromptText("Enter item Discount");

		HBox hbox7 = new HBox(20, dis, distf);
		ImageView image = new ImageView(new Image("file:src/shopping-sale.png"));
		image.setFitHeight(300);
		image.setFitWidth(300);
		VBox labels = new VBox(30, hbox1, hbox2, hbox3, hbox4, hbox5, hbox6, hbox7);
		labels.setAlignment(Pos.CENTER);
		HBox main = new HBox(80, labels, image);
		main.setAlignment(Pos.CENTER);
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "PLease enter the sale item ID", "");
			} else {
				if (itemlist.isEmpty()) {
					showalert(AlertType.WARNING, "Warning", "There is no items to be updated", "");
				} else {
					int num = Integer.parseInt(idtf.getText().trim());
					Node node = itemlist.FindByI(num);
					if (node == null) {
						showalert(AlertType.ERROR, "ERROR", "The Item ID does not exist", "");

					} else {
						upditem = (SaleItem) node.data;
						idtf.setEditable(false);
						qtf.setText(String.valueOf(upditem.getQ()));
						distf.setText(String.valueOf(upditem.getDiscount()));
						pricetf.setText(String.valueOf(upditem.getPrice()));
						pidtf.setText(String.valueOf(upditem.getPid()));
						sidtf.setText(String.valueOf(upditem.getSid()));
						proftf.setText(String.valueOf(upditem.getProfit()));

					}
				}
			}
		});
		update.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty() || pricetf.getText().trim().isEmpty()
					|| pricetf.getText().trim().isEmpty() || qtf.getText().trim().isEmpty()
					|| pidtf.getText().trim().isEmpty() || sidtf.getText().trim().isEmpty()
					|| proftf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "Error", "PLease write all the data", "");
			} else {
				int num1 = Integer.parseInt(pidtf.getText().trim());
				Node node1 = prlist.findByP(num1);
				if (node1 == null) {
					showalert(AlertType.WARNING, "Warning", "The Product ID does not exist", "");

				} else {
					int num2 = Integer.parseInt(sidtf.getText().trim());
					Node node2 = salelist.FindByS(num2);
					if (node2 == null) {
						showalert(AlertType.WARNING, "Warning", "The Sale ID does not exist", "");

					} else {
						Product pr = (Product) node1.data;
						int itemq = Integer.parseInt(qtf.getText().trim());
						if (pr.getQ() >= itemq) {
							int itemid = Integer.parseInt(idtf.getText().trim());
							double itemdis = Double.parseDouble(distf.getText().trim());

							double itempr = Double.parseDouble(pricetf.getText().trim());
							double itempro = Double.parseDouble(proftf.getText().trim());
							if (updateSaleItemById(itemid, num2, num1, itempr, itemq, itemdis, itempro)) {
								SaleItem item = new SaleItem(num2, num1, itemid, itempr, itemq, itempro, itemdis);
								itemlist.remove(upditem);
								itemlist.insert(item);
								showalert(AlertType.INFORMATION, "Done", " Update Process is Done", "");
							}
						} else {
							showalert(AlertType.WARNING, "Warning",
									"The Product Quantity Should be more than sale item quantity ", "");

						}
					}
				}

			}
		});
		pane.setCenter(main);
		pane.setBottom(bottom);
		return pane;
	}

	private boolean updateSaleItemById(int saleItemId, int newSaleId, int newProductId, double newPrice,
			int newQuantity, double newDiscount, double newProfit) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "UPDATE SaleItem SET SaleID = ?, ProductID = ?, price = ?, Quantity = ?, discount = ?, profit = ? "
				+ "WHERE SaleItemID = ?";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, newSaleId);
			stmt.setInt(2, newProductId);
			stmt.setDouble(3, newPrice);
			stmt.setInt(4, newQuantity);
			stmt.setDouble(5, newDiscount);
			stmt.setDouble(6, newProfit);
			stmt.setInt(7, saleItemId);

			int rowsUpdated = stmt.executeUpdate();
			return rowsUpdated > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public SLL selectSaleItemsBySaleId(int saleId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM SaleItem WHERE SaleID = ?";

		SLL saleItemsList = new SLL();

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, saleId);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					int saleItemId = rs.getInt("SaleItemID");
					int productId = rs.getInt("ProductID");
					double price = rs.getDouble("price");
					int quantity = rs.getInt("Quantity");
					double discount = rs.getDouble("discount");
					double profit = rs.getDouble("profit");

					SaleItem saleItem = new SaleItem(saleId, productId, saleItemId, price, quantity, discount, profit);
					saleItemsList.insert(saleItem);
				}
			}

			return saleItemsList;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
	}

	public BorderPane viewProductoffer() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");

		pane.setPadding(new Insets(50));
		Label id = labelStyle("Offer ID:");

		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Offer ID");
		HBox hbox = new HBox(20, id, idtf);
		HBox top = new HBox(30, hbox, back);
		top.setPadding(new Insets(20));
		back.setOnAction(e -> this.setContent(viewProduct()));
		top.setAlignment(Pos.CENTER);
		TableView<ProductOffer> table = new TableView<>();
		TableColumn<ProductOffer, Integer> c1 = new TableColumn<>("Offer ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<ProductOffer, Integer> c3 = new TableColumn<>("Product ID");
		c3.setCellValueFactory(cellData -> cellData.getValue().getPidP().asObject());
		TableColumn<ProductOffer, Double> c4 = new TableColumn<>("Offer Discount ");
		c4.setCellValueFactory(cellData -> cellData.getValue().getDisP().asObject());
		TableColumn<ProductOffer, String> c5 = new TableColumn<>("start Date");
		c5.setCellValueFactory(cellData -> cellData.getValue().getStartP());
		TableColumn<ProductOffer, String> c6 = new TableColumn<>("End Date ");
		c6.setCellValueFactory(cellData -> cellData.getValue().getEndP());
		table.getColumns().addAll(c1, c3, c4, c5, c6);
		if (pofferlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(pofferlist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "Please enter the Offer ID", "");
			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = pofferlist.findByO(num);
				if (node == null) {
					showalert(AlertType.WARNING, "Warning", "the offer id does not exist", "");

				} else {
					SLL copy = selectProductOffersByProductId(num);
					if (copy.isEmpty()) {

					} else {
						table.getItems().clear();
						table.setItems(copy.getList());
					}
				}
			}
		});
		c1.setPrefWidth(200);
		c3.setPrefWidth(200);
		c4.setPrefWidth(200);
		c5.setPrefWidth(200);
		c6.setPrefWidth(200);

		pane.setTop(top);
		pane.setCenter(table);

		return pane;
	}

	public BorderPane viewCategoryOffer() {
		BorderPane pane = new BorderPane();
		pane.setStyle("-fx-background-color: #D2B48C;");

		pane.setPadding(new Insets(50));
		Label id = labelStyle("Offer ID:");

		TextField idtf = new TextField();
		idtf.setPromptText("Enter the Product ID");
		HBox hbox = new HBox(20, id, idtf);
		HBox top = new HBox(30, hbox, back);
		top.setPadding(new Insets(20));
		back.setOnAction(e -> this.setContent(viewProduct()));
		top.setAlignment(Pos.CENTER);
		TableView<CategoryOffer> table = new TableView<>();
		TableColumn<CategoryOffer, Integer> c1 = new TableColumn<>("Offer ID");
		c1.setCellValueFactory(cellData -> cellData.getValue().getIdP().asObject());
		TableColumn<CategoryOffer, Integer> c3 = new TableColumn<>("Catogery ID");
		c3.setCellValueFactory(cellData -> cellData.getValue().getCidP().asObject());
		TableColumn<CategoryOffer, Double> c4 = new TableColumn<>("Offer Discount ");
		c4.setCellValueFactory(cellData -> cellData.getValue().getDisP().asObject());
		TableColumn<CategoryOffer, String> c5 = new TableColumn<>("start Date");
		c5.setCellValueFactory(cellData -> cellData.getValue().getSdateP());
		TableColumn<CategoryOffer, String> c6 = new TableColumn<>("End Date ");
		c6.setCellValueFactory(cellData -> cellData.getValue().getEdateP());
		table.getColumns().addAll(c1, c3, c4, c5, c6);
		if (cofferlist.isEmpty()) {

		} else {
			table.getItems().clear();
			table.setItems(cofferlist.getList());
		}
		idtf.setOnAction(e -> {
			if (idtf.getText().trim().isEmpty()) {
				showalert(AlertType.ERROR, "ERROR", "Please enter the Offer ID", "");
			} else {
				int num = Integer.parseInt(idtf.getText().trim());
				Node node = cofferlist.findByCO(num);
				if (node == null) {
					showalert(AlertType.WARNING, "Warning", "the offer id does not exist", "");

				} else {
					SLL copy = selectCategoryOffersByCategoryId(num);
					if (copy.isEmpty()) {

					} else {
						table.getItems().clear();
						table.setItems(copy.getList());
					}
				}
			}
		});
		c1.setPrefWidth(200);
		c3.setPrefWidth(200);
		c4.setPrefWidth(200);
		c5.setPrefWidth(200);
		c6.setPrefWidth(200);

		pane.setTop(top);
		pane.setCenter(table);

		return pane;
	}

	public void readFromProductOffer() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM ProductOffer";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int originId = rs.getInt("OriginID");
				int productId = rs.getInt("ProductID");
				double discount = rs.getDouble("discount");
				String startDate = rs.getString("start_date");
				String endDate = rs.getString("end_date");
				System.out.println("the paramters is" + originId + "," + productId + "," + discount + "," + startDate
						+ "," + endDate);
				ProductOffer p = new ProductOffer(originId, productId, discount, startDate, endDate);
				pofferlist.insert(p);

				System.out.println("The product offer is");
				System.out.println(p.toString());
			}

		} catch (Exception e) {
			showalert(AlertType.ERROR, "Exception", e.getMessage(), "");
		}
	}

	public SLL selectProductOffersByProductId(int productId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM ProductOffer WHERE ProductID = ?";

		SLL productOffersList = new SLL();

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, productId);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					int originId = rs.getInt("OriginID");
					double discount = rs.getDouble("discount");
					String startDate = rs.getDate("start_date").toString();
					String endDate = rs.getDate("end_date").toString();

					ProductOffer productOffer = new ProductOffer(originId, productId, discount, startDate, endDate);
					productOffersList.insert(productOffer);
				}
			}

			return productOffersList;

		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Exception ", e.getMessage(), "");
		}

		return null;
	}

	public SLL selectCategoryOffersByCategoryId(int catId) {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM CategoryOffer WHERE OriginID = ?";

		SLL categoryOffersList = new SLL();

		try (Connection conn = DriverManager.getConnection(url, user, password);
				PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setInt(1, catId);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					int originId = rs.getInt("OriginID");
					double discount = rs.getDouble("discount");
					String startDate = rs.getDate("start_date").toString();
					String endDate = rs.getDate("end_date").toString();

					CategoryOffer categoryOffer = new CategoryOffer(originId, catId, discount, startDate, endDate);
					categoryOffersList.insert(categoryOffer);
				}
			}

			return categoryOffersList;

		} catch (SQLException e) {
			showalert(AlertType.ERROR, "Exception", e.getMessage(), "");
		}

		return null;
	}

	public void readFromCategoryOffer() {
		String url = "jdbc:mysql://localhost:3306/salesmanagementsystem?useSSL=false";
		String user = "root";
		String password = "1234";

		String query = "SELECT * FROM CategoryOffer";

		try (Connection conn = DriverManager.getConnection(url, user, password);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {

			while (rs.next()) {
				int originId = rs.getInt("OriginID");
				int catId = rs.getInt("CatID");
				double discount = rs.getDouble("discount");
				String startDate = rs.getString("start_date");
				String endDate = rs.getString("end_date");

				CategoryOffer categoryOffer = new CategoryOffer(originId, catId, discount, startDate, endDate);
				cofferlist.insert(categoryOffer);

			}

		} catch (Exception e) {
			showalert(AlertType.ERROR, "Exception", e.getMessage(), "");
		}
	}

}
