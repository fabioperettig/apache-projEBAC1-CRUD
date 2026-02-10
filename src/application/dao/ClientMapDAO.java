/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application.dao;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import application.domain.Client;
import javax.swing.JOptionPane;


/**
 *
 * @author fabioperettiguimaraes
 */
public class ClientMapDAO implements IClientDAO {
    
    private Map<Long, Client> map;
    
    public ClientMapDAO() {
        map = new TreeMap<>();
    }

    @Override
    public Boolean create(Client client) {
        if(map.containsKey(client.getCPF())){
            return false;
        }
        
        map.put(client.getCPF(), client);
        return true;
    }

    @Override
    public Client read(Long cpf) {
        return this.map.get(cpf);
    }

    @Override
    public void update(Client client) {
        Client registeredClient = map.get(client.getCPF());
        
        registeredClient.setName(client.getName());
        registeredClient.setPhone(client.getPhone());
        registeredClient.setAddress(client.getAddress());
        registeredClient.setNumAddress(client.getNumAddress());
        registeredClient.setCity(client.getCity());
        registeredClient.setState(client.getState());
        
    }

    @Override
    public void delete(Long cpf) {
      Client registeredClient = map.get(cpf);
      map.remove(registeredClient.getCPF(), registeredClient);
    } 
    
}
