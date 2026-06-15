package com.tareas.veterinaria1.controlador;

import com.tareas.veterinaria1.modelo.Mascota;
import com.tareas.veterinaria1.modelo.MascotaDAO;
import com.tareas.veterinaria1.modelo.Perro;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MascotaController {

    //Las etiquetas @FXML vinculan estas variables con los IDs de las vistas FXML
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private TextField txtRaza;
    @FXML private Label lblMensaje;
    //Tabla
    @FXML private TableView<Perro> tablaPerros;
    @FXML private TableColumn<Perro, String> colNombre;
    @FXML private TableColumn<Perro, Integer> colEdad;
    @FXML private TableColumn<Perro,String> colRaza;

    private ObservableList<Perro> listaPerros = FXCollections.observableArrayList();
    private final MascotaDAO mascotaDAO = new MascotaDAO();

    //El método initialize() se ejecuta automaticamente al abrir la ventana
    @FXML
    public void initialize(){
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));

        //Conectamos nuestra lista a la tabla
        tablaPerros.setItems(listaPerros);
    }

    @FXML
    protected void guardarMascota(){
        //1. Obtener los datos de la vista
        String nombre = txtNombre.getText();
        String edadStr = txtEdad.getText();
        String raza = txtRaza.getText();

        //2. Validación comprobar que no haya campos vacios
        if(nombre.isEmpty() || edadStr.isEmpty() || raza.isEmpty()){
            mostrarAlerta("Campos incompletos","Por favor, llena todos los campos antes de guardar", Alert.AlertType.WARNING);
            return;
        }

        //3. Validacion comprobar que la edad sea un numero valido
        int edad;
        try{
            edad = Integer.parseInt(edadStr);
        }catch(NumberFormatException e){
            mostrarAlerta("Error de formato","La edad debe ser un numero entero: (ej: 3,5,10).", Alert.AlertType.ERROR);
            return;//Detiene la ejecución si no es un número.
        }

        //4. Usar tu Modelo si pasó todas las evaluaciones
        Perro nuevoPerro = new Perro(nombre,edad,raza);
        boolean exito = mascotaDAO.guardarPerro(nuevoPerro);

        //5. Actualizar la vista y arrojar el mensaje de exito
        if(exito){
            lblMensaje.setText("Perro guardado con éxito");
            mostrarAlerta("!Éxito","Los datos se guardaron satisfactoriamente",Alert.AlertType.INFORMATION);

            listaPerros.add(nuevoPerro);

            //Limpiar los campos para un nuevo ingreso
            txtNombre.clear();
            txtEdad.clear();
            txtRaza.clear();
        } else{
            lblMensaje.setText("Error al guardar");
            mostrarAlerta("Error de Base de Datos", "Ocurrió un problema al guardar la mascota en la base de datos.", Alert.AlertType.ERROR);
        }

    }

    //Metodo auxiliar creado para no repetir el codigo de las alertas una y otra vez
    private void mostrarAlerta(String titulo,String mensaje,Alert.AlertType tipo){
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();//Pausa la pantalla hasta que el usuario le da "Aceptar"
    }
}
