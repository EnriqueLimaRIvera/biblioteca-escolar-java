package escuela_a;
import java.io.*;
import java.net.*;
import javax.swing.*;


public class ConnectC {

    private final String direccion = "localhost";
    private final int puerto = 12502;

 /*====================MÉTODO PRINCIPAL QUE REALIZA TODO============*/
    public String solicitudClienteActualizacion(String query) throws IOException {

        Socket cliente = new Socket(InetAddress.getByName(direccion), puerto);

        DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());
        DataInputStream entrada = new DataInputStream(cliente.getInputStream());

     
        JOptionPane.showMessageDialog(null,
                "Servidor conectado: " + cliente.getInetAddress().getHostAddress());

       
        salida.writeUTF(query);
        salida.flush();

       
        String resultado = entrada.readUTF();

        entrada.close();
        salida.close();
        cliente.close();

        return resultado;
    }

   
    //==============================contraseña=========================00
  public void llenarComboUsuarios(JComboBox<String> combo) throws IOException {

    String respuesta = solicitudClienteActualizacion("EXEC CON3");

    System.out.println("Respuesta servidor: " + respuesta);

    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    combo.removeAllItems();

    for (String r : registros) {
        if (!r.isEmpty()) {
            String[] columnas = r.split("#");
            String nombreUsuario = columnas[1];
            combo.addItem(nombreUsuario);
        }
    }
}

   
   
 public boolean validarUsuario(String nombre, String password) throws IOException {

    String query = "EXEC BUSUSU '" + nombre + "','" + password + "'";
    String respuesta = solicitudClienteActualizacion(query);

    if (respuesta.startsWith("CONSULTA")) {
        return true;
    } else {
        return false;
    }
}



}