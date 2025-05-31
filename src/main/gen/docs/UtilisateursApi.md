# UtilisateursApi

All URIs are relative to *http://0.0.0.0:8080*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**loginGet**](UtilisateursApi.md#loginGet) | **GET** /login | Afficher le formulaire de connexion |
| [**loginPost**](UtilisateursApi.md#loginPost) | **POST** /login | Connexion de l&#39;utilisateur |
| [**logoutGet**](UtilisateursApi.md#logoutGet) | **GET** /logout | Déconnexion de l&#39;utilisateur |
| [**registerGet**](UtilisateursApi.md#registerGet) | **GET** /register | Afficher la page d&#39;inscription |
| [**registerPost**](UtilisateursApi.md#registerPost) | **POST** /register | Créer un compte utilisateur |
| [**userNameGet**](UtilisateursApi.md#userNameGet) | **GET** /user-name | Obtenir le nom de l&#39;utilisateur connecté |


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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    try {
      apiInstance.loginGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#loginGet");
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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    String username = "username_example"; // String | 
    String password = "password_example"; // String | 
    try {
      String result = apiInstance.loginPost(username, password);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#loginPost");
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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    try {
      apiInstance.logoutGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#logoutGet");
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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    try {
      apiInstance.registerGet();
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#registerGet");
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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    String username = "username_example"; // String | 
    String password = "password_example"; // String | 
    try {
      SuccessResponse result = apiInstance.registerPost(username, password);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#registerPost");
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
import org.openapitools.client.api.UtilisateursApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://0.0.0.0:8080");
    
    // Configure API key authorization: sessionAuth
    ApiKeyAuth sessionAuth = (ApiKeyAuth) defaultClient.getAuthentication("sessionAuth");
    sessionAuth.setApiKey("YOUR API KEY");
    // Uncomment the following line to set a prefix for the API key, e.g. "Token" (defaults to null)
    //sessionAuth.setApiKeyPrefix("Token");

    UtilisateursApi apiInstance = new UtilisateursApi(defaultClient);
    try {
      UserNameResponse result = apiInstance.userNameGet();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling UtilisateursApi#userNameGet");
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

