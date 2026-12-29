/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.model;

/**
 *
 * @author Lenovo
 */
// didalam class Qris,cash, dan TF menggunakan prinsip LSP
public class Qris implements PaymentMethod {

    @Override
    public String getName() {
        return "Qris";
    }

}
