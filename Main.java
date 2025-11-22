package application;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import java.io.IOException;
/*import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;*/
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Main extends Application {
	
	private double multipliedValue = 0;
	public void start(Stage primaryStage) throws IOException{
		
		try {
			//FlowPane root = new FlowPane();
			GridPane root = new GridPane();
			StackPane stackpane = new StackPane();
			Label l1 = new Label("Enter Name");
			Label l2 = new Label("Enter Phone Number");
			Label l3 = new Label("Enter number of units consumed");
			Label l4 = new Label("The Total Bill Amount is");
			TextField t1 = new TextField();
			TextField t2 = new TextField();
			TextField t3 = new TextField();
			TextField t4 = new TextField();
			Button b1 = new Button("Calculate amount ");
			Button b2 = new Button("Cancel");
			Button b3 = new Button("Generate Bill");
			MenuBar mb = new MenuBar();
			Menu m = new Menu("File");
			MenuItem it1 = new MenuItem("New");
			MenuItem it2 = new MenuItem("Open");
			MenuItem it3 = new MenuItem("Save");
			m.getItems().addAll(it1,it2,it3);
			Menu m2 = new Menu("Help");
			CheckMenuItem it4 = new CheckMenuItem("Help");
			MenuItem it5 = new MenuItem("Conatct Support");
			CheckMenuItem it6 = new CheckMenuItem("Show Training");
			m2.getItems().addAll(it5,it4,it6);
			Menu m3 = new Menu("More");
			Menu m4 = new Menu("Home");
			mb.getMenus().addAll(m,m2,m4,m3);
			VBox vb = new VBox(mb);
			root.setId("pane");
			
	       
			ImageView img = null;
			try {
			    Image image = new Image(new FileInputStream("D:\\DELL\\Pictures\\images.png"));
			    img = new ImageView(image);
			    img.setX(15);
			    img.setY(15);
			} catch (FileNotFoundException e) {
			    System.err.println("Image not found or unable to load: " + e.getMessage());
			    e.printStackTrace();
			}
			
			if (img != null) {
			    root.addRow(8, img);
			}
			
	     
		    
			root.addRow(0,vb);
			root.addRow(1, l1, t1);
			root.addRow(2, l2, t2);
			root.addRow(4, l3,t3,b1);
			root.addRow(7,b3);
			//root.addRow(6, b2);
			root.addRow(5, l4,t4);
			root.setAlignment(Pos.TOP_LEFT);
			root.setVgap(10.0);
			root.setHgap(15.0);
			Scene scene = new Scene(root,595,505);
			
			
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			BackgroundFill backgroundFill = new BackgroundFill(Color.POWDERBLUE, new CornerRadii(1), new Insets(0.0, 0.0, 0.0, 0.0));
			// Create a background from the fill
			Background background = new Background(backgroundFill);
			root.setBackground(background);
			
			b1.setOnAction(new EventHandler<ActionEvent>() {
				public void handle(ActionEvent e)
				{
					
					System.out.println("Bill amount Calculated");
					 try {
					        double inputValue = Double.parseDouble(t3.getText());
					        if(inputValue<0)
					        {
					        	t4.setText("Units cannot be negative!!!");
					        }
					        else if (inputValue >= 0 && inputValue <= 100)
					        {
					        	  multipliedValue = inputValue * 4.80;
							     t4.setText(String.valueOf(multipliedValue));
					        }
					       
					        else if (inputValue >= 101 && inputValue <= 200)
					        {
					        	  multipliedValue = (100*4.80)+(inputValue-100)*5.80;
							     t4.setText(String.valueOf(multipliedValue));
					        }
					       
					        else if (inputValue >=201)
					        {
					        	 multipliedValue = (100*4.80)+(100*5.80)+(inputValue-200)*6.50;
							     t4.setText(String.valueOf(multipliedValue));
					        }
					       
					      
					    } catch (NumberFormatException ex) {
					       
					        t4.setText("Invalid input");
					    }
					
				}
			});
			b2.setOnAction(new EventHandler<ActionEvent>()
			{
				public void handle(ActionEvent e)
				{
					t1.setText("");
					t2.setText("");
					System.out.println("Closing Application");
					
				}
			});
			
			 Label label = new Label("Select Month:");
		      /*Font font = Font.font("verdana", FontWeight.BOLD, FontPosture.REGULAR, 12);
		      label.setFont(font);*/
		      //Creating a combo box
		      ComboBox<String> combo = new ComboBox<String>();
		      //Setting the prompt text of the combo box
		      combo.setPromptText("Click Here");
		      //Getting the observable list of the combo box
		      ObservableList<String> list = combo.getItems();
		      //Adding items to the combo box
		      list.add("January");
		      list.add("March");
		      list.add("May");
		      list.add("July");
		      list.add("September");
		      list.add("November");
		      HBox hbox = new HBox(15);
		      //Setting the space between the nodes of a HBox pane
		      //hbox.setPadding(new Insets(75, 150, 50, 60));
		      hbox.getChildren().addAll(label, combo);
		      root.addRow(3, hbox);
		     
			  b3.setOnAction(new EventHandler<ActionEvent>() {
	                public void handle(ActionEvent e) {
	                	
	                	
	                	
	                  
	                
	                }});
			
			Alert a = new Alert(AlertType.NONE);
			
			 EventHandler<ActionEvent> event = new
			                          EventHandler<ActionEvent>() {
			             public void handle(ActionEvent e)
			             {
			             
			                 a.setAlertType(AlertType.INFORMATION);
			 
			              
			               
			                 String name = t1.getText();
			                 String phoneno = t2.getText();
			                 String units = t3.getText();
			                 Double amt=multipliedValue;
			                 String selectedMonth = combo.getValue();
			                 //String billContent = "Bill for " + selectedMonth + ":\n";
			                 a.setContentText("Your Bill: \n"+"Name: "+name+"\n"+"Phone Number: "+phoneno+"\n"+"Month : "+selectedMonth+"\n"+"Units Consumed: "+units+"\n"+"Amount to be payed: "+amt+"\n");
			 
			                
			                 a.show();
			                
			             }
			         };
			  b3.setOnAction(event);
			
			
			primaryStage.setScene(scene);
			primaryStage.setTitle("Layouts Demo");
			primaryStage.show();
		} catch(Exception e) {
			System.err.println("Exception occurred: " + e.getMessage());
	            e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		
		launch(args);
	}
}










