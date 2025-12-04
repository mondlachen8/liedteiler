package com.example.liedteiler_mit_gui;

import org.junit.Test;

import static org.junit.Assert.*;

import songDatenSpeicher.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class SpeicherUnitTest {
    @Test
    public void testSongSpeichern() {
        Speicher speicher=new SongDatenSpeicher();
        String nichtExistDatei="nicht_existierende_Datei";
        String[] songtitel={"Feel Alive","Praise The Lord", "Penny Lane"};
        String[] kuenstler={"Re-Style","Durdenhauer","The Beatles"};
        for (int i=0;i<songtitel.length;i++){
            speicher.songDatenSpeichern(songtitel[i],kuenstler[i],nichtExistDatei);
            String rueckgabeTitel=speicher.getLieblingssong().split(" von ")[0];
            String rueckgabeKuenstler=speicher.getLieblingssong().split(" von ")[1];
            assertTrue(songtitel[i].equals(rueckgabeTitel) && kuenstler[i].equals(rueckgabeKuenstler));
        }
    }
}