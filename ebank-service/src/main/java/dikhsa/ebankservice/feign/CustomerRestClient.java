package dikhsa.ebankservice.feign;

import dikhsa.ebankservice.model.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service",  path = "/api")
public interface CustomerRestClient {
    @GetMapping("/customer/{id}")
    @CircuitBreaker(name = "customer-service", fallbackMethod = "getCustomerByIdFallback")
    Customer getCustomerById(@PathVariable Long id);
    default Customer getCustomerByIdFallback(Long id, Exception e){
        return new Customer(id, "availible", "availible");
    }

    @GetMapping("/customers")
    Iterable<Customer> allCustomers();
}
