package colorchooser;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.StringConverter;

public class ColorChooserController {
   // instance variables for interacting with GUI components
   @FXML private Slider redSlider;
   @FXML private Slider greenSlider;
   @FXML private Slider blueSlider;
   @FXML private Slider alphaSlider;
   @FXML private TextField redTextField;  
   @FXML private TextField greenTextField;
   @FXML private TextField blueTextField; 
   @FXML private TextField alphaTextField;
   @FXML private Rectangle colorRectangle;

   // instance variables for managing 
   private int red = 0;
   private int green = 0;
   private int blue = 0;
   private double alpha = 1.0;
   
   public void initialize() {
      // Create bidirectional bindings between TextFields and Sliders using StringConverter
      
      // For RGB values (0-255) - use integer formatting
      StringConverter<Number> integerConverter = new StringConverter<Number>() {
         @Override
         public String toString(Number number) {
            return number == null ? "0" : String.format("%.0f", number.doubleValue());
         }
         
         @Override
         public Number fromString(String string) {
            try {
               double value = Double.parseDouble(string);
               // Clamp value to valid range (0-255)
               return Math.max(0, Math.min(255, value));
            } catch (NumberFormatException e) {
               return 0; // Default to 0 for invalid input
            }
         }
      };
      
      // For alpha values (0.0-1.0) - use decimal formatting
      StringConverter<Number> alphaConverter = new StringConverter<Number>() {
         @Override
         public String toString(Number number) {
            return number == null ? "1.0" : String.format("%.2f", number.doubleValue());
         }
         
         @Override
         public Number fromString(String string) {
            try {
               double value = Double.parseDouble(string);
               // Clamp value to valid range (0.0-1.0)
               return Math.max(0.0, Math.min(1.0, value));
            } catch (NumberFormatException e) {
               return 1.0; // Default to 1.0 for invalid input
            }
         }
      };
      
      // Create bidirectional bindings
      redTextField.textProperty().bindBidirectional(redSlider.valueProperty(), integerConverter);
      greenTextField.textProperty().bindBidirectional(greenSlider.valueProperty(), integerConverter);
      blueTextField.textProperty().bindBidirectional(blueSlider.valueProperty(), integerConverter);
      alphaTextField.textProperty().bindBidirectional(alphaSlider.valueProperty(), alphaConverter);
      
      // Add listeners to update the color rectangle when any slider changes
      redSlider.valueProperty().addListener(
         new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> ov,
               Number oldValue, Number newValue) {
               red = newValue.intValue();
               updateColor();
            }
         }
      );
      
      greenSlider.valueProperty().addListener(
         new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> ov,
               Number oldValue, Number newValue) {
               green = newValue.intValue();
               updateColor();
            }
         }
      );
      
      blueSlider.valueProperty().addListener(
         new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> ov,
               Number oldValue, Number newValue) {
               blue = newValue.intValue();
               updateColor();
            }
         }
      );
      
      alphaSlider.valueProperty().addListener(
         new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> ov,
               Number oldValue, Number newValue) {
               alpha = newValue.doubleValue();
               updateColor();
            }
         }
      );
   }
   
   // Helper method to update the color rectangle
   private void updateColor() {
      colorRectangle.setFill(Color.rgb(red, green, blue, alpha));
   }     
}