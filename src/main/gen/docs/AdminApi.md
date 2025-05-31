# AdminApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**booksOldTitlePut**](AdminApi.md#booksOldTitlePut) | **PUT** /books/{oldTitle} | Mettre à jour un livre (ADMIN requis) |
| [**booksPost**](AdminApi.md#booksPost) | **POST** /books | Ajouter un nouveau livre (ADMIN requis) |
| [**booksTitleDelete**](AdminApi.md#booksTitleDelete) | **DELETE** /books/{title} | Supprimer un livre par son titre (ADMIN requis) |


<a id="booksOldTitlePut"></a>
# **booksOldTitlePut**
> booksOldTitlePut(oldTitle, book)

Mettre à jour un livre (ADMIN requis)

Modifie les informations d&#39;un livre existant, identifié par son &#x60;oldTitle&#x60;. Nécessite le rôle &#x60;ADMIN&#x60;.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.AdminApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    AdminApi apiInstance = new AdminApi(defaultClient);
    String oldTitle = "oldTitle_example"; // String | L'ancien titre du livre à mettre à jour.
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksOldTitlePut(oldTitle, book);
    } catch (ApiException e) {
      System.err.println("Exception when calling AdminApi#booksOldTitlePut");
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
| **oldTitle** | **String**| L&#39;ancien titre du livre à mettre à jour. | |
| **book** | [**Book**](Book.md)|  | |

### Return type

null (empty response body)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Livre mis à jour avec succès. |  -  |
| **400** | Paramètre &#x60;oldTitle&#x60; manquant/vide ou format du livre invalide. |  -  |
| **401** | Non autorisé (pas le rôle ADMIN ou session invalide). |  -  |
| **404** | Livre avec &#x60;oldTitle&#x60; non trouvé. |  -  |

<a id="booksPost"></a>
# **booksPost**
> booksPost(book)

Ajouter un nouveau livre (ADMIN requis)

Ajoute un nouveau livre à la collection. Nécessite le rôle &#x60;ADMIN&#x60;.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.AdminApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    AdminApi apiInstance = new AdminApi(defaultClient);
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksPost(book);
    } catch (ApiException e) {
      System.err.println("Exception when calling AdminApi#booksPost");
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
| **book** | [**Book**](Book.md)|  | |

### Return type

null (empty response body)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: text/plain

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Livre ajouté avec succès. |  -  |
| **400** | Requête invalide |  -  |
| **401** | Non autorisé (pas le rôle ADMIN ou session invalide). |  -  |

<a id="booksTitleDelete"></a>
# **booksTitleDelete**
> booksTitleDelete(title)

Supprimer un livre par son titre (ADMIN requis)

Supprime un livre de la collection en fonction de son titre. Nécessite le rôle &#x60;ADMIN&#x60;.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.AdminApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    AdminApi apiInstance = new AdminApi(defaultClient);
    String title = "title_example"; // String | Le titre du livre à supprimer.
    try {
      apiInstance.booksTitleDelete(title);
    } catch (ApiException e) {
      System.err.println("Exception when calling AdminApi#booksTitleDelete");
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
| **title** | **String**| Le titre du livre à supprimer. | |

### Return type

null (empty response body)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | Livre supprimé avec succès. |  -  |
| **400** | Paramètre &#x60;title&#x60; manquant ou vide. |  -  |
| **401** | Non autorisé (pas le rôle ADMIN ou session invalide). |  -  |
| **404** | Livre non trouvé. |  -  |

