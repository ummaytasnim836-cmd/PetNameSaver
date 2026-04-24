package petnamesaver;



import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;




public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField input = new TextField();
        input.setPromptText("Enter pet name here...");
        input.setMaxWidth(200);

        Button btn = new Button("Save Pet Name");
        Label outputLabel = new Label("Status: Ready");
        outputLabel.setId("status-label"); 

        
        btn.setOnAction(e -> {
            try {
                String name = input.getText().trim(); 

                
                Checker c = new Checker();
                if (!c.isGood(name)) {
                    throw new WrongNameException("Oi! Name is empty!");
                }

                
                SimpleSaver ss = new SimpleSaver();
                ss.writeToFile("Pet Name: " + name);

                
                outputLabel.setText("Success: " + name + " saved!");
                System.out.println("Saved to file: " + name); 
                
                input.clear(); 

            } catch (WrongNameException ex) {
                outputLabel.setText("Error: " + ex.getMessage());
            } catch (Exception ex) {
                outputLabel.setText("System Error! Check file permissions.");
                ex.printStackTrace(); 
            }
        });

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER); 
        root.getChildren().addAll(new Label("Pet Registry System"), input, btn, outputLabel);

        Scene scene = new Scene(root, 350, 250);
        
        
        try {
            scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        } catch (Exception cssEx) {
            System.out.println("CSS file not found, continuing without style.");
        }

        primaryStage.setTitle("Pet Name Saver");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}