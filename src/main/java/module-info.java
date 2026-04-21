module com.streamciphers.streamciphers {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.streamciphers.streamciphers to javafx.fxml;
    exports com.streamciphers.streamciphers;
}