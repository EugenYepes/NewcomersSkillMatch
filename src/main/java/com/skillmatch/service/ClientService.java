package com.skillmatch.service;

import com.skillmatch.domain.ClientProgressDTO;
import com.skillmatch.domain.User;
import com.skillmatch.repository.ApplicationRepository;
import com.skillmatch.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class ClientService {
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;

    public ClientService(UserRepository userRepository, ApplicationRepository applicationRepository) {
        this.userRepository = userRepository;
        this.applicationRepository = applicationRepository;
    }

    public List<ClientProgressDTO> getClientProgress() {
        List<ClientProgressDTO> clientProgressList = new ArrayList<>();
        List<User> newcomers = userRepository.findAllNewcomers();
        
        for (User newcomer : newcomers) {
            int appCount = applicationRepository.countByUserId(newcomer.getId());
            clientProgressList.add(new ClientProgressDTO(newcomer, appCount));
        }
        
        return clientProgressList;
    }
}
