package com.btvn.hackathon.model;

import jakarta.validation.constraints.*;

public class Device {
    private Long id;

    @NotBlank(message = "Tên thiết bị không được trống! ")
    @Size(min = 3, max = 100, message = "Tên phải từ 3 - 100 kí tự ")
    private String deviceName;

    @NotBlank(message = "Tên thương hiệu không được trống! ")
    private String brand;

    @DecimalMin(value = "0", message = " Giá phải >= 0")
    @DecimalMax(value = "10000")
    @NotNull(message = "Giá không được trống! ")
    private Double price;

    private String deviceImage;

    public Device() {
    }

    public Device(Long id, String deviceName, String branch, Double price, String deviceImage) {
        this.id = id;
        this.deviceName = deviceName;
        this.brand = branch;
        this.price = price;
        this.deviceImage = deviceImage;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDeviceImage() {
        return deviceImage;
    }

    public void setDeviceImage(String deviceImage) {
        this.deviceImage = deviceImage;
    }
}
