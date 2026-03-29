module com.template {
    // 1. Tell Java which JavaFX modules you are using
    requires javafx.controls;
    requires javafx.fxml;

    // 2. VERY IMPORTANT: Allow the FXML loader to "look inside" your package
    // to find the MainController class and initialize it.
    opens com.template to javafx.fxml;

    // 3. Allow Java to run your Main class
    exports com.template;
}