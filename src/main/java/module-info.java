module com.nawar.filetransfer {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.nawar.filetransfer to javafx.fxml;
    exports com.nawar.filetransfer;
}
