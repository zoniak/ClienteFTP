import org.apache.commons.net.ftp.FTPClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class AppFTP {

    public static void main(String[] args) {

        //Ip servidor oracle cloud
        String server = "80.225.190.216";
        int port = 21;
        //Este es el usuario y contraseña que os he creado para este ejercicio
        String user = "alumno";
        String pass = "alumno";
        String remoteFilePath = "/ftp/datos/alumno.json"; // Ruta archivo de prueba para comprobar que funciona
        //El archivo del blooket es "/ftp/datos/blooket.csv"

        //Cliente FTP
        FTPClient ftpClient = new FTPClient();

        try {
            // 1. Conexión y Login
            ftpClient.connect(server, port);
            boolean login = ftpClient.login(user, pass);

            if (login) {
                System.out.println("Conectado al servidor FTP de Oracle Cloud.");

                // 2. CONFIGURACIÓN CRÍTICA: Modo Pasivo y tipo de archivoç
                /*
                sin esto, el servidor intentará abrir una conexión de vuelta a su ordenador de clase,
                y el firewall del instituto lo bloqueará.
                En modo pasivo, es el cliente el que abre todos los canales.
                 */
                ftpClient.enterLocalPassiveMode();
                ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);

                // 3. Obtener el archivo como Stream
                /*
                Respecto a retrieveFileStream:
                Es más eficiente que descargar el archivo a disco (retrieveFile()),
                ya que procesamos los datos directamente en la memoria RAM de la aplicación.
                 */
                try (InputStream inputStream = ftpClient.retrieveFileStream(remoteFilePath)) {
                    if (inputStream == null) {
                        System.err.println("No se pudo encontrar el archivo: " + remoteFilePath);
                    } else {
                        // 4. Parsear el JSON directamente desde el Stream
                        ObjectMapper mapper = new ObjectMapper();
                        // Asumiendo que el JSON tiene campos "modulo" y "curso"
                        DatosEjercicio datos = mapper.readValue(inputStream, DatosEjercicio.class);

                        System.out.println("\n--- Datos recibidos ---");
                        System.out.println("Módulo: " + datos.getModulo());
                        System.out.println("Curso: " + datos.getCurso());
                    }
                }

                // Cerrar sesión
                ftpClient.logout();
            } else {
                System.err.println("Usuario o contraseña incorrectos.");
            }

        } catch (Exception ex) {
            System.err.println("Error: " + ex.getMessage());
            ex.printStackTrace();
        } finally {
            try {
                if (ftpClient.isConnected()) {
                    ftpClient.disconnect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

// Clase POJO para Jackson
class DatosEjercicio {
    private String modulo;
    private String curso;
    private String ejercicio;

    // Getters y Setters (Necesarios para Jackson)
    public String getModulo() { return modulo; }
    public void setModulo(String modulo) { this.modulo = modulo; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
    public String getEjercicio() { return ejercicio; }
    public void setEjercicio(String ejercicio) { this.ejercicio = ejercicio; }
}