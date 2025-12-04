package songDatenSpeicher;

import androidx.annotation.NonNull;

/**
 * @author Jannik Fraikin (591787)
 * stellt einen Song mithilfe von Titel und Kuenstler dar
 */
public class Song {
    private String titel;
    private String kuenstler;

    /**
     * erzeugt den Beispielsong
     * Alle meine Entchen
     * von Volkslied
     */
    public Song(){
        titel="Alle meine Entchen";
        kuenstler="Volkslied";
    }

    /**
     * erstellt einen Song mit titel und kuenstler
     * @param titel
     * @param kuenstler
     * @throws IllegalArgumentException
     */
    public Song(String titel, String kuenstler)throws IllegalArgumentException{
        if (titel==null){
           throw new IllegalArgumentException("Der Titel muss angegeben werden!");
        }
        if (kuenstler==null){
            throw new IllegalArgumentException("Der Kuenstler muss angegeben werden!");
        }
        this.titel=titel;
        this.kuenstler=kuenstler;
    }

    /**
     * gibt den Titel des Songs zurueck
     * @return
     */
    public String getTitel(){
        return titel;
    }

    /**
     * gibt den Kuenstler des Songs zurueck
     * @return
     */
    public String getKuenstler(){
        return kuenstler;
    }

    /**
     * gibt den Song in String-Darstellung zurueck
     * @return
     */
    @Override
    public String toString(){
        return titel+" von "+kuenstler;
    }
}
