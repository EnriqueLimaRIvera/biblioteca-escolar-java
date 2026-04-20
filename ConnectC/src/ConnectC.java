import java.io.*;
import java.net.*;
import java.sql.*;

public class ConnectC {

    static String mensaje = "";
    static String resultado = "";

    public static void main(String[] args) {

        try {
            ServerSocket servidor = new ServerSocket(12300);
            System.out.println("SERVIDOR EN ESPERA...");

            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("ATENDIENDO AL CLIENTE: " + cliente.getInetAddress());

                DataInputStream entrada = new DataInputStream(cliente.getInputStream());
                DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());

                mensaje = entrada.readUTF();
                System.out.println("PETICIÓN RECIBIDA DEL CLIENTE: " + mensaje);

                resultado = darDato();

                salida.writeUTF(resultado);

                cliente.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String darDato() {

        resultado = "";

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:sqlserver://localhost:1433;databaseName=credenciales;user=TU_USERNAME;password=TU_PASSWORD;");
             

            Statement st = con.createStatement();

            boolean res = st.execute(mensaje);

            if (res) {
               
                ResultSet rs = st.getResultSet();
                int columnas = rs.getMetaData().getColumnCount();

                while (rs.next()) {
                    for (int i = 1; i <= columnas; i++) {
                        resultado += rs.getString(i) + "#";
                    }
                    resultado += "!";
                }

                if (resultado.equals("")) {
                    resultado = "NO HAY DATOS";
                } else {
                    resultado = "CONSULTA" + resultado;
                }

                rs.close();

            }
           
            else {
               
                int filas = st.getUpdateCount();
                resultado = "OPERACION  " + filas;
            }

            st.close();
            con.close();

        } catch (Exception e) {
            resultado = "ERROR DE SQL" + e.getMessage();
            e.printStackTrace();
           
        }

        return resultado;
    }
}