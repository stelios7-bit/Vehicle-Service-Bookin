package com.controller;


import com.model.ServiceRequest;
import com.servicex.ServiceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/requests")

public class ServiceRequestController {

    @Autowired
    private ServiceRequestService requestService;

    @PostMapping
    public ServiceRequest createRequest(@RequestBody ServiceRequest request) {
        return requestService.createRequest(request);
    }

    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public ServiceRequest getRequestById(@PathVariable Long id) {
        return requestService.getRequestById(id);
    }

}
