package com.example.liedteiler_mit_gui;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;

import songDatenSpeicher.*;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link StartFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class StartFragment extends Fragment {

    private View view;
    private TextView grossText;
    private EditText titel;
    private EditText kuenstler;

    private String dateiname="/Lieblingssong.txt";
    /**
     * Pfadangabe zur Datei, in der der Lieblingssongs gespeichert wird
     */
    private final String path= Environment.getExternalStorageDirectory().getAbsolutePath()+dateiname;

    //private Speicher speicher;

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public StartFragment() {
        // Required empty public constructor
        super(R.layout.fragment_start);
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment StartFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static StartFragment newInstance(String param1, String param2) {
        StartFragment fragment = new StartFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_start, container, false);

        String speicherErlaubnisText="Zugriff auf Geräte-Speicher nötig!"+System.lineSeparator()
                +"(damit dein Lieblingssong gespeichert werden kann)";
        Toast speicherErlaubnis=Toast.makeText(getActivity(), speicherErlaubnisText,Toast.LENGTH_SHORT);
        speicherErlaubnis.show();

        grossText=view.findViewById(R.id.textView);

        view.findViewById(R.id.Laden).setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                String lieblingssong= null;
                try {
                    //lieblingssong = speicher.lieblingssongLaden(path);
                    lieblingssong=((MainActivity)getActivity()).lieblingssongLaden(path);
                    String[] teile=lieblingssong.split(System.lineSeparator());
                    //speicher.songDatenSpeichern(teile[0],teile[1],path);
                    ((MainActivity)getActivity()).speichern(teile[0],teile[1],path);
                    String ausgabe="Dein Lieblingssong war zuletzt:"+System.lineSeparator()+((MainActivity)getActivity()).getLieblingssong()+System.lineSeparator()
                            +"Wenn das nicht mehr aktuell ist,"+System.lineSeparator()+"gib doch die neuen Daten ein:";
                    grossText.setText(ausgabe);
                } catch (IOException e) {
                    Toast tmp=Toast.makeText(getActivity(),"Das Einlesen hat leider nicht geklappt.",Toast.LENGTH_SHORT);
                    tmp.show();
                }

            }
        });

        titel=view.findViewById(R.id.editTextText);
        if(titel==null){
            Toast tmp=Toast.makeText(getActivity(),"Titelfeld null",Toast.LENGTH_SHORT);
            tmp.show();
        }
        kuenstler=view.findViewById(R.id.editTextText2);
        if(titel==null){
            Toast tmp=Toast.makeText(getActivity(),"Kuenstler" +
                    "feld null",Toast.LENGTH_SHORT);
            tmp.show();
        }
        view.findViewById(R.id.speichern).setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {

                try {
                    String t = titel.getText().toString().trim();
                    if (t == null) {
                        Toast tmp = Toast.makeText(getActivity(), "Titel null", Toast.LENGTH_SHORT);
                        tmp.show();
                    }
                    String k = kuenstler.getText().toString().trim();
                    if (k == null) {
                        Toast tmp = Toast.makeText(getActivity(), "Kuenstler null", Toast.LENGTH_SHORT);
                        tmp.show();
                    }
                } catch (Exception e) {
                    String s = e.getMessage();
                    Toast tmp = Toast.makeText(getActivity(), s, Toast.LENGTH_LONG);
                    tmp.show();
                }
                assert getActivity() != null;
                if(((MainActivity) getActivity()).speichern(titel.getText().toString().trim(),
                        kuenstler.getText().toString().trim(), path)){
                    Toast gespeichert = Toast.makeText(getActivity(), "In Datei geschrieben", Toast.LENGTH_SHORT);
                    gespeichert.show();
                }else{
                    String ausgabe="@string/SatzMitX";
                    Toast nichtGespeichert=Toast.makeText(getActivity(),ausgabe,Toast.LENGTH_SHORT);
                    nichtGespeichert.show();
                }
                /*if (speicher.songDatenSpeichern(titel.getText().toString().trim(),kuenstler.getText().toString().trim(),path)){
                    Toast gespeichert=Toast.makeText(getActivity(),"In Datei geschrieben",Toast.LENGTH_SHORT);
                    gespeichert.show();
                }else{
                    String ausgabe="@string/SatzMitX";
                    Toast nichtGespeichert=Toast.makeText(getActivity(),ausgabe,Toast.LENGTH_SHORT);
                    nichtGespeichert.show();
                }*/
                //String speicherBestaetigung=speicher.getLieblingssong()+System.lineSeparator()+"gespeichert.";
                String speicherBestaetigung=((MainActivity)getActivity()).getLieblingssong()+System.lineSeparator()+"gespeichert.";
                Toast gespeichertToast=Toast.makeText(getActivity(),
                        speicherBestaetigung,
                        Toast.LENGTH_SHORT);
                gespeichertToast.show();
            }
        });
        view.findViewById(R.id.recherche).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(getActivity(), MainActivity2.class);
                intent.putExtra("gespeicherterSong",((MainActivity)getActivity()).getLieblingssong());
                startActivity(intent);
            }
        });

        return view;
    }

    /**
     * gibt eine Ausgabe auf dem Bildschirm aus; <br>
     * ...als Reaktion auf das Schuetteln des Geraets, das als Tanzen interpretiert wird
     */
    public void aufTanzReagieren(){
        String ausgabe="Du hast gerade zu "+System.lineSeparator()+ ((MainActivity)getActivity()).getLieblingssong()+" getanzt."
                +System.lineSeparator()+"In einer folgenden Version dieser App "+System.lineSeparator()+"soll dieser Song per Bluetooth geteilt werden."
                +System.lineSeparator()+"Jetzt empfehle ich erstmal, den Song"+System.lineSeparator()+"von Angesicht zu Angesicht weiter zu empfehlen.";
        grossText.setText(ausgabe);
        //((TextView)view.findViewById(R.id.textView)).setText(ausgabe);
    }
}