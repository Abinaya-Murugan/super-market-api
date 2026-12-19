package com.superMarket.superMarket.service;

import com.superMarket.superMarket.model.Manager;
import com.superMarket.superMarket.repo.MangerRepository;

public class ManagerService {

    MangerRepository mangerRepository;

    ManagerService (MangerRepository mangerRepository){
        this.mangerRepository = mangerRepository;
    }

    Iterable<Manager> getAllManagers(){
        return mangerRepository.findAll();
    }

    Iterable<Manager> getManagerById(Long managerId){
        return mangerRepository.findAll().stream().filter(manager -> manager.getManagerId().equals(managerId)).toList();
    }

    Manager createManager(Manager manager){
        return mangerRepository.save(manager);
    }

}
