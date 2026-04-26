package com.btvn.hackathon.service;

import com.btvn.hackathon.model.Device;
import com.btvn.hackathon.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {
    @Autowired
    private DeviceRepository repo;

    public List<Device> search(String keyword, String brand) {
        return repo.findAll().stream()
                .filter(p -> (keyword == null ||
                        p.getDeviceName().toLowerCase().contains(keyword.toLowerCase())))
                .filter(p -> (brand == null || brand.isEmpty() ||
                        p.getBrand().equalsIgnoreCase(brand)))
                .toList();
    }

    public void save(Device device) {
        repo.save(device);
    }

    public Device findById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.delete(id);
    }




}
