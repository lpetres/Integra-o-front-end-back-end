package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class AddressController {

    private List<Address> addresses = new ArrayList<>();

    public AddressController() {
        addresses.add(
                new Address(
                        "38400-100",
                        "Rua A",
                        "Centro",
                        "Uberlândia"
                )
        );
    }

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello World!";
    }

    @GetMapping("/address")
    public List<Address> getAddresses() {
        return addresses;
    }

    @GetMapping("/address/{cep}")
    public ResponseEntity<Address> getAddress(
            @PathVariable String cep
    ) {

        for (Address address : addresses) {
            if (address.getCep().equals(cep)) {
                return ResponseEntity.ok(address);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/address")
    public ResponseEntity<Address> addAddress(
            @RequestBody Address address
    ) {

        addresses.add(address);

        return ResponseEntity.ok(address);
    }

    @DeleteMapping("/address/{cep}")
    public ResponseEntity<Void> deleteAddress(
            @PathVariable String cep
    ) {

        for (Address address : addresses) {

            if (address.getCep().equals(cep)) {
                addresses.remove(address);
                return ResponseEntity.ok().build();
            }
        }

        return ResponseEntity.notFound().build();
    }
}