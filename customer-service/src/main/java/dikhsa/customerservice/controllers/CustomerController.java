package dikhsa.customerservice.controllers;

import dikhsa.customerservice.entites.Customer;
import dikhsa.customerservice.services.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CustomerController {
    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/customers")
    public Iterable<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
    @GetMapping("/customer/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }
    @PostMapping("/customers")
    public void saveCustomer(@RequestBody Customer customer) {
        customerService.saveCustomer(customer);
    }
    @DeleteMapping("/customer/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }
}
