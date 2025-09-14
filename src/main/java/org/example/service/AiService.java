package org.example.service;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class AiService {
    public static void getEssentialData(String cvContent) throws Exception {
        String formatted = cvContent;


        String body = String.format("{\"model\": \"gemma3:12b\",\"prompt\": \"Wyciągnij z poniższych danych informacje w formacie \"imię, nazwisko, telefon, email\". Jeśli nie jest możliwe ich znalezienie, w miejsce danej informacji wpisz \"brak\": %s}"
                , formatted);

        URL url = new URL("https://localhost:11434/api/generate");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        // Wyślij zapytanie
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes());
        }

        // Zbierz odpowiedź AI (tylko treść, nie cały JSON)
        StringBuilder responseText = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                // każda linia JSON ma klucz "response": "..."
                int idx = line.indexOf("\"response\":");
                if (idx != -1) {
                    String part = line.substring(idx + 12).trim();
                    // usuń początkowy i końcowy cudzysłów oraz ewentualny przecinek
                    part = part.replaceAll("^[\"]|[\"][,]?$", "");
                    responseText.append(part);
                }
            }
        }

        conn.disconnect();

        // Wydrukuj tylko czysty tekst odpowiedzi
        System.out.println("\n=== Odpowiedź AI ===");
        System.out.println(responseText.toString().trim());
    }
}
