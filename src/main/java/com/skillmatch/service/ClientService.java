package com.skillmatch.service;

import com.skillmatch.domain.ClientProgressDTO;
import com.skillmatch.domain.User;
import com.skillmatch.repository.ApplicationRepository;
import com.skillmatch.repository.ApplicationRepositoryImpl;
import com.skillmatch.repository.UserRepository;
import com.skillmatch.repository.UserRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

public class ClientService {
    private UserRepository userRepository;
    private ApplicationRepository applicationRepository;

    public ClientService() {
        this.userRepository = new UserRepositoryImpl();
        this.applicationRepository = new ApplicationRepositoryImpl();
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
