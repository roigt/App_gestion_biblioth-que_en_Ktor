# UiApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**displayBookGet**](UiApi.md#displayBookGet) | **GET** /displayBook | Afficher la page des livres |


<a id="displayBookGet"></a>
# **displayBookGet**
> displayBookGet()

Afficher la page des livres

Affiche la page de listing des livres. Le contenu varie en fonction du rôle de l&#39;utilisateur. Incrémente un compteur dans la session.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.UiApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    UiApi apiInstance = new UiApi(defaultClient);
    try {
      apiInstance.displayBookGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling UiApi#displayBookGet");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: text/html

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Contenu HTML de la page des livres. &#x60;affichageLivre.html&#x60; pour les ADMINs. &#x60;readerAffichageLivre.html&#x60; pour les READERs. |  -  |
| **401** | Non autorisé. |  -  |

