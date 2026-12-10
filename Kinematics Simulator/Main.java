import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

public class Main extends Application{
    @Override
    public void start(Stage stage){
        //Title Screen
        Label title = new Label("KINEMATICS SIMULATOR");
        title.setStyle(
            "-fx-font-size: 70px;" + 
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #ffffff;"
        );
        
        //Subtitle
        Label subTitle = new Label("Select Physics Simulation");
        subTitle.setStyle(
            "-fx-font-size: 40px;" + 
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #ffffff;"
        );

        //Buttons For Launching Various Simulations
        Button freeFall = new Button("FREE FALL");
        freeFall.setMinWidth(320);
        freeFall.setMinHeight(60);
        freeFall.setStyle(
            "-fx-font-size: 20px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 10;" + 
            "-fx-text-fill: #ffffff;"
        );

        freeFall.setOnMouseEntered(e -> {
            freeFall.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        freeFall.setOnMouseExited(e -> {
            freeFall.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        freeFall.setOnAction(e -> {
            FreeFall simulation = new FreeFall();
            Stage simulationStage = new Stage();
            simulation.start(simulationStage);
        });
        
        Button projectileMotion = new Button("PROJECTILE MOTION");
        projectileMotion.setMinWidth(320);
        projectileMotion.setMinHeight(60);
        projectileMotion.setStyle(
            "-fx-font-size: 20px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 10;" + 
            "-fx-text-fill: #ffffff;"
        );

        projectileMotion.setOnMouseEntered(e -> {
            projectileMotion.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        projectileMotion.setOnMouseExited(e -> {
            projectileMotion.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        projectileMotion.setOnAction(e -> {
            ProjectileMotion simulation = new ProjectileMotion();
            Stage simulationStage = new Stage();
            simulation.start(simulationStage);
        });

        Button inclinedPlane = new Button("INCLINED PLANE");
        inclinedPlane.setMinWidth(320);
        inclinedPlane.setMinHeight(60);
        inclinedPlane.setStyle(
            "-fx-font-size: 20px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" +
            "-fx-background-radius: 10;" + 
            "-fx-text-fill: #ffffff;"
        );
        
        inclinedPlane.setOnMouseEntered(e -> {
            inclinedPlane.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        inclinedPlane.setOnMouseExited(e -> {
            inclinedPlane.setStyle(
                "-fx-font-size: 20px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 10;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        inclinedPlane.setOnAction(e -> {
            InclinedPlane simulation = new InclinedPlane();
            Stage simulationStage = new Stage();
            simulation.start(simulationStage);
        });

        //Interface
        VBox bottom = new VBox(30, title, subTitle, freeFall, projectileMotion, inclinedPlane);
        bottom.setAlignment(Pos.CENTER);
        bottom.setPadding(new Insets(20));

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #101827;");
        root.getChildren().add(bottom);
        root.setPadding(new Insets(20));

        //Application Window
        Scene scene = new Scene(root, 1000, 750);
        stage.setScene(scene);
        stage.setTitle("Kinematics Simulator");
        stage.show();
    }
}