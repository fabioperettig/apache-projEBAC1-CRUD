/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package application.domain;
import java.util.Objects;

/**
 *
 * @author fabioperettiguimaraes
 */
public class Client {
    
    private String name;
    private Long cpf;
    private Long phone;
    private String address;
    private Integer numAddress;
    private String city;
    private String state;
    
    //ctor
    public Client(String name, String cpf, String phone,
            String address,String numAddress, String city, String state){
        
        this.name = name;
        this.cpf = Long.valueOf(cpf);
        this.phone = Long.valueOf(phone);
        this.address = address;
        this.numAddress = Integer.valueOf(numAddress);
        this.city = city;
        this.state = state;
        
    }
    
    //getters
    public String getName() {return name;};
    public Long getCPF() {return cpf;};
    public Long getPhone() {return phone;};
    public String getAddress() {return address;};
    public Integer getNumAddress() {return numAddress;};
    public String getCity() {return city;};
    public String getState() {return state;};
    
    //setters
    public void setName(String name){
        this.name = name;
    }
    
    public void setCPF(Long cpf){
        this.cpf = cpf;
    }
    
    public void setPhone(Long phone){
        this.phone = phone;
    }
    
    public void setAddress(String address){
        this.address = address;
    }
    
    public void setNumAddress(Integer numAddress){
        this.numAddress = numAddress;
    }
    
    public void setCity(String city){
        this.city = city;
    }
    
    public void setState(String state){
        this.state = state;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.cpf);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Client other = (Client) obj;
        return Objects.equals(this.cpf, other.cpf);
    }
}
