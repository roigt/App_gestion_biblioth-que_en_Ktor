# BooksApi

All URIs are relative to *http://localhost:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**booksGet**](BooksApi.md#booksGet) | **GET** /books | Liste tous les livres |
| [**booksOldPut**](BooksApi.md#booksOldPut) | **PUT** /books/{old} | Mettre à jour un livre (ADMIN) |
| [**booksPost**](BooksApi.md#booksPost) | **POST** /books | Ajouter un livre (ADMIN uniquement) |
| [**booksTitleContainsTitleGet**](BooksApi.md#booksTitleContainsTitleGet) | **GET** /books/title/contains/{title} | Recherche les livres contenant une chaîne dans le titre |
| [**booksTitleDelete**](BooksApi.md#booksTitleDelete) | **DELETE** /books/{title} | Supprimer un livre (ADMIN) |
| [**booksTitleGet**](BooksApi.md#booksTitleGet) | **GET** /books/{title} | Récupère un livre par titre exact |


<a id="booksGet"></a>
# **booksGet**
> booksGet()

Liste tous les livres

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    try {
      apiInstance.booksGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksGet");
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
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Liste des livres |  -  |

<a id="booksOldPut"></a>
# **booksOldPut**
> booksOldPut(old, book)

Mettre à jour un livre (ADMIN)

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    String old = "old_example"; // String | 
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksOldPut(old, book);
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksOldPut");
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
| **old** | **String**|  | |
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
| **204** | Livre mis à jour |  -  |
| **400** | Données invalides |  -  |
| **404** | Livre non trouvé |  -  |
| **401** | Non autorisé |  -  |

<a id="booksPost"></a>
# **booksPost**
> booksPost(book)

Ajouter un livre (ADMIN uniquement)

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksPost(book);
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksPost");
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
 - **Accept**: Not defined

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Livre ajouté |  -  |
| **400** | Données invalides |  -  |
| **401** | Non autorisé |  -  |

<a id="booksTitleContainsTitleGet"></a>
# **booksTitleContainsTitleGet**
> booksTitleContainsTitleGet(title)

Recherche les livres contenant une chaîne dans le titre

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    String title = "title_example"; // String | 
    try {
      apiInstance.booksTitleContainsTitleGet(title);
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksTitleContainsTitleGet");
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
| **title** | **String**|  | |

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
| **200** | Livres trouvés |  -  |

<a id="booksTitleDelete"></a>
# **booksTitleDelete**
> booksTitleDelete(title)

Supprimer un livre (ADMIN)

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    String title = "title_example"; // String | 
    try {
      apiInstance.booksTitleDelete(title);
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksTitleDelete");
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
| **title** | **String**|  | |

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
| **204** | Livre supprimé |  -  |
| **404** | Livre non trouvé |  -  |
| **401** | Non autorisé |  -  |

<a id="booksTitleGet"></a>
# **booksTitleGet**
> booksTitleGet(title)

Récupère un livre par titre exact

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.BooksApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    BooksApi apiInstance = new BooksApi(defaultClient);
    String title = "title_example"; // String | 
    try {
      apiInstance.booksTitleGet(title);
    } catch (ApiException e) {
      System.err.println("Exception when calling BooksApi#booksTitleGet");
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
| **title** | **String**|  | |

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
| **200** | Livre trouvé |  -  |
| **400** | Titre manquant |  -  |
| **404** | Livre non trouvé |  -  |

