package org.example.de_004.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.web.multipart.MultipartFile;

public class DeviceDTO {
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    private String deviceName;

    @NotBlank(message = "Thương hiệu không đucợ đẻ trống")
    private String brand;

    @NotNull(message = "Giá không được để trống")
    @Min(value = 1, message = "Giá phải lớn 0")
    private Double price;


    private MultipartFile avatar;

    private String oldImage;

    public DeviceDTO() {
    }

    public DeviceDTO(Long id, String deviceName, String brand, Double price, MultipartFile avatar, String oldImage) {
        this.id = id;
        this.deviceName = deviceName;
        this.brand = brand;
        this.price = price;
        this.avatar = avatar;
        this.oldImage = oldImage;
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

    public MultipartFile getAvatar() {
        return avatar;
    }

    public void setAvatar(MultipartFile avatar) {
        this.avatar = avatar;
    }

    public String getOldImage() {
        return oldImage;
    }

    public void setOldImage(String oldImage) {
        this.oldImage = oldImage;
    }
}
