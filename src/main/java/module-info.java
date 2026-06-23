module bylizzy.mexicoint {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires com.google.gson;
    requires com.fasterxml.jackson.databind;
    requires java.net.http;

    exports bylizzy.mexicoint;
    opens bylizzy.mexicoint to javafx.fxml;
    
    opens bylizzy.mexicoint.modulos.autentificacion.controllers to javafx.fxml;
    opens bylizzy.mexicoint.datos.autentificacion.dto to com.fasterxml.jackson.databind;
 
    opens bylizzy.mexicoint.modulos.cliente.controllers to javafx.fxml;
    opens bylizzy.mexicoint.modulos.cliente.modelos to com.fasterxml.jackson.databind, javafx.base;
    opens bylizzy.mexicoint.modulos.cliente.deserializer to com.fasterxml.jackson.databind;

    opens bylizzy.mexicoint.util.comun.controllers to javafx.fxml;
}
