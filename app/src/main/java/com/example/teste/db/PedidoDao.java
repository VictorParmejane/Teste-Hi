package com.example.teste.db;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.teste.model.Pedido;

import java.util.List;

@Dao
public interface PedidoDao {
    @Query("SELECT * FROM Pedido")
    List<Pedido> getAll();

    @Insert
    void insert(Pedido pedido);

    @Update
    void update(Pedido pedido);
}