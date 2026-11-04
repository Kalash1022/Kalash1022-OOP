package product;

import java.time.LocalDate;
import java.util.*;

public class ProductData {
    public static List<Product> getSampleProducts() {
        List<Product> products = new ArrayList<>();
        // Book
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        products.add(new Book("Chuyện con mèo dạy hải âu bay", 35000, 60000, "Luis Sepúlveda", LocalDate.of(2019, 5, 10), "Thiếu nhi"));
        products.add(new Book("Đắc nhân tâm", 50000, 80000, "Dale Carnegie", LocalDate.of(2018, 3, 15), "Kỹ năng"));
        products.add(new Book("Làm bạn với bầu trời", 42000, 70000, "Nguyễn Nhật Ánh", LocalDate.of(2021, 7, 20), "Thiếu nhi"));
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        products.add(new Book("Chuyện con mèo dạy hải âu bay", 35000, 60000, "Luis Sepúlveda", LocalDate.of(2019, 5, 10), "Thiếu nhi"));
        products.add(new Book("Đắc nhân tâm", 50000, 80000, "Dale Carnegie", LocalDate.of(2018, 3, 15), "Kỹ năng"));
        products.add(new Book("Làm bạn với bầu trời", 42000, 70000, "Nguyễn Nhật Ánh", LocalDate.of(2021, 7, 20), "Thiếu nhi"));
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        products.add(new Book("Chuyện con mèo dạy hải âu bay", 35000, 60000, "Luis Sepúlveda", LocalDate.of(2019, 5, 10), "Thiếu nhi"));
        products.add(new Book("Đắc nhân tâm", 50000, 80000, "Dale Carnegie", LocalDate.of(2018, 3, 15), "Kỹ năng"));
        products.add(new Book("Làm bạn với bầu trời", 42000, 70000, "Nguyễn Nhật Ánh", LocalDate.of(2021, 7, 20), "Thiếu nhi"));
        products.add(new Book("Cây cam ngọt của tôi", 40000, 65000, "José Mauro", LocalDate.of(2020, 1, 1), "Văn học"));
        // Toy
        products.add(new Toy("Con quay trò chơi", 15000, 25000, "SpinMaster", 8));
        products.add(new Toy("Ô tô đồ chơi", 50000, 90000, "Tamiya", 5));
        products.add(new Toy("Xe đồ chơi trẻ em", 120000, 200000, "KidsCar", 3));
        products.add(new Toy("Con quay trò chơi", 15000, 25000, "SpinMaster", 8));
        products.add(new Toy("Ô tô đồ chơi", 50000, 90000, "Tamiya", 5));
        products.add(new Toy("Xe đồ chơi trẻ em", 120000, 200000, "KidsCar", 3));
        products.add(new Toy("Con quay trò chơi", 15000, 25000, "SpinMaster", 8));
        products.add(new Toy("Ô tô đồ chơi", 50000, 90000, "Tamiya", 5));
        products.add(new Toy("Xe đồ chơi trẻ em", 120000, 200000, "KidsCar", 3));


        // Stationary
        products.add(new Stationary("Bút bi Thiên Long", 2000, 5000, "Thiên Long", "Bút"));
        products.add(new Stationary("Bút chì bấm", 3000, 7000, "Thiên Long", "Bút"));
        products.add(new Stationary("Dao rọc giấy", 4000, 9000, "Hồng Hà", "Dụng cụ"));
        products.add(new Stationary("Băng keo 2 mặt", 5000, 12000, "Scotch", "Dụng cụ"));
        products.add(new Stationary("Bút bi Thiên Long", 2000, 5000, "Thiên Long", "Bút"));
        products.add(new Stationary("Bút chì bấm", 3000, 7000, "Thiên Long", "Bút"));
        products.add(new Stationary("Dao rọc giấy", 4000, 9000, "Hồng Hà", "Dụng cụ"));
        products.add(new Stationary("Băng keo 2 mặt", 5000, 12000, "Scotch", "Dụng cụ"));
        products.add(new Stationary("Bút bi Thiên Long", 2000, 5000, "Thiên Long", "Bút"));
        products.add(new Stationary("Bút chì bấm", 3000, 7000, "Thiên Long", "Bút"));
        products.add(new Stationary("Dao rọc giấy", 4000, 9000, "Hồng Hà", "Dụng cụ"));
        products.add(new Stationary("Băng keo 2 mặt", 5000, 12000, "Scotch", "Dụng cụ"));
        return products;
    }
}