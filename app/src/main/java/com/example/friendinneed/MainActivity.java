package com.example.friendinneed;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Ensure activity_main.xml exists and is error-free

        // WebView to load HTML modules
        WebView webView = findViewById(R.id.webView);
        webView.setWebViewClient(new WebViewClient()); // Prevent opening in external browser
        webView.getSettings().setJavaScriptEnabled(true); // Enable JavaScript if needed

        // Button to navigate to User Authentication HTML
        Button authButton = findViewById(R.id.auth_button);
        authButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/index.html"); // Load the HTML file from assets
            }
        });

        // Button to navigate to Menu after successful login
        Button menuButton = findViewById(R.id.menu_button);
        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/menu.html"); // Load the menu.html after login
            }
        });

        // Buttons to navigate to other modules, hidden initially
        Button dashboardButton = findViewById(R.id.dashboard_button);
        dashboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/dashboard.html"); // Load the HTML file from assets
            }
        });

        Button studyMaterialButton = findViewById(R.id.study_material_button);
        studyMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/study_material.html"); // Load the HTML file from assets
            }
        });

        Button paymentButton = findViewById(R.id.payment_button);
        paymentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/payment.html"); // Load the HTML file from assets
            }
        });

        Button communicationButton = findViewById(R.id.communication_button);
        communicationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/communication.html"); // Load the HTML file from assets
            }
        });

        Button cabCompanionButton = findViewById(R.id.cab_companion_button);
        cabCompanionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/cab_companion.html"); // Load the HTML file from assets
            }
        });

        Button lostAndFoundButton = findViewById(R.id.lost_and_found_button);
        lostAndFoundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/lost_and_found.html"); // Load the HTML file from assets
            }
        });

        Button feedbackButton = findViewById(R.id.feedback_button);
        feedbackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                webView.loadUrl("file:///android_asset/feedback.html"); // Load the HTML file from assets
            }
        });
    }
}
