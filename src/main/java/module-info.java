module com.streamciphers.streamciphers {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.streamciphers to javafx.fxml;
    exports com.streamciphers;
    exports com.streamciphers.rc4;
    exports com.streamciphers.a5;
    exports com.streamciphers.chacha20;
}