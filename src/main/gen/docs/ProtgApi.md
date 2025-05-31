# ProtgApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**booksGet**](ProtgApi.md#booksGet) | **GET** /books | Obtenir tous les livres |
| [**booksOldTitlePut**](ProtgApi.md#booksOldTitlePut) | **PUT** /books/{oldTitle} | Mettre à jour un livre (ADMIN requis) |
| [**booksPost**](ProtgApi.md#booksPost) | **POST** /books | Ajouter un nouveau livre (ADMIN requis) |
| [**booksTitleContainsTitlePartGet**](ProtgApi.md#booksTitleContainsTitlePartGet) | **GET** /books/title/contains/{titlePart} | Rechercher des livres par partie de titre |
| [**booksTitleDelete**](ProtgApi.md#booksTitleDelete) | **DELETE** /books/{title} | Supprimer un livre par son titre (ADMIN requis) |
| [**booksTitleGet**](ProtgApi.md#booksTitleGet) | **GET** /books/{title} | Obtenir un livre par son titre exact |
| [**displayBookGet**](ProtgApi.md#displayBookGet) | **GET** /displayBook | Afficher la page des livres |
| [**logoutGet**](ProtgApi.md#logoutGet) | **GET** /logout | Déconnexion de l&#39;utilisateur |
| [**userNameGet**](ProtgApi.md#userNameGet) | **GET** /user-name | Obtenir le nom de l&#39;utilisateur connecté |


<a id="booksGet"></a>
# **booksGet**
> List&lt;Book&gt; booksGet()

Obtenir tous les livres

Récupère la liste de tous les livres disponibles.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    try {
      List<Book> result = apiInstance.booksGet();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksGet");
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

[**List&lt;Book&gt;**](Book.md)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Liste de tous les livres. |  -  |
| **401** | Non autorisé. |  -  |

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
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    String oldTitle = "oldTitle_example"; // String | L'ancien titre du livre à mettre à jour.
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksOldTitlePut(oldTitle, book);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksOldTitlePut");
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
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    Book book = new Book(); // Book | 
    try {
      apiInstance.booksPost(book);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksPost");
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

<a id="booksTitleContainsTitlePartGet"></a>
# **booksTitleContainsTitlePartGet**
> List&lt;Book&gt; booksTitleContainsTitlePartGet(titlePart)

Rechercher des livres par partie de titre

Récupère une liste de livres dont le titre contient la chaîne spécifiée (insensible à la casse).

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    String titlePart = "titlePart_example"; // String | La chaîne de caractères à rechercher dans les titres.
    try {
      List<Book> result = apiInstance.booksTitleContainsTitlePartGet(titlePart);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksTitleContainsTitlePartGet");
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
| **titlePart** | **String**| La chaîne de caractères à rechercher dans les titres. | |

### Return type

[**List&lt;Book&gt;**](Book.md)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Liste des livres correspondants. |  -  |
| **400** | Paramètre &#x60;titlePart&#x60; manquant ou vide. |  -  |
| **401** | Non autorisé. |  -  |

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
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    String title = "title_example"; // String | Le titre du livre à supprimer.
    try {
      apiInstance.booksTitleDelete(title);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksTitleDelete");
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

<a id="booksTitleGet"></a>
# **booksTitleGet**
> Book booksTitleGet(title)

Obtenir un livre par son titre exact

Récupère un livre spécifique en fonction de son titre.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    String title = "title_example"; // String | Le titre exact du livre à rechercher.
    try {
      Book result = apiInstance.booksTitleGet(title);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#booksTitleGet");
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
| **title** | **String**| Le titre exact du livre à rechercher. | |

### Return type

[**Book**](Book.md)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Livre trouvé. |  -  |
| **400** | Paramètre &#x60;title&#x60; manquant (non applicable ici car dans le chemin). |  -  |
| **404** | Livre non trouvé. |  -  |
| **401** | Non autorisé. |  -  |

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
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    try {
      apiInstance.displayBookGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#displayBookGet");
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

<a id="logoutGet"></a>
# **logoutGet**
> logoutGet()

Déconnexion de l&#39;utilisateur

Termine la session de l&#39;utilisateur et le redirige vers la page de connexion.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    try {
      apiInstance.logoutGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#logoutGet");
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
| **302** | Redirection vers &#x60;/login&#x60;. |  -  |
| **401** | Non autorisé. |  -  |

<a id="userNameGet"></a>
# **userNameGet**
> UserNameResponse userNameGet()

Obtenir le nom de l&#39;utilisateur connecté

Récupère le nom de l&#39;utilisateur actuellement authentifié à partir de sa session.

### Example
```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ProtgApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    ProtgApi apiInstance = new ProtgApi(defaultClient);
    try {
      UserNameResponse result = apiInstance.userNameGet();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ProtgApi#userNameGet");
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

[**UserNameResponse**](UserNameResponse.md)

### Authorization

[sessionAuth](../README.md#sessionAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Nom de l&#39;utilisateur. |  -  |
| **401** | Non autorisé (session invalide ou non trouvée). |  -  |

