package com.example.openfeature.controller;

import dev.openfeature.sdk.Client;
import dev.openfeature.sdk.OpenFeatureAPI;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/")
@Slf4j
@RequiredArgsConstructor
public class EmployeeController {

    private final OpenFeatureAPI openFeatureAPI;

    @GetMapping("employee")
    public ResponseEntity<String> getEmployeeName() {
        final Client openFeatureClient = openFeatureAPI.getClient();
        log.info("Getting employee name");
        if(openFeatureClient.getBooleanValue("is-onboarding", false)) {
            return ResponseEntity.ok("Hello Employee");
        } else {
            return ResponseEntity.ok("Bye Employee");
        }


    }
}
