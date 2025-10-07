import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class controller {

    @FXML
    private Button ButtonAgregar;

    @FXML
    private Button ButtonEliminar;

    @FXML
    private TableColumn<Contacto, String> ColumnaCorreo;

    @FXML
    private TableColumn<Contacto, String> ColumnaNombre;

    @FXML
    private TableColumn<Contacto, String> ColumnaTelefono;

    @FXML
    private TableView<Contacto> TablaCompleta;

    @FXML
    private TextField textFieldNombre;

    @FXML
    private TextField textFieldTelefono;

    @FXML
    private TextField textFieldCorreo;

    private ObservableList<Contacto> contactos;

    @FXML
    public void initialize() {
        contactos = FXCollections.observableArrayList();

        ColumnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        ColumnaTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        ColumnaCorreo.setCellValueFactory(new PropertyValueFactory<>("correo"));

        TablaCompleta.setItems(contactos);
    }

    @FXML
    void Agregar(ActionEvent event) {
        String nombre = textFieldNombre.getText();
        String telefono = textFieldTelefono.getText();
        String correo = textFieldCorreo.getText();

        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            showAlert(AlertType.WARNING, "Información Faltante", "Por favor, complete todos los campos.");
        } else {
            Contacto nuevoContacto = new Contacto(nombre, telefono, correo);
            contactos.add(nuevoContacto);
            showAlert(AlertType.INFORMATION, "Contacto Agregado", "El contacto ha sido agregado exitosamente.");
            clearTextFields();
        }
    }

    @FXML
    void Eliminar(ActionEvent event) {
        Contacto selectedContact = TablaCompleta.getSelectionModel().getSelectedItem();
        if (selectedContact != null) {
            contactos.remove(selectedContact);
            showAlert(AlertType.INFORMATION, "Contacto Eliminado", "El contacto ha sido eliminado exitosamente.");
        } else {
            showAlert(AlertType.WARNING, "Ningún Contacto Seleccionado", "Por favor, seleccione un contacto para eliminar.");
        }
    }

    private void showAlert(AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearTextFields() {
        textFieldNombre.clear();
        textFieldTelefono.clear();
        textFieldCorreo.clear();
    }
}
