package com.mycompany.beautystarclinic;

/** Simulated external SMS service used for booking confirmations. */
public class SMSService {
    private String serviceName = "Clinic SMS";
    private String lastPhone;
    private String lastMessage;

    public boolean sendSMS(String phone, String message) {
        if (phone == null || phone.isEmpty()) {
            return false;
        }
        lastPhone = phone;
        lastMessage = message;
        return true;
    }

    public String getServiceName() { return serviceName; }
    public String getLastPhone() { return lastPhone; }
    public String getLastMessage() { return lastMessage; }
}
