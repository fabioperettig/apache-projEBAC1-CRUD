/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package application.dao;
import application.domain.Client;

/**
 *
 * @author fabioperettiguimaraes
 */
public interface IClientDAO {
    
    public Boolean create(Client client);
    public Client read(Long cpf);
    public void update(Client client);
    public void delete(Long cpf);
    
}
