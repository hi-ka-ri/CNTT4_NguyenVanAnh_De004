package org.example.de_004.model;

public class Device {
    private Long id;
    private String deviceName;
    private String brand;
    private Double price;
    private String deviceImage;

    public Device() {
    }

    public Device(Long id, String deviceName, String brand, Double price, String deviceImage) {
        this.id = id;
        this.deviceName = deviceName;
        this.brand = brand;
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
