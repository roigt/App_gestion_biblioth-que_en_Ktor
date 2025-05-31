# TestsApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**showTestsGet**](TestsApi.md#showTestsGet) | **GET** /show-tests | Rediriger vers le rapport de tests |


<a id="showTestsGet"></a>
# **showTestsGet**
> showTestsGet()

Rediriger vers le rapport de tests

Redirige vers la page principale du rapport de tests (&#x60;/tests-report/index.html&#x60;).

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.TestsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    TestsApi apiInstance = new TestsApi(defaultClient);
    try {
      apiInstance.showTestsGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling TestsApi#showTestsGet");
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

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **302** | Redirection vers &#x60;/tests-report/index.html&#x60;. |  -  |

