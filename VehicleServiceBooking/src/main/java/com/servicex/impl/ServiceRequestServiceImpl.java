package com.servicex.impl;

import com.model.ServiceRequest;
import com.repository.ServiceRequestRepository;
import com.servicex.ServiceRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

    @Autowired
    private ServiceRequestRepository repository;

    @Override
    public ServiceRequest createRequest(ServiceRequest request) {
        return repository.save(request);
    }

    @Override
    public List<ServiceRequest> getAllRequests() {
        return repository.findAll();
    }

    @Override
    public ServiceRequest getRequestById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void deleteRequestById(Long id) {
        repository.deleteById(id);
    }
}
