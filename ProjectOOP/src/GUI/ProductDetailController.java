package GUI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import product.Book;
import product.Product;
import product.Stationary;
import product.Toy;

public class ProductDetailController {

    @FXML
    private ImageView imgProduct;

    @FXML
    private Label lblName;

    @FXML
    private Label lblPrice;

    @FXML
    private Label lblDescription;

    private Stage stage;

    @FXML
    private Label lblExtra1;  // Dùng cho thông tin chi tiết (ví dụ: tác giả, thương hiệu...)
    @FXML
    private Label lblExtra2;  // Dùng cho thông tin chi tiết bổ sung (ví dụ: ngày xuất bản, thể loại...)
    @FXML
    private Label lblExtra3;  // Có thể để trống nếu không dùng

    public void setProduct(Product product) {
        imgProduct.setImage(product.getShape());
        lblName.setText(product.getName());
        lblPrice.setText(product.getSellPrice() + " $");
        if (product instanceof Book) {
            Book book = (Book) product;
            lblExtra1.setText("Tác giả: " + book.getAuthor());
            lblExtra2.setText("Ngày xuất bản: " + book.getPublishDate());
            lblExtra3.setText("Thể loại: " + book.getCategory());
        } else if (product instanceof Stationary) {
            Stationary st = (Stationary) product;
            lblExtra1.setText("Thương hiệu: " + st.getBrand());
            lblExtra2.setText("Thể loại: " + st.getCategory());
            lblExtra3.setText("");
        } else if (product instanceof Toy) {
            Toy toy = (Toy) product;
            lblExtra1.setText("Thương hiệu: " + toy.getBrand());
            lblExtra2.setText("Độ tuổi phù hợp: " + toy.getSuitableAge() + " tuổi");
            lblExtra3.setText("");
        } else {
            lblExtra1.setText("");
            lblExtra2.setText("");
            lblExtra3.setText("");
        }
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    @FXML
    void onCloseClicked() {
        if (stage != null) stage.close();
    }
}
