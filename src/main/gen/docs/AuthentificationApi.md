# AuthentificationApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**loginPost**](AuthentificationApi.md#loginPost) | **POST** /login | Connexion de l&#39;utilisateur |


<a id="loginPost"></a>
# **loginPost**
> String loginPost(username, password)

Connexion de l&#39;utilisateur

Traite la soumission du formulaire de connexion et établit une session utilisateur. Utilise l&#39;authentification &#x60;auth-form&#x60;.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.AuthentificationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    AuthentificationApi apiInstance = new AuthentificationApi(defaultClient);
    String username = "username_example"; // String | 
    String password = "password_example"; // String | 
    try {
      String result = apiInstance.loginPost(username, password);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AuthentificationApi#loginPost");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **username** | **String**|  | |
| **password** | **String**|  | |

### Return type

**String**

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Connexion réussie. Le serveur établit une session (cookie). |  -  |
| **401** | Identifiants incorrects. |  -  |

