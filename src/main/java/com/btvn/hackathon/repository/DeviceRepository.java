package com.btvn.hackathon.repository;

import com.btvn.hackathon.model.Device;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class DeviceRepository {
    private Map<Long, Device> data = new HashMap<>();
    private Long idCounter = 1L;

    public List<Device> findAll() {
        return new ArrayList<>(data.values());
    }

    public void save(Device d) {
        if (d.getId() == null) {
            d.setId(idCounter++);
        }
        data.put(d.getId(), d);
    }

    public Device findById(Long id) {
        return data.get(id);
    }

    public void delete(Long id) {
        data.remove(id);
    }




}
