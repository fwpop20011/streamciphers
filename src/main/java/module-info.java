module com.streamciphers.streamciphers {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.streamciphers to javafx.fxml;
    exports com.streamciphers;
}