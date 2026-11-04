package product;

import java.util.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.*;

public class ProductManagement {
	private static Map<Integer, Product> products = new LinkedHashMap<>();
	private static LinkedHashMap<String, ArrayList<Product>> productsByTitle = new LinkedHashMap<>();

	public static void createSampleData() {
		System.out.println("HashMap (trong createSampleData): " + products.hashCode());
		if (ProductManagement.getProducts().isEmpty()) {
			System.out.println("Bắt đầu tạo dữ liệu mẫu");
			Product.setNbID(0); // Bắt đầu ID từ 1 (do constructor của Product sẽ tăng trước)

			List<Product> sampleProducts = ProductData.getSampleProducts();
			if (sampleProducts == null || sampleProducts.isEmpty()) {
	            System.out.println("sampleProducts null hoặc rỗng");
	        }
			for (Product p : sampleProducts) {
				
				// Gán hình ảnh cho sản phẩm dựa trên tên
				Image specificImage = loadProductImage(p.getName());
				// Nếu specificImage là null, Product.getShape() sẽ tự động cung cấp hình ảnh mặc định.
				if (specificImage != null) {
					p.setShape(specificImage);
				}
				ProductManagement.addProduct(p);
				
			}
			System.out.println("Số sản phẩm sau khi thêm: " + products.size());
			
		}
	}
	public static Image loadProductImage(String productName) {
		String imagePath = null;
		// Logic xác định đường dẫn hình ảnh dựa trên tên sản phẩm
		switch (productName) {
			// Sách (Book)
			case "Cây cam ngọt của tôi":
				imagePath = "/product_image/cay_cam_ngot_cua_toi.jpg";
				break;
			case "Chuyện con mèo dạy hải âu bay":
				imagePath = "/product_image/chuyen_con_meo_day_hai_au_bay.jpg";
				break;
			case "Đắc nhân tâm":
				imagePath = "/product_image/dac_nhan_tam.jpg";
				break;
			case "Làm bạn với bầu trời":
				imagePath = "/product_image/lam_ban_voi_bau_troi.jpg";
				break;

			// Đồ chơi (Toy)

			case "Con quay trò chơi":
				imagePath = "/product_image/con_quay_tro_choi.jpg";
				break;
			case "Ô tô đồ chơi":
				imagePath = "/product_image/o_to_do_choi.jpg";
				break;
			case "Xe đồ chơi trẻ em":
				imagePath = "/product_image/xe_do_choi_tre_em.jpg";
				break;

			// Văn phòng phẩm (Stationary)
			case "Bút bi Thiên Long":
				imagePath = "/product_image/but_bi_thien_long.jpg";
				break;
			case "Bút chì bấm":
				imagePath = "/product_image/but_chi_bam.jpg";
				break;
			case "Dao rọc giấy":
				imagePath = "/product_image/dao_roc_giay.jpg";
				break;
			case "Băng keo 2 mặt":
				imagePath = "/product_image/bang_keo_2_mat.jpg";
				break;

			default:
				// Nếu tên sản phẩm không khớp với bất kỳ trường hợp nào, trả về null
				// để Product.getShape() tự xử lý hình ảnh mặc định.
				return null;
		}

		try {
			java.net.URL imageUrl = ProductManagement.class.getResource(imagePath);
			if (imageUrl == null) {
				System.err.println("Lỗi: Không tìm thấy tài nguyên hình ảnh tại: " + imagePath);
				return null; // Trả về null nếu không tìm thấy URL
			} else {
				return new Image(imageUrl.toExternalForm()); // Tải hình ảnh từ URL
			}
		} catch (Exception e) {
			System.err.println("Ngoại lệ khi tải hình ảnh từ " + imagePath + ": " + e.getMessage());
			return null; // Trả về null nếu có bất kỳ ngoại lệ nào trong quá trình tải
		}
	}

    public static void performSearch(ComboBox<String> searchType, TextField searchBar, TableView<Product> table) {
        String keyword = searchBar.getText().trim().toLowerCase();
        ObservableList<Product> filtered = FXCollections.observableArrayList();

        for (Product product : ProductManagement.getProducts().values()) {
            boolean match = switch (searchType.getValue()) {
                case "ID" -> String.valueOf(product.getID()).equalsIgnoreCase(keyword);
                case "Product name" -> product.getName().trim().toLowerCase().contains(keyword);
                case "Cost" -> String.valueOf(product.getPurchasePrice()).equalsIgnoreCase(keyword);
                default -> false;
            };
            if (match) filtered.add(product);
        }
        table.setItems(filtered);
    }

	public static boolean removeProduct(int ID) {
		if (products.containsKey(ID)) {
			Product productToRemove = products.get(ID);
			products.remove(ID);

			if (productsByTitle.containsKey(productToRemove.getName())) {
				ArrayList<Product> listForTitle = productsByTitle.get(productToRemove.getName());
				listForTitle.remove(productToRemove);
				if (listForTitle.isEmpty()) {
					productsByTitle.remove(productToRemove.getName());
				}
			}
			return true;
		} else {
			return false;
		}
	}

	public static boolean addProduct(Product product) {
		if (!products.containsKey(product.getID())) {
			products.put(product.getID(), product);
			productsByTitle.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
			return true;
		} else {
			return false;
		}
	}

	public static Map<Integer, Product> getProducts() {
		return products;
	}

	public static LinkedHashMap<Product, Integer> getUniqueProducts() {
		LinkedHashMap<Product, Integer> uniqueProducts = new LinkedHashMap<>();
		for (String productName : productsByTitle.keySet()) {
			// Lấy phần tử đầu tiên của ArrayList để đại diện cho sản phẩm duy nhất
			if (!productsByTitle.get(productName).isEmpty()) { // Đảm bảo danh sách không rỗng
				Product p = productsByTitle.get(productName).get(0);
				int quantity = productsByTitle.get(productName).size();
				uniqueProducts.put(p, quantity);
			}
		}
		return uniqueProducts;
	}

	public static void updateItemAfterAddingToCart(Product product) {
		if (products.containsKey(product.getID())) {
			products.remove(product.getID());
		}

		if (productsByTitle.containsKey(product.getName())) {
			ArrayList<Product> listForTitle = productsByTitle.get(product.getName());
			listForTitle.remove(product);
			if (listForTitle.isEmpty()) {
				productsByTitle.remove(product.getName());
			}
		}
	}

	public static void setProducts(Map<Integer, Product> products) {
		ProductManagement.products = new LinkedHashMap<>(products);
		productsByTitle.clear();
		for (Product p : ProductManagement.products.values()) {
			productsByTitle.computeIfAbsent(p.getName(), k -> new ArrayList<>()).add(p);
		}
	}

	public static LinkedHashMap<String, ArrayList<Product>> getProductsByTitle() {
		return productsByTitle;
	}

	public static void setProductsByTitle(LinkedHashMap<String, ArrayList<Product>> productsByTitle) {
		ProductManagement.productsByTitle = new LinkedHashMap<>(productsByTitle);
	}
	public static Product getProductById(int ID) {
		return ProductManagement.getProducts().get(ID);
	}
}


