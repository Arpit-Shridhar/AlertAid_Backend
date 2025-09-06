package com.provider.service.JourneyService.Service;

import com.provider.service.JourneyService.DTO.HelpRequestDTO;
import com.provider.service.JourneyService.DTO.ProviderResponse;
import com.provider.service.JourneyService.DTO.ResponseToUser;
import com.provider.service.JourneyService.Model.*;
import com.provider.service.JourneyService.ModelConverter.DataTransfer;
import com.provider.service.JourneyService.Repo.HelpRequestRepository;
import com.provider.service.JourneyService.Repo.ServiceProviderRepository;
import com.provider.service.JourneyService.Repo.UserRepository;
import com.provider.service.JourneyService.constent.HelpRequestStatus;
import com.provider.service.JourneyService.providerRequest.ProviderInvitation;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class HelpRequestService {

    @Autowired
    private ServiceProviderRepository providerRepository;
    @Autowired
    private HelpRequestRepository helpRequestRepository;

    @Autowired
    ServiceProviderRepository serviceProviderRepository;

    @Autowired
    private ProviderInvitation providerInvitation;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private DataTransfer dataTransfer;

    @Autowired
    private UserRepository userRepository;

    // Helper for calculating distance between points (Haversine)


    public ResponseToUser createRequest(HelpRequestDTO dto) {
        // 1. Map DTO to entity (simplified, here for FUEL example)

        HelpRequest request = dataTransfer.dataTransfer(dto);
        request.setCreatedTime(LocalDateTime.now());
        request.setStatus(HelpRequestStatus.REQUESTED);

        ProviderResponse providerRespond = providerInvitation.sendHelpRequestToProvider(dto);

        System.out.println("RESOPND------------------------->"+providerRespond);

        ServiceProvider provider = serviceProviderRepository.findByIdAndName(providerRespond.getProviderId(), providerRespond.getName());
        request.setAssignedProvider(provider);
        request.setStatus(providerRespond.getStatus());
        HelpRequest helpRequest = helpRequestRepository.save(request);
        // 4. Save and return

        ResponseToUser response = new ResponseToUser();
        response.setProviderResponse(providerRespond);
        response.setCreatedTime(request.getCreatedTime());

        return response;
    }


}

