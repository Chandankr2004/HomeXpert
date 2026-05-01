package com.homexpert.service;

import com.homexpert.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ServiceService {
    
    @Autowired
    private ServiceRepository serviceRepository;
    
    public List<com.homexpert.entity.Service> findAllActiveServices() {
        return serviceRepository.findByIsActiveTrue();
    }
    
    public List<com.homexpert.entity.Service> findAll() {
        return serviceRepository.findAll();
    }
    
    public Optional<com.homexpert.entity.Service> findById(Long id) {
        return serviceRepository.findById(id);
    }
    
    public Optional<com.homexpert.entity.Service> findByName(String name) {
        return serviceRepository.findByName(name);
    }
    
    public com.homexpert.entity.Service save(com.homexpert.entity.Service service) {
        return serviceRepository.save(service);
    }
    
    public void deleteById(Long id) {
        serviceRepository.deleteById(id);
    }
    
    public void initializeDefaultServices() {
        if (serviceRepository.count() == 0) {
            String[][] services = {
                {"Plumber", "Pipe leakage, tap repair, water heater installation", "fa fa-wrench"},
                {"Electrician", "Switch, fan, wiring, electrical repairs", "fa fa-bolt"},
                {"Painter", "Room painting, wall design, interior painting", "fa fa-paint-brush"},
                {"AC Repair", "AC repair, installation, maintenance", "fa fa-snowflake-o"},
                {"Home Cleaning", "Deep cleaning, regular cleaning, move-in/out cleaning", "fa fa-home"},
                {"Carpenter", "Doors, furniture, wooden repairs", "fa fa-hammer"},
                {"Glass & Window Repair", "Window repair, glass replacement", "fa fa-window-maximize"},
                {"CCTV & Security", "CCTV installation, security setup", "fa fa-video-camera"},
                {"WiFi / Router Setup", "WiFi installation, router configuration", "fa fa-wifi"},
                {"Interior Small Fixes", "Small interior repairs and fixes", "fa fa-tools"}
            };
            
            for (String[] serviceData : services) {
                com.homexpert.entity.Service service = new com.homexpert.entity.Service();
                service.setName(serviceData[0]);
                service.setDescription(serviceData[1]);
                service.setIconClass(serviceData[2]);
                service.setIsActive(true);
                serviceRepository.save(service);
            }
        }
    }
}
