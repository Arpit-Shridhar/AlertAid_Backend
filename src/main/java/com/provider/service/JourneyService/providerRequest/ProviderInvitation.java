package com.provider.service.JourneyService.providerRequest;

import com.provider.service.JourneyService.DTO.HelpRequestDTO;
import com.provider.service.JourneyService.DTO.ProviderResponse;
import com.provider.service.JourneyService.ExcaptionClass.ResourceNotFoundException;
import com.provider.service.JourneyService.Model.HelpRequest;
import com.provider.service.JourneyService.Model.HelpRequestProviderInvitation;
import com.provider.service.JourneyService.Model.ServiceProvider;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class ProviderInvitation {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ModelMapper modelMapper;

    public ProviderResponse sendHelpRequestToProvider(HelpRequestDTO dto) {
        String providerUrl = "http://localhost:8082/Invitation";
        Map<String, Object> body = new HashMap<>();
        body.put("user", dto.getUser());
        body.put("latitude", dto.getLatitude());
        body.put("longitude", dto.getLongitude());
        body.put("providerType", dto.getHelpType());
        body.put("problem", dto.getProblem());

        System.out.println("BODY---------------->"+body);

        ResponseEntity<ProviderResponse> responseEntity =
                restTemplate.postForEntity(providerUrl, body, ProviderResponse.class);

        ProviderResponse providerResponse = responseEntity.getBody();

        System.out.println("PROVIDER---------------->"+providerResponse);
        modelMapper.map( providerResponse, HelpRequestProviderInvitation.class);

        // 🟢 If providerResponse is not null, map it
        if (providerResponse != null) {
            return providerResponse;
        } else {
            throw new ResourceNotFoundException("Failed to receive a valid response from provider service");
        }
    }
}