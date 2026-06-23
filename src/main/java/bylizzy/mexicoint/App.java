package bylizzy.mexicoint;

import bylizzy.mexicoint.core.modelos.Escenario;
import bylizzy.mexicoint.util.services.escena.RutasService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import static javafx.application.Application.launch;
import javafx.scene.layout.StackPane;

/**
 * JavaFX App
 */
public class App extends Application {

    public App app;

    private static Scene escena;
    private static Escenario escenario;

    @Override
    public void start(Stage stage) throws IOException {
        this.escenario = new Escenario(stage);

        //System.out.println(RutasService.MODULO_AUTENTIFICACION);
        this.escena = new Scene(
                //MODULO AUTENTIFICACION
                escenario.cargarFXML(RutasService.MODULO_AUTENTIFICACION) ,
                //MODULO USUARIO
                //                escenario.cargarFXML(RutasService.MODULO_CLIENTE) ,
                escenario.getWidth() ,
                escenario.getHeight()
        );

        this.escenario.setEscena(escena);

        stage.setScene(escena);
        stage.show();
    }

    public static void cambiarVista(String fxml) throws IOException {
    }

    public static Escenario getEscenario() {
        return App.escenario;
    }

    public static void borrarFXML(StackPane nodo) {
        nodo.getChildren().clear();
    }

    public static void main(String[] args) {
        launch();
    }

}
