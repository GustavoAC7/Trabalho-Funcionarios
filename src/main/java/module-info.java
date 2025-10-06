module elieldm.funcionarios {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    //requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens poo3.funcionarios to javafx.fxml;
    opens poo3.funcionarios.Util to javafx.fxml;
    opens poo3.funcionarios.Controller to javafx.fxml;

    exports poo3.funcionarios;
    exports poo3.funcionarios.Util;
    exports poo3.funcionarios.Controller to javafx.fxml;
}
