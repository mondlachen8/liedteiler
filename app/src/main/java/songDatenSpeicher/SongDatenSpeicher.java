package songDatenSpeicher;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * ist fuer das Speichern des Lieblingssongs zustaendig
 */
public final class SongDatenSpeicher implements Speicher {
    private Song lieblingssong;

    public SongDatenSpeicher(){
        lieblingssong=new Song();
    }

    public SongDatenSpeicher(String titel, String kuenstler){
        this.lieblingssong=new Song(titel, kuenstler);
    }

    /**
     * schreibt den Lieblingssong in eine angegebene Datei
     * @param path
     */
    public boolean writeToFile(String titel, String kuenstler, String path){
        //File path=new File("/Documents");//getApplicationContext().getFilesDir();
        if (titel==null||kuenstler==null){
            return false;
        }
        File datei=new File(path);
        this.lieblingssong=new Song(titel,kuenstler);
        String inhalt=lieblingssong.getTitel()+System.lineSeparator()+lieblingssong.getKuenstler();
        try{
            FileOutputStream writer=new FileOutputStream(datei);
            writer.write(inhalt.getBytes());
            writer.close();
            return true;
        } catch (FileNotFoundException e) {
            //e.printStackTrace();
            return false;
        } catch (IOException e) {
            //e.printStackTrace();
            return false;
        }
    }

    /**
     * liest einen String aus der angegebenen Datei ein
     * @param dateiPfad
     * @return den Inhalt der Datei
     * @throws IOException falls Einlesen nicht erfolgreich
     * @throws FileNotFoundException falls Datei nicht gefunden
     */
    public String readFromFile(String dateiPfad) throws IOException,FileNotFoundException {
        File datei=new File(dateiPfad);
        FileInputStream inputStream= null;
        byte[] inhalt=new byte[(int)datei.length()];
        inputStream = new FileInputStream(datei);
        inputStream.read(inhalt);
        return new String(inhalt);
    }

    @Override
    public boolean songDatenSpeichern(String titel, String kuenstler, String dateiPfad) {
        return writeToFile(titel, kuenstler,dateiPfad);
    }

    @Override
    public String lieblingssongLaden(String dateiPfad) throws IOException, FileNotFoundException {
        return readFromFile(dateiPfad);
    }

    @Override
    public String getLieblingssong() {
        return this.lieblingssong.toString();
    }
}
