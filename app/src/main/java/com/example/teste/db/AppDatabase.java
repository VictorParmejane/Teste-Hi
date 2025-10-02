package com.example.teste.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.teste.model.Pedido;

@Database(entities = {Pedido.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract PedidoDao pedidoDao();
}