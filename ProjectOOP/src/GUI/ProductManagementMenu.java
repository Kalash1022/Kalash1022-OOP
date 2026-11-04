package GUI;

import javafx.event.ActionEvent;
import order.*;
import product.*;

import java.time.LocalDate;

import GUI.Menu;
import customer.*;

import javafx.application.*;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.beans.property.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.Image; // Import Image
import javafx.scene.image.ImageView; // Import ImageView
import javafx.scene.layout.*;
import javafx.stage.*;



public class ProductManagementMenu {
	public static Scene menu(Stage stage,String position) {


		//khai bao nut back
		Button back= StyledComponent.createBackButton();
		back.setLayoutX(0);
		back.setLayoutY(600);


		//che do tim kiem-----------------------------------------------------------------------
		ComboBox<String> searchSelect= new ComboBox<>();
		searchSelect.getItems().addAll("ID", "Product name", "Cost");
		searchSelect.setMaxWidth(100);
		searchSelect.setValue("ID");
		//thanh tim kiem
		TextField searchBar=new TextField();
		searchBar.setPromptText("Search products");
		searchBar.setStyle("-fx-background-radius: 6px");
		searchBar.setMaxWidth(200);
		// them thanh phan search vao searchPane
		
		Button searchBtn=  StyledComponent.createSearchButton();
		Button resetBtn = StyledComponent.createResetButton();
		HBox searchPane = new HBox(10,searchSelect,searchBar,searchBtn,resetBtn);
		searchPane.setAlignment(Pos.CENTER_LEFT);
		searchPane.setPadding(new Insets(10));




		//cac thanh phan ben duoi productTable
		//----------------------------------------------------

		//Pane hai ben left va right
		FlowPane leftPane = new FlowPane();
		leftPane.setPrefWidth(430);
		leftPane.setPrefHeight(300);
		//leftPane.setSpacing(20);
		leftPane.setHgap(20);
		leftPane.setPadding(new Insets(10,0,0,70));//Insets(top,right,bottom,left)
		


		//tao cac nut
		//Button addButton= new Button("Add product");
		Button addButton =  StyledComponent.createAddButton("Add Product");
		Button removeButton =  StyledComponent.createRemoveButton("Remove");

		TextField removeBar= new TextField();
		removeBar.setPromptText("Remove by ID");
		removeBar.setPrefWidth(200);
		BooleanProperty isRemoveBarVisible = new SimpleBooleanProperty(false);
		

		// ComboBox chọn loại sản phẩm
		ComboBox<String> productTypeBox = new ComboBox<>();
		productTypeBox.getItems().addAll("Book", "Stationary", "Toy");
		productTypeBox.setPromptText("Book");
		productTypeBox.setPrefWidth(200);

		// Các field cho form thêm sản phẩm
		TextField nameField = new TextField();
		nameField.setPromptText("Product name");
		TextField purchasePriceField = new TextField();
		purchasePriceField.setPromptText("Purchase price");
		TextField sellPriceField = new TextField();
		sellPriceField.setPromptText("Sell price");
		Button confirmAddButton = StyledComponent.createPrimaryButton("Comfirm", 90, 20);

		// TextField bổ sung cho từng loại sản phẩm
		TextField authorField = new TextField();
		authorField.setPromptText("Author");

		TextField publishDateField = new TextField();
		publishDateField.setPromptText("Publish Date (YYYY-MM-DD)"); // Thêm gợi ý định dạng

		TextField bookCategoryField = new TextField();
		bookCategoryField.setPromptText("Category");

		TextField brandField = new TextField();
		brandField.setPromptText("Brand");

		TextField suitableAgeField = new TextField();
		suitableAgeField.setPromptText("Suitable Age");

		TextField stationaryCategoryField = new TextField();
		stationaryCategoryField.setPromptText("Category");

		TextField quantityField = new TextField();
		quantityField.setPromptText("Quantity");

		// Gộp tất cả vào form
		VBox addProductForm = new VBox(5);
		addProductForm.getChildren().addAll(
				productTypeBox,
				nameField,
				purchasePriceField,
				sellPriceField,
				authorField, publishDateField, bookCategoryField, // mặc định là Book
				quantityField,
				confirmAddButton
		);
		addProductForm.setPadding(new Insets(10, 0, 0, 0));
		addProductForm.setVisible(false);

		// Thay thế Label 'info' bằng VBox chứa Label và ImageView
		
		VBox productDetailsDisplay = new VBox(10); // Khoảng cách giữa các thành phần
		Label productInfoLabel = new Label("Thông tin chi tiết sản phẩm");
		productInfoLabel.setWrapText(true); // Cho phép xuống dòng nếu thông tin dài
		ImageView productImageView = new ImageView();
		productImageView.setFitWidth(200);  // Đặt chiều rộng cố định
		productImageView.setPreserveRatio(true); // Giữ tỷ lệ khung hình
		productDetailsDisplay.getChildren().addAll(productInfoLabel, productImageView);


		ScrollPane scroll= new ScrollPane();
		scroll.setFitToWidth(true); // Đặt thành true để Label có thể xuống dòng
		scroll.setPannable(true);
		scroll.setPrefViewportHeight(300);
		scroll.setPrefViewportWidth(450);


		//them cac thanh phan vao scroll, leftPane, rightPane
		VBox rightPane = new VBox(10);
		rightPane.setPadding(new Insets(10,0,0,0));
		
		Label detailTitle = new Label("Product Details");
        detailTitle.setStyle("-fx-font-size: 15px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");
		scroll.setContent(productDetailsDisplay); // Gán VBox chứa Label và ImageView vào ScrollPane
		leftPane.getChildren().addAll(addButton,removeButton,addProductForm);
		rightPane.getChildren().addAll(detailTitle,scroll);
		FlowPane fPane = new FlowPane(leftPane,rightPane);

		//chinh sua sau khi them
		//info.setStyle("-fx-border-color: black; -fx-border-width: 2px;");


		//productTable-----------------------------------------
		TableView<Product> productTable= new TableView<>();
		productTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		productTable.setMaxHeight(350);

		//cot
		TableColumn<Product,Integer> idCol= new TableColumn("ID");
		idCol.setCellValueFactory(cellData-> new SimpleIntegerProperty(cellData.getValue().getID()).asObject());
		TableColumn<Product,String> nameCol= new TableColumn("Product name");
		nameCol.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().getName()));
		nameCol.setPrefWidth(250);

		TableColumn<Product,Double> sellPriceCol= new TableColumn("Sell price");
		sellPriceCol.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getSellPrice()).asObject());
		sellPriceCol.setPrefWidth(150);
		TableColumn<Product,Double> purchasePriceCol= new TableColumn("Purchase price");
		purchasePriceCol.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getPurchasePrice()).asObject());
		purchasePriceCol.setPrefWidth(150);



		// Cột Hành động với nút
		TableColumn<Product, Void> actionCol = new TableColumn<>("");
		actionCol.setCellFactory(col -> new TableCell<Product, Void>() {
			private final Button btn = StyledComponent.createSeeButton();

			{
				btn.setOnAction(e -> {
					Product product = getTableView().getItems().get(getIndex());
					// Cập nhật Label thông tin
					productInfoLabel.setText(product.display());

					// Cập nhật ImageView
					Image imageToDisplay = product.getShape(); // Lấy hình ảnh từ Product
					if (imageToDisplay != null) {
						productImageView.setImage(imageToDisplay);
					} else {
						// Nếu getShape() trả về null (có thể không mong muốn nếu đã có default image)
						// Hoặc bạn muốn hiển thị một placeholder rõ ràng hơn
						productImageView.setImage(null); // Xóa hình ảnh cũ nếu có
						System.err.println("Không có hình ảnh để hiển thị cho sản phẩm: " + product.getName());
					}
				});
			}

			@Override
			protected void updateItem(Void item, boolean empty) {
				super.updateItem(item, empty);
				if (empty) {
					setGraphic(null);

				} else {
					setGraphic(btn);
				}
			}
		});

		//them cac cot vao bang
		productTable.getColumns().addAll(idCol,nameCol,sellPriceCol,purchasePriceCol,actionCol);

		//khoi tao va them thong tin vao bang
		//ProductManagement productManagement= new ProductManagement();
		ObservableList<Product> productInTable = FXCollections.observableArrayList(ProductManagement.getProducts().values());
		productTable.setItems(productInTable);





		//tao root va them vao scene--------------------------------------------------------
		VBox root=new VBox(searchPane,productTable,fPane,back);
		Scene scene= new Scene(root,900,710);
		stage.setResizable(false);

		//-----------------------------------------------------------------------------action
		//lap trinh chuc nang cho cac nut cac thanh bar
		searchBar.setOnAction(e -> ProductManagement.performSearch(searchSelect,searchBar,productTable));
		searchBtn.setOnAction(e -> ProductManagement.performSearch(searchSelect,searchBar,productTable));
		
		resetBtn.setOnAction(e -> {
			ObservableList<Product> updatedProductInTable = FXCollections.observableArrayList(ProductManagement.getProducts().values());// làm thế này để lỡ danh sách chính bị cập nhật
			productTable.setItems(updatedProductInTable);
			productTable.refresh();
			searchBar.clear();
			productInfoLabel.setText("Thông tin chi tiết sản phẩm"); // Reset thông tin chi tiết
			productImageView.setImage(null); // Xóa ảnh khi reset
		});
		removeButton.setOnAction(e -> {
			// Ẩn form thêm sản phẩm nếu đang hiển thị
			addProductForm.setVisible(false);
			nameField.clear();
			purchasePriceField.clear();
			sellPriceField.clear();

			if (!isRemoveBarVisible.get()) {
				// Chèn removeBar ngay sau removeButton (vị trí 2)
				leftPane.getChildren().add(2, removeBar);
				leftPane.setMargin(removeBar, new Insets(10, 0, 0, 0)); // top, right, bottom, left
				isRemoveBarVisible.set(true);
			}
		});

		// xử lý nút Add Product
		addButton.setOnAction(e -> {
			if (isRemoveBarVisible.get()) {
				leftPane.getChildren().remove(removeBar);
				isRemoveBarVisible.set(false);
			}
			addProductForm.setVisible(!addProductForm.isVisible());
		});
		//----------------- xu ly add theo loại product
		productTypeBox.setOnAction(e -> {
			String selected = productTypeBox.getValue();
			if (selected == null) selected = "Book"; // Đảm bảo có giá trị mặc định

			// Xóa tất cả các trường cụ thể và quantity/confirm để thêm lại đúng thứ tự
			addProductForm.getChildren().removeAll(
					authorField, publishDateField, bookCategoryField,
					brandField, suitableAgeField, stationaryCategoryField,
					quantityField, confirmAddButton
			);

			// Xóa dữ liệu cũ trong các trường khi chuyển loại sản phẩm
			authorField.clear(); publishDateField.clear(); bookCategoryField.clear();
			brandField.clear(); suitableAgeField.clear(); stationaryCategoryField.clear();


			switch (selected) {
				case "Book":
					addProductForm.getChildren().addAll(
							authorField, publishDateField, bookCategoryField
					);
					break;
				case "Toy":
					addProductForm.getChildren().addAll(
							brandField, suitableAgeField
					);
					break;
				case "Stationary":
					addProductForm.getChildren().addAll(
							brandField, stationaryCategoryField
					);
					break;
			}

			// Luôn thêm quantity + confirm cuối cùng
			addProductForm.getChildren().addAll(quantityField, confirmAddButton);
		});


		// -----------------khi an confirm add san pham
		confirmAddButton.setOnAction(e -> {
			try {
				String name = nameField.getText().trim();
				double sell = Double.parseDouble(sellPriceField.getText().trim());
				double purchase = Double.parseDouble(purchasePriceField.getText().trim());
				String type = productTypeBox.getValue();
				int addQuantity = Integer.parseInt(quantityField.getText().trim());

				if(type==null) type="Book"; // Đảm bảo có giá trị mặc định nếu người dùng không chọn

				Product newProduct = null;
				for(int i=0;i<addQuantity;i++) {
					switch (type) {
						case "Book":
							String author = authorField.getText().trim();
							// Cần xử lý lỗi nếu định dạng ngày tháng sai
							LocalDate pubDate = LocalDate.parse(publishDateField.getText().trim());
							String category = bookCategoryField.getText().trim();

							newProduct = new Book(name, purchase, sell, author, pubDate, category); // Đảm bảo thứ tự purchase, sell
							break;
						case "Toy":
							String toyBrand = brandField.getText().trim();
							int age = Integer.parseInt(suitableAgeField.getText().trim());
							newProduct = new Toy(name, purchase, sell, toyBrand, age); // Đảm bảo thứ tự purchase, sell
							break;
						case "Stationary":
							String statBrand = brandField.getText().trim();
							String statCategory = stationaryCategoryField.getText().trim();
							newProduct = new Stationary(name, purchase, sell, statBrand, statCategory); // Đảm bảo thứ tự purchase, sell
							break;
					}

					if (newProduct != null) {
						// Cố gắng tải hình ảnh cho sản phẩm mới
						Image specificImage = ProductManagement.loadProductImage(newProduct.getName()); // Gọi lại loadProductImage
						if (specificImage != null) {
							newProduct.setShape(specificImage);
						}
						// Nếu specificImage là null, getShape() của Product sẽ cung cấp hình ảnh mặc định.

						ProductManagement.addProduct(newProduct);

					}
				}
				// Cập nhật bảng sau khi thêm tất cả các sản phẩm
				productInTable.setAll(ProductManagement.getProducts().values());
				productTable.refresh();

				// Reset form
				nameField.clear(); purchasePriceField.clear(); sellPriceField.clear();
				authorField.clear(); publishDateField.clear(); bookCategoryField.clear();
				brandField.clear(); suitableAgeField.clear(); stationaryCategoryField.clear();
				quantityField.clear();
				productTypeBox.setValue("Book"); // Reset ComboBox về mặc định
				productTypeBox.fireEvent(new ActionEvent()); // Kích hoạt sự kiện để reset các trường con

			} catch (NumberFormatException ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Lỗi nhập liệu");
				alert.setHeaderText(null);
				alert.setContentText("Vui lòng nhập giá trị số hợp lệ cho giá và số lượng.");
				alert.showAndWait();
			} catch (java.time.format.DateTimeParseException ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Lỗi nhập liệu");
				alert.setHeaderText(null);
				alert.setContentText("Vui lòng nhập ngày xuất bản theo định dạng YYYY-MM-DD.");
				alert.showAndWait();
			} catch (Exception ex) {
				Alert alert = new Alert(Alert.AlertType.ERROR);
				alert.setTitle("Lỗi");
				alert.setHeaderText(null);
				alert.setContentText("Đã xảy ra lỗi khi thêm sản phẩm: " + ex.getMessage());
				ex.printStackTrace();
				alert.showAndWait();
			}
		});




		// Khi người dùng nhấn Enter trong removeBar
		removeBar.setOnAction(e -> {
			String input = removeBar.getText().trim();

			// Nếu không phải số nguyên dương → bỏ qua
			if (!input.matches("\\d+")) {
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setTitle("Thông báo");
				alert.setHeaderText(null);
				alert.setContentText("ID sản phẩm phải là một số nguyên dương.");
				alert.showAndWait();
				return;
			}

			int id = Integer.parseInt(input);
			if (ProductManagement.removeProduct(id)) { // removeProduct đã trả về boolean
				// Cập nhật lại bảng
				ObservableList<Product> updatedList = FXCollections.observableArrayList(ProductManagement.getProducts().values());
				productTable.setItems(updatedList);
				productTable.refresh();
				removeBar.clear();
				productInfoLabel.setText("Thông tin chi tiết sản phẩm"); // Reset thông tin chi tiết
				productImageView.setImage(null); // Xóa ảnh khi xóa sản phẩm
			} else {
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setTitle("Thông báo");
				alert.setHeaderText(null);
				alert.setContentText("Không tìm thấy sản phẩm với ID: " + id);
				alert.showAndWait();
			}
		});
		



		//nut back
		back.setOnAction(e->{
			if(position.equalsIgnoreCase("manager"))
				stage.setScene(Menu.managerMenu(stage));
			else if(position.equalsIgnoreCase("employee"))
				stage.setScene(Menu.employeeMenu(stage));
		});


		stage.setResizable(false);
		return scene;
	}
	


}