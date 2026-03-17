package org.example.service;

import org.springframework.stereotype.Service;
import org.example.model.Cliente;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService{

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService(){
        clientes.add(new Cliente(1L, "André Silva", "andre@teste.com", "16 9 8887777"));
        clientes.add(new Cliente(2L, "Luis Silva", "Luzi@teste.com", "16 9 999859l"));
        clientes.add(new Cliente(3L, "Mariana Silva", "Mariana@teste.com", "16 9 8593658"));

    }

    public List<Cliente> listarTodos(){
        return clientes;
    }



    public Cliente adicionar(Cliente cliente){
        Long novoId = (long) (clientes.size() + 1);
        cliente.setId(novoId);
        clientes.add(cliente);
        return cliente;
    }
}
