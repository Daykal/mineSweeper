module org.example.minesweeper {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.minesweeper to javafx.fxml;
    opens org.example.minesweeper.controller to javafx.fxml;
    exports org.example.minesweeper;
}