/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application.dao;

import java.util.HashSet;
import java.util.Set;
import application.domain.Client;

/**
 *
 * @author fabioperettiguimaraes
 */
public class ClientSetDAO implements IClientDAO{

    private Set<Client> set;
    
    public ClientSetDAO(){
        this.set = new HashSet<>();
    }
    
    @Override
    public Boolean create(Client client) {
        return this.set.add(client);
    }

    @Override
    public Client read(Long cpf) {
        for(Client registeredClient : this.set){
            if(registeredClient.getCPF().equals(cpf)){
                return registeredClient;
            }
        }
        return null;
    }

    @Override
    public void update(Client client) {
        
        if(this.set.contains(client)) {
            for(Client registeredClient : this.set) {
                if(registeredClient.equals(client)) {
                    registeredClient.setName(client.getName());
                    registeredClient.setPhone(client.getPhone());
                    registeredClient.setAddress(client.getAddress());
                    registeredClient.setNumAddress(client.getNumAddress());
                    registeredClient.setCity(client.getCity());
                    registeredClient.setState(client.getState());
                    break;
                }
            }
        }  
    }

    @Override
    public void delete(Long cpf) {
        
        Client foundClient = null;
        for(Client client : this.set){
            if(client.getCPF().equals(cpf)){
                foundClient = client;
                break;
            }
        }
        
        if(foundClient != null) {
            this.set.remove(foundClient);
        }
    }
    
}
