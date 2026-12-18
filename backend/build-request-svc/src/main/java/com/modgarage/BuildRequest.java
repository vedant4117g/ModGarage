package com.modgarage;

import jakarta.persistence.*;

@Entity
@Table(name = "build_requests")
public class BuildRequest {

    @Id
    private String buildId;
    private String customerName;
    private String phone;
    private String carId;
    private String modIds;
    private String status;

    public BuildRequest() {}

    public String getBuildId() { return buildId; }
    public void setBuildId(String buildId) { this.buildId = buildId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }

    public String getModIds() { return modIds; }
    public void setModIds(String modIds) { this.modIds = modIds; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
