# Ebac project 001 – CRUD system

A Java-based user management system featuring a Swing graphical interface via Apache NetBeans. It provides full CRUD capabilities, allowing admins to Create, Read, Update, and Delete user data. The project implements the DAO (Data Access Object) pattern to demonstrate decoupled database logic in Java. All this in a user-friendly codeline for easy best understanding.

````
private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
    String name = txtName.getText();
    String cpf = txtCPF.getText();
    String phone = txtPhone.getText();
    String address = txtAddress.getText();
    String number = txtNumAddress.getText();
    String city = txtCity.getText();
    String state = txtState.getText();

    if(!isFlled(name, cpf, phone, address, number, city, state)) {
        JOptionPane.showMessageDialog(null, "There are missing informations.","Warning", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    Client client = new Client(name, cpf, phone, address, number, city, state);
    Boolean isRegistered = this.clientDAO.create(client);

    if(isRegistered) {
        model.addRow(new Object[]{
            client.getName(), client.getCPF(), client.getPhone(),
            client.getAddress(), client.getNumAddress(), client.getCity(), client.getState()
        });
        clearFields();
    } else {
        JOptionPane.showMessageDialog(null,
                "The client is already registered. Check: " + client.getCPF(),
                "ERROR", JOptionPane.INFORMATION_MESSAGE);
        return;
}
````   

---


**👨‍💻 Fabio Peretti Guimarães**  
📘 Projeto EBAC – Módulo 14
🗓️ Fevereiro de 2026