/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

/**
 * FXML Controller class
 *
 * @author 6245576
 */
public class PainterController implements Initializable {

    @FXML
    private RadioButton radioBtnBlack;
    @FXML
    private ToggleGroup colorToggleGroup;
    @FXML
    private RadioButton radioBtnRed;
    @FXML
    private RadioButton radioBtnGreen;
    @FXML
    private RadioButton radioBtnBlue;
    @FXML
    private RadioButton radioBtnSizeSmall;
    @FXML
    private ToggleGroup penSizeToggleGroup;
    @FXML
    private RadioButton radioBtnSizeMedium;
    @FXML
    private RadioButton radioBtnSizeLarge;
    @FXML
    private Button undoBtn;
    @FXML
    private Button clrBtn;
    @FXML
    private Pane drawingAreaPane;

    private PenSize radius = PenSize.MEDIUM;
    private Paint brushColor = Color.BLACK;

    /**
     * Initializes the controller class.
     */
    public enum PenSize {
        SMALL(2),
        MEDIUM(4),
        LARGE(6);

        private final int radius;

        PenSize(int radius) {
            this.radius = radius;
        }

        public int getRadius() {
            return radius;
        }
    };

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        radioBtnBlack.setUserData(Color.BLACK);
        radioBtnRed.setUserData(Color.RED);
        radioBtnBlue.setUserData(Color.BLUE);
        radioBtnGreen.setUserData(Color.GREEN);
        radioBtnSizeSmall.setUserData(PenSize.SMALL);
        radioBtnSizeMedium.setUserData(PenSize.MEDIUM);
        radioBtnSizeLarge.setUserData(PenSize.LARGE);

    }

    @FXML
    private void colorRadioButtonSelected(ActionEvent event) {
        Object data = colorToggleGroup.getSelectedToggle().getUserData();
        if (data instanceof Color c) {
            brushColor = c;
        }
    }

    @FXML
    private void sizeRadioButtonSelected(ActionEvent event) {
        Object data = penSizeToggleGroup.getSelectedToggle().getUserData();
        if(data instanceof PenSize ps){
            radius = ps;
        }
    }

    @FXML
    private void undoButtonPressed(ActionEvent event) {
        int count = drawingAreaPane.getChildren().size();
        if (count > 0) {
            drawingAreaPane.getChildren().remove(count - 1);
        }

    }

    @FXML
    private void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    private void drawingAreaMouseDragged(MouseEvent event) {
        Circle dot = new Circle(event.getX(), event.getY(), radius.getRadius(), brushColor);
        drawingAreaPane.getChildren().add(dot);
    }

}
