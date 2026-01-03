package com.designpatterns;

import java.util.UUID;

/** Problematic Code */
/* ApiRequest req = new ApiRequest();
req.setAuthToken(loadToken());
req.setCorrelationId(UUID.randomUUID().toString());
req.setLocale("en_IN");
req.setTimeZone("Asia/Kolkata");
req.setClientVersion("v3");
// repeated in many modules
*/

class ApiRequest implements Cloneable {
    private String authToken;
    private String correlationId;
    private String locale;
    private String timeZone;
    private String clientVersion;
    private String payload;

    public ApiRequest(String authToken, String locale, String timeZone, String clientVersion) {
        this.authToken = authToken;
        this.correlationId = UUID.randomUUID().toString();
        this.locale = locale;
        this.timeZone = timeZone;
        this.clientVersion = clientVersion;
    }

    @Override
    public ApiRequest clone() {
        try {
            ApiRequest copy = (ApiRequest) super.clone();
            copy.correlationId = UUID.randomUUID().toString();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}



public class Prototype_Apirequest {

	public static void main(String[] args) {
	ApiRequest base = new ApiRequest("AUTH-123", "en_IN", "Asia/Kolkata", "v3");

	ApiRequest orderReq = base.clone();
	orderReq.setPayload("{orderId: 101}");

	ApiRequest paymentReq = base.clone();
	paymentReq.setPayload("{paymentId: 555}");
	
	//Use ApiRequest object in API Calls
	// Using ApiRequest objects in API calls
    ApiClient client = new ApiClient();

    String orderResponse = client.post("/orders/create", orderReq);
    System.out.println("Order API Response: " + orderResponse);

    String paymentResponse = client.post("/payments/initiate", paymentReq);
    System.out.println("Payment API Response: " + paymentResponse);

	}
}

class ApiClient {
    public String post(String path, ApiRequest request) {

        System.out.println("Calling API: " + path);

        return "Success"; 
    }
}


