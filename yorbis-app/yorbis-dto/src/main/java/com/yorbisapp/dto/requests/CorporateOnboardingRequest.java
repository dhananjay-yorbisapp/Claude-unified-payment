package com.yorbisapp.dto.requests;

import com.yorbisapp.entity.CoreEntities.Company;
import com.yorbisapp.entity.CoreEntities.User;

public class CorporateOnboardingRequest {
    private String parkingGuid; // optional: if resuming
    private User customer;
    private Company company;
    private String onboardingDataEncrypted; // pre-encrypted payload (or raw JSON if you want service to encrypt)

    public CorporateOnboardingRequest() {
    }

    public String getParkingGuid() {
        return parkingGuid;
    }

    public void setParkingGuid(String parkingGuid) {
        this.parkingGuid = parkingGuid;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public String getOnboardingDataEncrypted() {
        return onboardingDataEncrypted;
    }

    public void setOnboardingDataEncrypted(String onboardingDataEncrypted) {
        this.onboardingDataEncrypted = onboardingDataEncrypted;
    }
}