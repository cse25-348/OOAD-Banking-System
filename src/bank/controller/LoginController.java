package bank.controller;

import bank.model.Bank;
import bank.model.Customer;
import bank.view.LoginView;
import java.util.function.Consumer;

public class LoginController {
    
    private final Bank bank;
    private final LoginView view;
    private final Consumer <Customer> onSuccess;

    public LoginController(Bank bank, LoginView view, Consumer<Customer> onSuccess) {
        this.bank = bank;
        this.view = view;
        this.onSuccess = onSuccess;
        view.setOnLogin(this::handleLogin);
    }

    private void handleLogin() {
        String username = view.getCustomerId();
        String password = view.getPassword();
        if (username.isEmpty() || password.isEmpty()) {
            view.showMessage("Please enter your username and password");
            return;
        }
        Customer customer = bank.login(username, password);
        if (customer == null) {
            view.showMessage("Invalid username or password");
        } else {
            onSuccess.accept(customer);
        }
    }
}