module com.miguel.datatable {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.miguel.datatable to javafx.fxml;
    exports com.miguel.datatable;
}
