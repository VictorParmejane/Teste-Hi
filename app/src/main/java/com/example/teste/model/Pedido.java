package com.example.teste.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity
public class Pedido implements Serializable {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nomeCliente;
    public String dataEntrega;
    public String status;
}