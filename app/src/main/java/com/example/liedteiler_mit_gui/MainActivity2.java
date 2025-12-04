package com.example.liedteiler_mit_gui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import songDatenSpeicher.*;

public class MainActivity2 extends AppCompatActivity {

    private WebView webView;
    private String urlBasisGoogle="https:/www.google.com/search?q=";
    private String urlBasisSpotify="https://open.spotify.com/search/results/";
    private String titel;//=Song.getLieblingstitel();
    private String suchbegriffGoogle;
    private String suchbegriffSpotify;
    private String urlGoogle;
    private String urlSpotify;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.web), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        String song=getIntent().getStringExtra("gespeicherterSong");
        titel=song.split(" von ")[0];
        titel=titel.replaceAll(" ","+");//%20
        suchbegriffGoogle=titel+"+"+song.split(" von ")[1];
        suchbegriffSpotify=titel+"%20"+song.split(" von ")[1];
        urlGoogle=urlBasisGoogle+suchbegriffGoogle;
        urlSpotify=urlBasisSpotify+suchbegriffSpotify;


        findViewById(R.id.spotify).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Uri webpage = Uri.parse(urlSpotify);
                Intent intent = new Intent(Intent.ACTION_VIEW, webpage);
                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });

        findViewById(R.id.zurueck).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity2.this,MainActivity.class);
                startActivity(intent);
            }
        });
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        webView=(WebView) findViewById(R.id.webview);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.loadUrl(urlGoogle);
    }

}