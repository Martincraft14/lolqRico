import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Main {
    private static TrayIcon trayIcon;

    public static void main(String[] args) throws IOException, InterruptedException, AWTException {
        String referencia = LlamadaHTTP();
        inicializarTray();
        int pinga = 0;
        if(referencia == null){
            System.out.println("Algo salio mal, avisen a el programador jefe, puta puta puta puta MADRE MARGE,,,,,,, SI VES ESTO ALGO SALIO MAL, PD: RAMON ENVIAME UNA FOTO DE TUS PIES UWU");
            return;
        }
        while(pinga <= 4){

            Thread.sleep(1 * 60 * 1000);

            String actual= LlamadaHTTP();

            if(!actual.equals(referencia)){
                notificar("PINGA");
                referencia = actual;
            }else{
                System.out.println("nada cambio");
            }
            pinga++;
        }





    }


    public static String LlamadaHTTP() throws IOException {

        //URL url = new URL ("https://www.sanidad.gob.es/servCiudadanos/oposicionesConcursos/ofertasEmpleo/personalFuncionario/2025/etgoa.htm");
        URL url = new URL ("http://localhost:8000/test.html");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("HEAD");

        int responseCode = connection.getResponseCode();
        System.out.println("Código de respuesta: " + responseCode);

        String lastModified = connection.getHeaderField("Last-Modified");

        System.out.println(lastModified);
        connection.disconnect();

        return lastModified;
    }

    public static void inicializarTray() throws AWTException {
        if (!SystemTray.isSupported()) {
            System.out.println("SystemTray no soportado en este sistema.");
            return;
        }

        // Icono generado por código (16x16, un cuadrado azul).
        // Si prefieres un .png, usa ImageIO.read(new File("icono.png"))
        BufferedImage img = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(Color.BLUE);
        g.fillRect(0, 0, 16, 16);
        g.dispose();

        trayIcon = new TrayIcon(img, "Vigilante Sanidad");
        trayIcon.setImageAutoSize(true);
        SystemTray.getSystemTray().add(trayIcon);
    }

    // Llamar cuando detectes el cambio
    public static void notificar(String mensaje) {
        if (trayIcon != null) {
            trayIcon.displayMessage("¡Página actualizada!", mensaje, TrayIcon.MessageType.INFO);
        } else {
            // Fallback por si el tray no está disponible
            System.out.println("[NOTIFICACIÓN] " + mensaje);
        }
    }
}


