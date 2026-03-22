import java.io.*;
import java.net.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ConexionInserts {

    private final String direccion = "localhost";
    private final int puerto = 12300;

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

    // ================= CONSULTAS =================

    public DefaultTableModel consultarAutor(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("NOMBRE");
        tabla.addColumn("AP_PATERNO");
        tabla.addColumn("AP_MATERNO");

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarCategoria(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("CATEGORIA");
      

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibrosEditorial(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("NOMBRE_AUTOR");
        tabla.addColumn("TITULO");
        tabla.addColumn("AÑO_DE_PUBLICACION");
        tabla.addColumn("CATEGORIA");
        tabla.addColumn("EDITORIAL");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibrosCategoria(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("AUTOR");
        tabla.addColumn("TOTAL_LIBROS");
        tabla.addColumn("TOTAL_EJEMPLARES");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibrosPorCategoria(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("CATEGORIA");
        tabla.addColumn("TITULO");
        tabla.addColumn("AÑO_DE_PUBLICACION");
        tabla.addColumn("AUTOR");
        tabla.addColumn("EDITORIAL");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarCategoriaEstadisticas(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("CATEGORIA");
        tabla.addColumn("TOTAL LIBROS");
        tabla.addColumn("TOTAL_EJEMPLARES");
        tabla.addColumn("EJEMPLARES DISPONIBLES");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarCategoriaMasPrestada(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("CATEGORIA");
        tabla.addColumn("TOTAL_PRESTAMOS");
        
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
public DefaultTableModel consultarLibrosPrestados(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("AUTOR");
        tabla.addColumn("TOTAL_PRESTAMOS");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }

    // ================EDITORIAL=================
    public DefaultTableModel consultarEditorial(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("EDITORIAL");
       

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEditorialLibros(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        
        tabla.addColumn("EDITORIAL");
        tabla.addColumn("TITULO");
        tabla.addColumn("AÑO_DE_PUBLICACION");
        tabla.addColumn("AUTOR");
        tabla.addColumn("CATEGORIA");
       

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEditorialEsta(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        
        tabla.addColumn("EDITORIAL");
        tabla.addColumn("TOTAL LIBROS");
        tabla.addColumn("TOTAL_EJEMPLARES");
        tabla.addColumn("EJEMPLARES_EXCELENTES");
       

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEditorialTotal(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        
        tabla.addColumn("EDITORIAL");
        tabla.addColumn("TOTAL PRESTAMOS");
        
       

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    // ================= EJEMPLAR =================
    public DefaultTableModel consultarEjemplar(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("ESTADO");
        tabla.addColumn("FECHA_ADQUISICION");
        tabla.addColumn("DISPONIBILIDAD");
        tabla.addColumn("CODIGO_LIBRO");

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEjemplarInf(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("TITULO");
        tabla.addColumn("AUTOR");
        tabla.addColumn("ESTADO");       
        tabla.addColumn("DISPONIBILIDAD");
        tabla.addColumn("FECHA_ADQUISICION");

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEjemplarPres(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("TITULO");
        tabla.addColumn("USUARIO");
        tabla.addColumn("FECHA_PRESTAMO");
        tabla.addColumn("FECHA_DEVOLUCION");
        

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarEjemplarLib(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        
        tabla.addColumn("TITULO");
        tabla.addColumn("ESTADO");
        tabla.addColumn("CANTIDAD");
        tabla.addColumn("DISPONIBLES");
       
        

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    // ================= LIBRO =================
    public DefaultTableModel consultarLibro(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("TITULO");
        tabla.addColumn("AÑO_PUBLICACION");
        tabla.addColumn("ID_CATEGORIA");
        tabla.addColumn("ID_EDITORIAL");

        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibroInf(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("TITULO");
        tabla.addColumn("AÑO_PUBLICACION");
        tabla.addColumn("AUTOR");
        tabla.addColumn("CATEGORIA");
        tabla.addColumn("EDITORIAL");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibroEjemplaresPres(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       
        tabla.addColumn("TITULO");
        tabla.addColumn("TOTAL_EJEMPLARES");
        tabla.addColumn("DISPONIBLES");
        tabla.addColumn("TOTAL_PRESTAMOS");
    
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibroDisp(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       
        tabla.addColumn("TITULO");
        tabla.addColumn("CATEGORIA");
        tabla.addColumn("AUTOR");
        tabla.addColumn("ID_EJEMPLAR");
        tabla.addColumn("ESTADO");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
     // ================= OPERACIONES =================
    public DefaultTableModel consultarLibroAutor(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       
        tabla.addColumn("ID_LIBRO");
        tabla.addColumn("ID_AUTOR");
        tabla.addColumn("ID");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarLibroAutorC(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       
        tabla.addColumn("CATEGORIA");
        tabla.addColumn("TITULO");
        tabla.addColumn("AUTOR");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
// ================= PRESTAMO =================
    public DefaultTableModel consultarPres(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("ID");
        tabla.addColumn("FECHA_DE_PRESTAMO");
        tabla.addColumn("FECHA_DE_DEVOLUCION");
        tabla.addColumn("EJEMPLAR");
        tabla.addColumn("USUARIO");
        tabla.addColumn("MULTA");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarPres67(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("ID");
        tabla.addColumn("FECHA_DE_PRESTAMO");
        tabla.addColumn("FECHA_DE_DEVOLUCION");
        tabla.addColumn("EJEMPLAR");
        tabla.addColumn("USUARIO");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
     public DefaultTableModel consultarPres24(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("ID");
        tabla.addColumn("FECHA_DE_DEVOLUCION");
        tabla.addColumn("EJEMPLAR");
        tabla.addColumn("USUARIO");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarPresInf(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("USUARIO");
        tabla.addColumn("TIPO_USUARIO");
        tabla.addColumn("TITULO");
        tabla.addColumn("AUTOR");
        tabla.addColumn("FECHA_DE_PRESTAMO");
        tabla.addColumn("FECHA_DE_DEVOLUCION");
        
      
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarPresTitulo(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);

    tabla.addColumn("ID_PRESTAMO");
    tabla.addColumn("ID_USUARIO");
    tabla.addColumn("NOMBRE_USUARIO");
    tabla.addColumn("TITULO");
    tabla.addColumn("FECHA_PRESTAMO");
    tabla.addColumn("FECHA_DEVOLUCION");
    tabla.addColumn("ESTADO");
    tabla.addColumn("ID_EJEMPLAR");
    tabla.addColumn("ESTADO_EJEMPLAR");
    tabla.addColumn("DISPONIBILIDAD");

    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

    public DefaultTableModel consultarPresVen(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

        tabla.addColumn("ID");
        tabla.addColumn("USUARIO");
       
        tabla.addColumn("TITULO");
        
        tabla.addColumn("FECHA_DE_PRESTAMO");
        tabla.addColumn("FECHA_DE_DEVOLUCION");
        tabla.addColumn("FECHA_DE_HOY");
        tabla.addColumn("DIAS_VENCIDOS");
        tabla.addColumn("MULTA_A_PAGAR");
        
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    
    // ================= USUARIO =================
    public DefaultTableModel consultarUsuario(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("ID");
        tabla.addColumn("NOMBRE");
        tabla.addColumn("AP_PATERNO");
        tabla.addColumn("AP_MATERNO");
        tabla.addColumn("CORREO");
        tabla.addColumn("ID_TIPO_USER");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarUsuarioInf(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("USUARIO");
        tabla.addColumn("TIPO");
        tabla.addColumn("TITULO");
        tabla.addColumn("CATEGORIA");
        tabla.addColumn("FEDCHA_PRESTAMO");
        tabla.addColumn("FECHA_DEVOLUCION");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarUsuarioInf1(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);
 tabla.addColumn("ID_USUARIO");
       tabla.addColumn("USUARIO");
        tabla.addColumn("AP_PATERNO");
        tabla.addColumn("AM_MATERNO");
        tabla.addColumn("CORREO");
        tabla.addColumn("TIPO_USUARIO");
     tabla.addColumn("TOTAL_PRESTAMOS");
     tabla.addColumn("PRESTAMOS_ACTIVOS");
     tabla.addColumn("PRESTAMOS_DEVUELTOS");
     tabla.addColumn("ULTIMO_PRESTAMOS");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarUsuarioDev(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);

       tabla.addColumn("USUARIO");
        tabla.addColumn("CORREO");
        tabla.addColumn("TITULO");   
        tabla.addColumn("FECHA_DEVOLUCION");
        tabla.addColumn("ESTATUS");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
      // ================= TIPO USUARIO =================
    public DefaultTableModel consultarTipoUsuario(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);
  
        tabla.addColumn("ID_TIPO_USER");
        tabla.addColumn("TIPO");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarTipoUsuarioPer(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);
  
        tabla.addColumn("TIPO_USER");
        tabla.addColumn("USUARIO");
        tabla.addColumn("CORREO");
        tabla.addColumn("TOTAL_PRESTAMOS");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    public DefaultTableModel consultarTipoUsuarioVec(String query) throws IOException {

        DefaultTableModel tabla = new DefaultTableModel();
        String respuesta = solicitudClienteActualizacion(query);
  
        tabla.addColumn("TIPO_USER");
        tabla.addColumn("TITULO");
        tabla.addColumn("VECES_PRESTADAS");
        if (!respuesta.startsWith("CONSULTA")) {
            JOptionPane.showMessageDialog(null, respuesta);
            return tabla;
        }

        String datos = respuesta.replace("CONSULTA", "");
        String[] registros = datos.split("!");

        for (String r : registros) {
            if (!r.isEmpty()) {
                tabla.addRow(r.split("#"));
            }
        }

        return tabla;
    }
    //==================================================
    //=======================CATEGORIA BUSQUEDA===============
    public DefaultTableModel consultarLibrosPorCategoria1(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
    tabla.addColumn("CATEGORIA");
    tabla.addColumn("TITULO");
    tabla.addColumn("AÑO_PUBLICACION");
    tabla.addColumn("EDITORIAL");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
//==================================================
    //=======================LIBRO BUSQUEDA===============
public DefaultTableModel consultarLibrosPorTitulo(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
    tabla.addColumn("TITULO");
    tabla.addColumn("AÑO_PUBLICACION");
    tabla.addColumn("CATEGORIA");
    tabla.addColumn("EDITORIAL");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}


public DefaultTableModel consultarLibroAutor1(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
 tabla.addColumn("CODIGO_LIBRO");
tabla.addColumn("TITULO");
tabla.addColumn("AÑO_PUBLICACION");
tabla.addColumn("CATEGORIA");
tabla.addColumn("EDITORIAL");
tabla.addColumn("AUTOR");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
public DefaultTableModel consultarLibroAutor2(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
tabla.addColumn("CODIGO_LIBRO");
tabla.addColumn("TITULO");
tabla.addColumn("AÑO_PUBLICACION");
tabla.addColumn("CATEGORIA");
tabla.addColumn("EDITORIAL");
tabla.addColumn("AUTOR");
tabla.addColumn("TOTAL_EJEMPLARES");
tabla.addColumn("DISPONIBLES");
tabla.addColumn("PRESTADOS");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
public DefaultTableModel consultarLibroAutor3(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
tabla.addColumn("ID");
tabla.addColumn("CODIGO_LIBRO");
tabla.addColumn("TITULO");
tabla.addColumn("AUTOR");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
public DefaultTableModel consultarLibroAutor31(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
tabla.addColumn("ID");
tabla.addColumn("CODIGO_LIBRO");
tabla.addColumn("AUTOR");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
public DefaultTableModel consultarPres22(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
tabla.addColumn("ID_PRESTAMO");
tabla.addColumn("FECHA_PRESTAMO");
tabla.addColumn("FECHA_DEVOLUCION");
tabla.addColumn("ESTADO");
tabla.addColumn("TITULO");
tabla.addColumn("AUTOR");
tabla.addColumn("USUARIO");
tabla.addColumn("TIPO_USUARIO");
tabla.addColumn("DISPONIBILIDAD");
// Solo procedimiento 2:
//tabla.addColumn("DIAS_RESTANTES");
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

public DefaultTableModel consultarPres223(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
tabla.addColumn("ID_PRESTAMO");
tabla.addColumn("FECHA_PRESTAMO");
tabla.addColumn("FECHA_DEVOLUCION");
tabla.addColumn("ESTADO");
tabla.addColumn("TITULO");
tabla.addColumn("AUTOR");
tabla.addColumn("USUARIO");
tabla.addColumn("TIPO_USUARIO");
tabla.addColumn("DISPONIBILIDAD");
// Solo procedimiento 2:
tabla.addColumn("DIAS_RESTANTES");
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
public DefaultTableModel consultarLibro21(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
tabla.addColumn("TITULO");
tabla.addColumn("AÑO_PUBLICACION");
tabla.addColumn("CATEGORIA");
tabla.addColumn("EDITORIAL");
tabla.addColumn("ESTADO");
tabla.addColumn("DISPONIBILIDAD");
tabla.addColumn("FECHA_ADQUISICION");
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

public DefaultTableModel consultarPresCom(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
tabla.addColumn("ID_PRESTAMO");
tabla.addColumn("FECHA_PRESTAMO");
tabla.addColumn("FECHA_DEVOLUCION");
tabla.addColumn("ESTADO");
tabla.addColumn("ID_EJEMPLAR");
tabla.addColumn("ESTADO_EJEMPLAR");
tabla.addColumn("DISPONIBILIDAD");
tabla.addColumn("CODIGO_LIBRO");
tabla.addColumn("TITULO");
tabla.addColumn("AÑO_PUBLICACION");
tabla.addColumn("CATEGORIA");
tabla.addColumn("EDITORIAL");
tabla.addColumn("AUTOR");
tabla.addColumn("ID_USUARIO");
tabla.addColumn("USUARIO");
tabla.addColumn("CORREO");
tabla.addColumn("TIPO_USUARIO");
tabla.addColumn("DIAS_PRESTAMO");
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}


//==================================================
public DefaultTableModel consultarPres1(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
tabla.addColumn("ID_PRESTAMO");
tabla.addColumn("FECHA_PRESTAMO");
tabla.addColumn("FECHA_DEVOLUCION");
tabla.addColumn("ESTADO");
tabla.addColumn("ID_EJEMPLAR");
tabla.addColumn("TITULO");
tabla.addColumn("AUTOR");
tabla.addColumn("ID_USUARIO");
tabla.addColumn("USUARIO");
tabla.addColumn("TIPO_USUARIO");
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}


    //=======================EDITORIAL BUSQUEDA===============
public DefaultTableModel consultarLibrosPorEditorial(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
    tabla.addColumn("EDITORIAL");
    tabla.addColumn("TITULO");
    tabla.addColumn("CATEGORIA");
    tabla.addColumn("AÑO_PUBLICACION");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

//==================================================
    //=======================PRESTAMO BUSQUEDA===============
public DefaultTableModel consultarPrestamosActivos(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
    tabla.addColumn("NOMBRE_USER");
    tabla.addColumn("TITULO");
    tabla.addColumn("FECHA_PRESTAMO");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

//==================================================
    //=======================AUTOR BUSQUEDA===============
public DefaultTableModel consultarLibrosPorAutor(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  
    tabla.addColumn("NOMBRE_AUTOR");
    tabla.addColumn("TITULO");
    tabla.addColumn("CATEGORIA");
    tabla.addColumn("EDITORIAL");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}

//==================================================
    //=======================EDITORIAL BUSQUEDA===============
public DefaultTableModel consultarLibrosPorEditorial1(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
  tabla.addColumn("EDITORIAL");
    
    tabla.addColumn("TITULO");
    tabla.addColumn("CATEGORIA");
    tabla.addColumn("FECHA_PUBLICACION");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
//==================================================
    //=======================EJEMPLAR BUSQUEDA===============

public DefaultTableModel consultarEjemplar1(String query) throws IOException {

    DefaultTableModel tabla = new DefaultTableModel();
    String respuesta = solicitudClienteActualizacion(query);
 tabla.addColumn("ID_EJEMPLAR");
tabla.addColumn("TITULO");
tabla.addColumn("AUTOR");
tabla.addColumn("CATEGORIA");
tabla.addColumn("EDITORIAL");
tabla.addColumn("ESTADO");
tabla.addColumn("DISPONIBILIDAD");
tabla.addColumn("FECHA_ADQUISICION");
tabla.addColumn("TOTAL_PRESTAMOS");
tabla.addColumn("PRESTAMOS_ACTIVOS");
tabla.addColumn("ULTIMO_PRESTAMO");
    
    if (!respuesta.startsWith("CONSULTA")) {
        JOptionPane.showMessageDialog(null, respuesta);
        return tabla;
    }

    String datos = respuesta.replace("CONSULTA", "");
    String[] registros = datos.split("!");

    for (String r : registros) {
        if (!r.isEmpty()) {
            tabla.addRow(r.split("#"));
        }
    }

    return tabla;
}
    // ================= OPERACIONES =================

    public void ejecutarOperacion(String query) throws IOException {

        String respuesta = solicitudClienteActualizacion(query);

        if (respuesta.startsWith("OPERACION")) {
            JOptionPane.showMessageDialog(null,
                    "Operación realizada. Filas afectadas: "
                    + respuesta.replace("OPERACION", ""));
        } else {
            JOptionPane.showMessageDialog(null, respuesta);
        }
    }
}