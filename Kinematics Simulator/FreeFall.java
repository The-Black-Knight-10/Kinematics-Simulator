import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class FreeFall extends Application {

    //Acceleration Due to Gravity
    private static final double g = 9.81;

    //Simulation Variables
    private double initialHeight = 0.0;
    private double initialVelocity = 0.0;
    private double timeElapsed = 0.0;
    private boolean running = false;
    private boolean finished = false;
    private long lastFrameTime = 0;

    //Visual Elements
    private Circle ball;
    private Pane simulationArea;
    private Line ground;

    //Labels
    private Label timeLabel;
    private Label velocityLabel;
    private Label heightLabel;

    //Buttons
    private Button playButton;
    private Button resetButton;
    private Button changeHeightButton;
    private Button changeVelocityButton;

    //Initial Height Input
    private TextField heightInput;
    private TextField velocityInput;
    
    @Override
    public void start(Stage stage) {

        //Creating the Title
        Label title = new Label("FREE FALL SIMULATOR");
        title.setStyle(
            "-fx-font-size: 30px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #ffffff;"
        );

        //Creating the Background
        simulationArea = new Pane();
        simulationArea.setMinSize(0, 0);
        simulationArea.setPrefSize(900, 550);
        simulationArea.setStyle("-fx-background-color: #000000");

        //Creating the Ground
        ground = new Line();
        ground.setStroke(Color.FORESTGREEN);
        ground.setStrokeWidth(4);

        //Creating the Ball
        ball = new Circle(8, Color.ORANGERED);

        simulationArea.getChildren().addAll(ground, ball);

        //Making the Ground Stay at the Bottom
        ground.startXProperty().set(0);
        ground.endXProperty().bind(simulationArea.widthProperty());
        ground.startYProperty().bind(
            simulationArea.heightProperty().subtract(2)
        );
        ground.endYProperty().bind(
            simulationArea.heightProperty().subtract(2)
        );

        //Physics Readings
        timeLabel = new Label("Time: 0.00 s");
        timeLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        velocityLabel = new Label("Velocity: 0.00 m/s");
        velocityLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        heightLabel = new Label("Height: 0.00 m");
        heightLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        HBox readings = new HBox(
            20, timeLabel, velocityLabel, heightLabel
        );
        readings.setAlignment(Pos.CENTER);

        //Inputs
        heightInput = new TextField();
        heightInput.setPromptText("Enter height in m");
        velocityInput = new TextField();
        velocityInput.setPromptText("Enter velocity in m/s");

        heightInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        velocityInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        //Buttons
        playButton = new Button("Start");
        resetButton = new Button("Reset");
        changeHeightButton = new Button("Change Height");
        changeVelocityButton = new Button("Change Velocity");

        playButton.setOnAction(event -> {
            if (finished) {
                return;
            }

            running = !running;

            playButton.setText(
                running ? "Pause" : (timeElapsed == 0 ? "Start" : "Resume")
            );
        });

        playButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        playButton.setOnMouseEntered(e -> {
            playButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        playButton.setOnMouseExited(e -> {
            playButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });

        resetButton.setOnAction(event -> {
            running = false;
            finished = false;
            timeElapsed = 0;
            lastFrameTime = 0;

            playButton.setText("Start");

            updateSimulation();
        });

        resetButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        resetButton.setOnMouseEntered(e -> {
            resetButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        resetButton.setOnMouseExited(e -> {
            resetButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });

        changeHeightButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeHeightButton.setOnMouseEntered(e -> {
            changeHeightButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeHeightButton.setOnMouseExited(e -> {
            changeHeightButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changeHeightButton.setOnAction(e -> {
            try{
                double newHeight = Double.parseDouble(heightInput.getText());

                if(!Double.isFinite(newHeight) || newHeight < 0){
                    throw new NumberFormatException();
                }

                initialHeight = newHeight;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Height");
                alert.setContentText("Please enter a positive, finite height in meters.");
                alert.showAndWait();
            }
        });

        changeVelocityButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeVelocityButton.setOnMouseEntered(e -> {
            changeVelocityButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeVelocityButton.setOnMouseExited(e -> {
            changeVelocityButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changeVelocityButton.setOnAction(e -> {
            try{
                double newVelocity = Double.parseDouble(velocityInput.getText());

                if(!Double.isFinite(newVelocity)){
                    throw new NumberFormatException();
                }

                initialVelocity = newVelocity;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Velocity");
                alert.setContentText("Please enter finite velocity in meters per second.");
                alert.showAndWait();
            }
        });

        HBox controls = new HBox(10, playButton, resetButton);
        controls.setAlignment(Pos.CENTER);

        HBox heightvelocityControls = new HBox(10, heightInput, changeHeightButton, velocityInput, changeVelocityButton);
        heightvelocityControls.setAlignment(Pos.CENTER);

        //Interface
        VBox bottom = new VBox(15, readings, heightvelocityControls, controls);
        bottom.setPadding(new Insets(15));

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #000000;");
        root.setTop(title);
        root.setCenter(simulationArea);
        root.setBottom(bottom);

        BorderPane.setAlignment(title, Pos.CENTER);

        //Application Window
        Scene scene = new Scene(root, 1000, 750);
        stage.setTitle("Free Fall Simulator");
        stage.setScene(scene);
        stage.show();

        //Animation Timer
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {

                if (!running) {
                    lastFrameTime = 0;
                    return;
                }

                if (lastFrameTime == 0) {
                    lastFrameTime = now;
                    return;
                }

                double dt =
                    (now - lastFrameTime) / 1_000_000_000.0;

                lastFrameTime = now;
                timeElapsed += dt;

                updateSimulation();
            }
        };

        timer.start();

        //Update the Simulation When the Window Resizes
        simulationArea.widthProperty().addListener(
            (observable, oldValue, newValue) -> updateSimulation()
        );

        simulationArea.heightProperty().addListener(
            (observable, oldValue, newValue) -> updateSimulation()
        );

        updateSimulation();
    }

    private void updateSimulation() {

        //Calculating Height and Velocity
        double height = initialHeight
            + initialVelocity * timeElapsed
            + 0.5 * (-g) * timeElapsed * timeElapsed;

        double velocity = initialVelocity + (-g) * timeElapsed;

        //Checking if the Ball has Hit the Ground
        if(running){
            if (height <= 0) {
                timeElapsed = (initialVelocity + Math.sqrt(initialVelocity * initialVelocity + 2 * g * initialHeight)) / g;
                height = 0;
                velocity = initialVelocity + (-g) * timeElapsed;
                running = false;
                finished = true;
                playButton.setText("Finished");
            }
        }

        //Updating the Ball's Position
        double groundY = simulationArea.getHeight() - 2;
        double ballRadius = ball.getRadius();
        double startY = 30;

        double availableDistance =
            groundY - ballRadius - startY;

        if (availableDistance < 0) {
            availableDistance = 0;
        }

        double pixelsPerMetre =
            availableDistance / 200;

        ball.setCenterX(simulationArea.getWidth() / 2);

        ball.setCenterY(
            groundY - ballRadius - height * pixelsPerMetre
        );

        //Updating Physics Readings
        timeLabel.setText(
            String.format("Time: %.2f s", timeElapsed)
        );

        velocityLabel.setText(
            String.format("Velocity: %.2f m/s", velocity)
        );

        heightLabel.setText(
            String.format("Height: %.2f m", height)
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}