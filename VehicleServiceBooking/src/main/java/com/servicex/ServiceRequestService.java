package com.servicex;

import com.model.ServiceRequest;
import java.util.List;

public interface ServiceRequestService {
    ServiceRequest createRequest(ServiceRequest request);
    List<ServiceRequest> getAllRequests();
    ServiceRequest getRequestById(Long id);
    void deleteRequestById(Long id);
}
