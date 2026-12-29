/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.repository;

/**
 *
 * @author Lenovo
 */
import com.mycompany.model.Payment;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

import org.json.JSONObject;

public class ApiPaymentRepository implements PaymentRepository {

    private final String BASE_URL
            = "http://localhost:8080/api/payments";

    private final HttpClient client = HttpClient.newHttpClient();

    @Override
    public void save(Payment payment) {
        try {
            JSONObject json = new JSONObject();

            json.put("customerName", payment.getNamaCus());
            json.put("amount", payment.getAmount());
            json.put("paymentMethod", payment.getPaymentMethod());
            json.put("status", payment.getStatus());

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(
                            json.toString()))
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            checkResponse(response.statusCode());

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal mengirim pembayaran: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Payment> findAll() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            checkResponse(response.statusCode());

            JSONArray array = new JSONArray(response.body());
            List<Payment> payments = new ArrayList<>();

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                Payment payment = new Payment(
                        obj.getInt("id"),
                        obj.getString("customerName"),
                        obj.getDouble("amount"),
                        obj.getString("paymentMethod"),
                        obj.getString("status")
                );

                payments.add(payment);
            }

            return payments;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal mengambil pembayaran: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteById(int id) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + id))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            checkResponse(response.statusCode());

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal menghapus pembayaran: " + e.getMessage(), e);
        }
    }

    @Override
    public void deleteAll() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .DELETE()
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString());

            checkResponse(response.statusCode());

        } catch (Exception e) {
            throw new RuntimeException(
                    "Gagal mereset pembayaran: " + e.getMessage(), e);
        }
    }

    private void checkResponse(int statusCode) {
        if (statusCode < 200 || statusCode >= 300) {
            throw new RuntimeException(
                    "Backend mengembalikan HTTP " + statusCode);
        }
    }
}
