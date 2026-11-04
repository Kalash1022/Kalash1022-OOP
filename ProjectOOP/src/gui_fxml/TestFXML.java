package gui_fxml;

import GUI.ViewStoreController;
import customer.Customer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import product.Book;
import product.ProductManagement;

public class TestFXML extends Application {

	private static ProductManagement store;


	@Override
	public void start(Stage stage) {
		try {

			// Load FXML
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/gui_fxml/Store.fxml"));
			ViewStoreController viewStoreController = new ViewStoreController(store, new Customer());
			loader.setController(viewStoreController);

			Parent root = loader.load();
			Scene scene = new Scene(root);
			stage.setTitle("AIMS - View Store");
			stage.setScene(scene);
			stage.show();

			ViewStoreController.setStage(stage);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public static void main(String[] args) {
		store = new ProductManagement();
		launch(args);
	}
}





//he thong cu khong no xoa :))
	
	/*public static void main(String[] args) {
		
		Scanner scan= new Scanner(System.in);
		Store store=new Store();
		int choice=-1;
		String page="menu";
		  // Create a new cart  
	     List<Media> listMedia = new ArrayList<>();

	    //tạo các DVD 
	    DVD dvd1 = new DVD("The Lion King", "Animation", "Roger Allers", 87, 19.95f);  
	    DVD dvd2 = new DVD("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);  
	    DVD dvd3 = new DVD("Aladin", "Animation", 18.99f);  
	    DVD dvd4 = new DVD("Harry porter", "Novel", "JK Rolling", 100, 20.5f);  
	    DVD dvd5 = new DVD("Nha", "Animation", "Vinh", 60, 25.0f);  
	    DVD dvd6 = new DVD("Nhat", "Animation", 7.99f); 
	    DVD[] dvd= new DVD[]{dvd1,dvd2,dvd3,dvd4,dvd5,dvd6};
	    Track t1=new Track("nvm",7);
	    Track t2=new Track("nnn",11);
	    
	    
	    DVD dvd7=new DVD("out", "Animation", "vize", 60, 25.0f);
	    DVD dvd8=new DVD("lost", "Animation", "vize", 90, 25.0f);
	    DVD[] outsideDVD= new DVD[]{dvd7,dvd8};
	    
	    Book book=new Book("vinh","khoa hoc",100);
		book.addAuthor("Vinh");
		book.addAuthor("nam");
		CD cd=new CD("hayho","jazz","vinh","Nam",140);
		cd.addTrack(t1);
		cd.addTrack(t2);
		
		
		
	    //thao tác với listMedia
		for(DVD i: dvd)
		listMedia.add(i);
		listMedia.add(book);
		listMedia.add(cd);
		
		for(DVD i: dvd)
		store.addMedia(i);
		store.addMedia(cd);
		store.addMedia(book);
		
		//thực hiện hệ thống
		do {
			
			store.showMenu();
			choice=scan.nextInt();
			switch(choice) {
			case 0:
				System.out.println("Exit system");
				return ;
			case 1:
				store.storeMenu();
				break;
			case 2:
				store.showUpdateStore();
				break;
			case 3:
				store.cart.displayInfo();
				if(store.cart.getQuantityItems()>0)
				store.cartMenu();
				break;
			default:
				System.out.println("Please choose a number: 0-1-2-3");
			}
		}while(choice!=0);
	}
}*/


/*for(Media i:listMedia)
   System.out.println(i.toString());
Collections.sort(listMedia,Media.COMPARE_BY_TITLE_COST);
System.out.println("\n\nSort by Title");
for(Media i:listMedia)
System.out.println(i.toString());*/

