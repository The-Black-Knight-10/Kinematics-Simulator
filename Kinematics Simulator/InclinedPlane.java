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
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class InclinedPlane extends Application {

    //Acceleration Due to Gravity
    private static final double g = 9.81;

    //Simulation Variables
    private double initialX = 0.0;
    private double initialY = 0.0;
    private double initialVelocityX = 0.0;
    private double initialVelocityY = 0.0;
    private double timeElapsed = 0.0;
    private double inclinedStart = 0.0;
    private double inclinedSlope = 0.0;
    private boolean running = false;
    private boolean finished = false;
    private long lastFrameTime = 0;

    //Visual Elements
    private Circle ball;
    private Pane simulationArea;
    private Line ground;
    private Polygon inclinedPlane;

    //Labels
    private Label timeLabel;
    private Label velocityXLabel;
    private Label velocityYLabel;
    private Label positionXLabel;
    private Label positionYLabel;

    //Buttons
    private Button playButton;
    private Button resetButton;
    private Button changePositionXButton;
    private Button changePositionYButton;
    private Button changeVelocityXButton;
    private Button changeVelocityYButton;
    private Button changeInclinedSlopeButton;
    private Button changeInclinedStartButton;

    //Initial Height Input
    private TextField positionXInput;
    private TextField positionYInput;
    private TextField velocityXInput;
    private TextField velocityYInput;
    private TextField inclinedStartInput;
    private TextField inclinedSlopeInput;
    
    @Override
    public void start(Stage stage) {

        //Creating the Title
        Label title = new Label("INCLINED PLANE SIMULATOR");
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
        ball.setCenterX(ball.getRadius());
        ball.setCenterY(simulationArea.getHeight() - ball.getRadius());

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

        velocityXLabel = new Label("X-Velocity: 0.00 m/s");
        velocityXLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        velocityYLabel = new Label("Y-Velocity: 0.00 m/s");
        velocityYLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        positionXLabel = new Label("X-Coordinate: 0.00 m");
        positionXLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        positionYLabel = new Label("Y-Coordinate: 0.00 m");
        positionYLabel.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        HBox readings = new HBox(
            20, timeLabel, velocityXLabel, velocityYLabel, positionXLabel, positionYLabel
        );
        readings.setAlignment(Pos.CENTER);

        //Physics Inputs
        positionXInput = new TextField();
        positionXInput.setPromptText("Enter the x-coordinate in m");
        positionYInput = new TextField();
        positionYInput.setPromptText("Enter the y-coordinate in m");
        velocityXInput = new TextField();
        velocityXInput.setPromptText("Enter x-component velocity in m/s");
        velocityYInput = new TextField();
        velocityYInput.setPromptText("Enter y-component velocity in m/s");
        inclinedStartInput = new TextField();
        inclinedStartInput.setPromptText("Enter inclined plane start position in m");
        inclinedSlopeInput = new TextField();
        inclinedSlopeInput.setPromptText("Enter inclined plane slope");

        positionXInput.setMinWidth(300);
        positionYInput.setMinWidth(300);
        velocityXInput.setMinWidth(300);
        velocityYInput.setMinWidth(300);
        inclinedStartInput.setMinWidth(300);
        inclinedSlopeInput.setMinWidth(300);

        positionXInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        positionYInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        velocityXInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        velocityYInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        //Inclined Plane Inputs
        inclinedStartInput.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;" +
            "-fx-prompt-text-fill: #ffffff;"
        );

        inclinedSlopeInput.setStyle(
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
        changePositionXButton = new Button("Change X-Coordinate");
        changePositionYButton = new Button("Change Y-Coordinate");
        changeVelocityXButton = new Button("Change X-Velocity");
        changeVelocityYButton = new Button("Change Y-Velocity");
        changeInclinedStartButton = new Button("Change Start of Inclined Plane");
        changeInclinedSlopeButton = new Button("Change Slope of Inclined Plane");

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

        changePositionXButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changePositionXButton.setOnMouseEntered(e -> {
            changePositionXButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changePositionXButton.setOnMouseExited(e -> {
            changePositionXButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changePositionXButton.setOnAction(e -> {
            try{
                double newPositionX = Double.parseDouble(positionXInput.getText());

                if(!Double.isFinite(newPositionX) || newPositionX < 0){
                    throw new NumberFormatException();
                }

                initialX = newPositionX;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid X-Coordinate");
                alert.setContentText("Please enter a positive, finite x-coordinate in meters.");
                alert.showAndWait();
            }
        });

        changePositionYButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changePositionYButton.setOnMouseEntered(e -> {
            changePositionYButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changePositionYButton.setOnMouseExited(e -> {
            changePositionYButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changePositionYButton.setOnAction(e -> {
            try{
                double newPositionY = Double.parseDouble(positionYInput.getText());

                if(!Double.isFinite(newPositionY) || newPositionY < 0){
                    throw new NumberFormatException();
                }

                initialY = newPositionY;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Y-Coordinate");
                alert.setContentText("Please enter a positive, finite y-coordinate in meters.");
                alert.showAndWait();
            }
        });

        changeVelocityXButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeVelocityXButton.setOnMouseEntered(e -> {
            changeVelocityXButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeVelocityXButton.setOnMouseExited(e -> {
            changeVelocityXButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changeVelocityXButton.setOnAction(e -> {
            try{
                double newVelocityX = Double.parseDouble(velocityXInput.getText());

                if(!Double.isFinite(newVelocityX)){
                    throw new NumberFormatException();
                }

                initialVelocityX = newVelocityX;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Velocity");
                alert.setContentText("Please enter finite x-velocity in meters per second.");
                alert.showAndWait();
            }
        });

        changeVelocityYButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeVelocityYButton.setOnMouseEntered(e -> {
            changeVelocityYButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeVelocityYButton.setOnMouseExited(e -> {
            changeVelocityYButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });
        
        changeVelocityYButton.setOnAction(e -> {
            try{
                double newVelocityY = Double.parseDouble(velocityYInput.getText());

                if(!Double.isFinite(newVelocityY)){
                    throw new NumberFormatException();
                }

                initialVelocityY = newVelocityY;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Velocity");
                alert.setContentText("Please enter finite y-velocity in meters per second.");
                alert.showAndWait();
            }
        });

        changeInclinedStartButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeInclinedStartButton.setOnMouseEntered(e -> {
            changeInclinedStartButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeInclinedStartButton.setOnMouseExited(e -> {
            changeInclinedStartButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });

        changeInclinedStartButton.setOnAction(e -> {
            try{
                double newInclinedStart = Double.parseDouble(inclinedStartInput.getText());

                if(!Double.isFinite(newInclinedStart)){
                    throw new NumberFormatException();
                }

                inclinedStart = newInclinedStart;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateInclinedPlane();
                updateSimulation();

            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Inclined Plane Start Position");
                alert.setContentText("Please enter a finite starting position of the inclined plane in meters.");
                alert.showAndWait();
            }
        });

        changeInclinedSlopeButton.setStyle(
            "-fx-font-size: 15px;" + 
            "-fx-font-weight: bold;" +
            "-fx-background-color: #3d8ddd;" + 
            "-fx-background-radius: 5;" + 
            "-fx-text-fill: #ffffff;"
        );

        changeInclinedSlopeButton.setOnMouseEntered(e -> {
            changeInclinedSlopeButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #ffffff;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #3d8ddd;" +
                "-fx-cursor: hand;"
            );
        });

        changeInclinedSlopeButton.setOnMouseExited(e -> {
            changeInclinedSlopeButton.setStyle(
                "-fx-font-size: 15px;" + 
                "-fx-font-weight: bold;" +
                "-fx-background-color: #3d8ddd;" + 
                "-fx-background-radius: 5;" + 
                "-fx-text-fill: #ffffff;"
            );
        });

        changeInclinedSlopeButton.setOnAction(e -> {
            try{
                double newInclinedSlope = Double.parseDouble(inclinedSlopeInput.getText());

                if(!Double.isFinite(newInclinedSlope)){
                    throw new NumberFormatException();
                }

                inclinedSlope = newInclinedSlope;
                timeElapsed = 0;
                running = false;
                finished = false;
                playButton.setText("Start");
                updateInclinedPlane();
                updateSimulation();
                
            } catch (NumberFormatException ex){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Invalid Inclined Plane Slope Position");
                alert.setContentText("Please enter a finite and non-negative slope of the inclined plane.");
                alert.showAndWait();
            }
        });

        inclinedPlane = new Polygon();
        inclinedPlane.setStrokeWidth(3);
        inclinedPlane.setStroke(Color.FORESTGREEN);
        inclinedPlane.setFill(Color.TRANSPARENT);
        simulationArea.getChildren().add(inclinedPlane);

        HBox controls = new HBox(10, playButton, resetButton);
        controls.setAlignment(Pos.CENTER);

        HBox positionControls = new HBox(10, positionXInput, changePositionXButton, positionYInput, changePositionYButton);
        positionControls.setAlignment(Pos.CENTER);

        HBox velocityControls = new HBox(10, velocityXInput, changeVelocityXButton, velocityYInput, changeVelocityYButton);
        velocityControls.setAlignment(Pos.CENTER);

        HBox inclinedControls = new HBox(10, inclinedStartInput, changeInclinedStartButton, inclinedSlopeInput, changeInclinedSlopeButton);
        inclinedControls.setAlignment(Pos.CENTER);

        //Interface
        VBox bottom = new VBox(15, readings, positionControls, velocityControls, inclinedControls, controls);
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
        stage.setTitle("Projectile Motion Simulator");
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
        double X = initialX + initialVelocityX * timeElapsed;
        double Y = initialY
            + initialVelocityY * timeElapsed
            + 0.5 * (-g) * timeElapsed * timeElapsed;

        double velocityX = initialVelocityX;
        double velocityY = initialVelocityY + (-g) * timeElapsed;

        //Updating the Ball's Position
        double groundY = simulationArea.getHeight() - 2;
        double ballRadius = ball.getRadius();
        double startY = 30;

        double availableDistance =
            groundY - ballRadius - startY;

        if (availableDistance < 0) {
            availableDistance = 0;
        }

        double pixelsPerMeter =
            availableDistance / 200;

        ball.setCenterX(ballRadius + X * pixelsPerMeter);

        ball.setCenterY(
            groundY - ballRadius - Y * pixelsPerMeter
        );

        //Checking if the Ball has Hit the Ground
        if(running){
            if (Y <= 0 || ((X >= inclinedStart) && (Math.abs(inclinedSlope * X - Y - inclinedStart * inclinedSlope)/(Math.sqrt(inclinedSlope * inclinedSlope + 1))) <= ball.getRadius()/pixelsPerMeter)){
                running = false;
                finished = true;
                playButton.setText("Finished");
            }
        }

        //Updating Physics Readings
        timeLabel.setText(
            String.format("Time: %.2f s", timeElapsed)
        );

        velocityXLabel.setText(
            String.format("X-Velocity: %.2f m/s", velocityX)
        );

        velocityYLabel.setText(
            String.format("Y-Velocity: %.2f m/s", velocityY)
        );

        positionXLabel.setText(
            String.format("X-Coordinate: %.2f m", X)
        );

        positionYLabel.setText(
            String.format("Y-Coordinate: %.2f m", Y)
        );
    }

    private void updateInclinedPlane() {

        double groundY = simulationArea.getHeight() - 2;

        double pixelsPerMeter = (simulationArea.getHeight() - 40) / 200;

        double startX = inclinedStart * pixelsPerMeter;
        double endX = simulationArea.getWidth();

        double endY = groundY - (endX - startX) * inclinedSlope;

        inclinedPlane.getPoints().setAll(
            startX, groundY,
            endX, groundY,
            endX, endY
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}