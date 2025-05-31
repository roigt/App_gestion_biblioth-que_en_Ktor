# PublicApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**loginGet**](PublicApi.md#loginGet) | **GET** /login | Afficher le formulaire de connexion |
| [**registerGet**](PublicApi.md#registerGet) | **GET** /register | Afficher la page d&#39;inscription |
| [**registerPost**](PublicApi.md#registerPost) | **POST** /register | Créer un compte utilisateur |
| [**rootGet**](PublicApi.md#rootGet) | **GET** / | Redirection vers la page d&#39;inscription |
| [**showTestsGet**](PublicApi.md#showTestsGet) | **GET** /show-tests | Rediriger vers le rapport de tests |


<a id="loginGet"></a>
# **loginGet**
> loginGet()

Afficher le formulaire de connexion

Affiche le formulaire de connexion.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.PublicApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    PublicApi apiInstance = new PublicApi(defaultClient);
    try {
      apiInstance.loginGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling PublicApi#loginGet");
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
 - **Accept**: text/html

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Contenu HTML de &#x60;login.html&#x60;. |  -  |

<a id="registerGet"></a>
# **registerGet**
> registerGet()

Afficher la page d&#39;inscription

Affiche le formulaire d&#39;inscription pour les nouveaux utilisateurs.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.PublicApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    PublicApi apiInstance = new PublicApi(defaultClient);
    try {
      apiInstance.registerGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling PublicApi#registerGet");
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
 - **Accept**: text/html

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Contenu HTML de &#x60;register.html&#x60;. |  -  |

<a id="registerPost"></a>
# **registerPost**
> SuccessResponse registerPost(username, password)

Créer un compte utilisateur

Traite la soumission du formulaire d&#39;inscription et crée un nouvel utilisateur avec le rôle &#x60;READER&#x60;.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.PublicApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    PublicApi apiInstance = new PublicApi(defaultClient);
    String username = "username_example"; // String | 
    String password = "password_example"; // String | 
    try {
      SuccessResponse result = apiInstance.registerPost(username, password);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling PublicApi#registerPost");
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

[**SuccessResponse**](SuccessResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Utilisateur créé avec succès. |  -  |
| **400** | Identifiants manquants. |  -  |
| **409** | L&#39;utilisateur existe déjà. |  -  |

<a id="rootGet"></a>
# **rootGet**
> rootGet()

Redirection vers la page d&#39;inscription

Route racine qui redirige vers la page d&#39;inscription (&#x60;/register&#x60;).

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.models.*;
import org.openapitools.client.api.PublicApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    PublicApi apiInstance = new PublicApi(defaultClient);
    try {
      apiInstance.rootGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling PublicApi#rootGet");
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
| **302** | Redirection vers &#x60;/register&#x60;. |  -  |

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
import org.openapitools.client.api.PublicApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    PublicApi apiInstance = new PublicApi(defaultClient);
    try {
      apiInstance.showTestsGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling PublicApi#showTestsGet");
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

