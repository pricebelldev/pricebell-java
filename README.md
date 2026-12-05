# PriceBell Java SDK

The official Java SDK for the [PriceBell](https://www.pricebell.dev) Google Shopping price tracking API.

Track Google Shopping prices in 33 countries with a scheduled watchlist, price history, sellers, cross-country comparison and alerts.

The SDK exposes **14 typed methods**, one per documented endpoint, each with a parameter builder, plus `clearTargetPrice()` and a generic `request()`. It uses `java.net.http.HttpClient` and Jackson.

## Requirements

- Java 17 or newer

## Installation

The SDK is not on Maven Central. Build it from source, which installs it in your local Maven repository:

```sh
git clone https://github.com/pricebelldev/pricebell-java.git
cd pricebell-java
mvn -q install -DskipTests
```

Then add it to your project. Maven:

```xml
<dependency>
  <groupId>dev.pricebell</groupId>
  <artifactId>pricebell</artifactId>
  <version>0.1.0</version>
</dependency>
```

Gradle, with `mavenLocal()` in your repositories:

```kotlin
implementation("dev.pricebell:pricebell:0.1.0")
```

## Get your API key

[Sign up for PriceBell](https://www.pricebell.dev/signup) or sign in, then copy your API key from the [dashboard](https://www.pricebell.dev/app). `PriceBellClient.fromEnv()` reads the `PRICEBELL_API_KEY` environment variable.

## Quick start

```java
import dev.pricebell.ApiResponse;
import dev.pricebell.PriceBellClient;
import dev.pricebell.params.SearchGoogleShoppingParams;

PriceBellClient client = PriceBellClient.fromEnv();
ApiResponse response = client.searchGoogleShopping(SearchGoogleShoppingParams.builder().query("airpods pro 2").build());
System.out.println(response.json().toPrettyString());
```

Parameter builders mirror the [API reference](https://www.pricebell.dev/docs); `build()` checks required parameters. Use `response.as(MyType.class)` to map the JSON onto your own types.

## HTTP methods

Each method uses the HTTP verb of its endpoint. `GET` and `DELETE` send parameters in the query string; `POST` and `PATCH` send them as a JSON body, except `wait` on `/products/{id}/check`, which stays in the query string. Null values are never sent; to remove a product's target price, call `client.clearTargetPrice(id)`, which sends `{"target_price": null}`.

## Any endpoint

```java
ApiResponse response = client.request("GET", "/account", Map.of());
```

## Errors

```java
try {
  client.searchGoogleShopping(SearchGoogleShoppingParams.builder().query("airpods pro 2").build());
} catch (PriceBellApiException e) {
  System.err.println(e.status() + ": " + e.getMessage());
}
```

| Exception | When |
| --- | --- |
| `PriceBellConfigurationException` | Missing API key, invalid options or unsupported method. |
| `PriceBellSerializationException` | A required parameter is missing or a value can't be sent. |
| `PriceBellTransportException` | Network failure, timeout or interruption. |
| `PriceBellApiException` | Non-2xx status (`status()`, `errorMessage()`, `errorCode()` such as `rate_limited`, `responseBody()`, `rawResponse()`). |
| `PriceBellResponseDecodingException` | A success response could not be decoded. |

All of them extend the unchecked `PriceBellException`.

## Retries

Requests are retried up to 3 times after a network error, a `408`, `500`, `502`, `503` or `504`. Other statuses, such as `400`, `401`, `402`, `404` or `429`, and client-side timeouts are not retried: the API's rate limits last until the hour (or the day) is over, and on the free plan every retry would count as a request. The delay starts at 1 second and grows 1.5× per retry (capped at 30 seconds); a `Retry-After` header wins.

```java
PriceBellClient client = PriceBellClient.builder().maxRetries(5).retryDelay(Duration.ofMillis(500)).build();
client.searchGoogleShopping(SearchGoogleShoppingParams.builder().query("airpods pro 2").build(), RequestOptions.builder().maxRetries(0).build()); // one request without retries
```

## Batch requests

`batch()` runs a function per item on 10 threads (`concurrency`) and returns one `BatchResult` per item, in input order. A failing item never stops the others.

```java
List<String> inputs = List.of("airpods pro 2", "nintendo switch 2", "dyson v15");
List<BatchResult<ApiResponse>> results = client.batch(inputs, 5, value ->
    client.searchGoogleShopping(SearchGoogleShoppingParams.builder().query(value).build()));
for (BatchResult<ApiResponse> result : results) {
  if (result.ok()) {
    System.out.println(result.value().json());
  } else {
    System.err.println(inputs.get(result.index()) + ": " + result.error().getMessage());
  }
}
```

| Constant | Default | Description |
| --- | --- | --- |
| `PriceBellClient.DEFAULT_CONCURRENCY` | `10` | Tasks run at the same time by batch |
| `PriceBellClient.DEFAULT_TIMEOUT` | `Duration.ofSeconds(120)` | Request timeout |
| `PriceBellClient.MAX_RETRIES` | `3` | Retry attempts after a network error, a 408/5xx |
| `PriceBellClient.RETRY_BACKOFF_FACTOR` | `1.5` | Exponential backoff multiplier |
| `PriceBellClient.DEFAULT_RETRY_DELAY` | `Duration.ofSeconds(1)` | Delay before the first retry |

## Configuration

```java
PriceBellClient client = PriceBellClient.builder()
    .apiKey(System.getenv("PRICEBELL_API_KEY"))
    .timeout(Duration.ofSeconds(60)) // default 120 s, null disables
    .header("X-Trace", "abc")
    .transport(PriceBellTransport.fromHttpClient(myHttpClient)) // optional
    .build();
```

## Endpoints

14 methods, generated from the [OpenAPI document](https://www.pricebell.dev/openapi.json).

| Method | HTTP | Description |
| --- | --- | --- |
| `checkProduct()` | POST `/products/{id}/check` | Asks for a check right away (1 credit), at most once per 5 minutes; earlier calls return the product unchanged. A paused product has to be… |
| `compareRegions()` | GET `/products/{id}/compare` | The same product tracked in several countries, cheapest first: each country's local price, the price converted into the comparison's curren… |
| `clearTargetPrice()` | PATCH `/products/{id}` | Removes the target price: sends `{"target_price": null}`. |
| `deleteProduct()` | DELETE `/products/{id}` | Removes the product and its price history. |
| `getAccount()` | GET `/account` | Your plan, the credits left (monthly allowance and packs), how many products you track and the credits they use per month, the credits each… |
| `getGoogleProductHistory()` | GET `/history` | Every price PriceBell read for a product ID on a marketplace over the period, whoever tracks it, oldest first, with the lowest, highest and… |
| `getProduct()` | GET `/products/{id}` | The product's latest state and every price read of the period, oldest first. The history covers every read of this product ID on this marke… |
| `getSellers()` | GET `/products/{id}/sellers` | The sellers of a tracked product at its latest check, cheapest first: each offer that is the product as sold new (accessories, used, refurb… |
| `leaveComparison()` | DELETE `/products/{id}/compare` | The product leaves its comparison and stays tracked on its own. |
| `listProducts()` | GET `/products` | Your watchlist, newest first, with each product's latest state and its recent prices (trend). Filter with google_product_id (and marketplac… |
| `searchGoogleShopping()` | GET `/search` | Google Shopping search results (sponsored included), to find the product ID of a product. Free, limited to 30 searches per hour. |
| `trackInRegions()` | POST `/products/{id}/compare` | Tracks the same product in other countries, each one a product of your watchlist (its own checks and credits, within your plan's product li… |
| `trackProduct()` | POST `/products` | Adds a product ID or a Google Shopping link to your watchlist. A product ID alone works only for a product PriceBell already knows in that… |
| `updateComparison()` | PATCH `/products/{id}/compare` | The currency prices are converted into, and the "cheaper in another country" alert: an email (and chat channels) when another country's con… |
| `updateProduct()` | PATCH `/products/{id}` | Target price, drop alerts, check interval, or pause. Send only what changes. On the free plan, alerts (price drop, offered again, target pr… |

## All PriceBell SDKs

| SDK | Package | Install |
| --- | --- | --- |
| Node.js | [`@pricebell/sdk`](https://www.npmjs.com/package/@pricebell/sdk) | `npm install @pricebell/sdk` |
| Python | [`pricebell`](https://pypi.org/project/pricebell/) | `pip install pricebell` |
| Go | [`pricebell-go`](https://pkg.go.dev/github.com/pricebelldev/pricebell-go) | `go get github.com/pricebelldev/pricebell-go` |
| .NET | [`PriceBell`](https://www.nuget.org/packages/PriceBell) | `dotnet add package PriceBell` |
| Ruby | [`pricebell`](https://rubygems.org/gems/pricebell) | `gem install pricebell` |
| PHP | [`pricebell/sdk`](https://packagist.org/packages/pricebell/sdk) | `composer require pricebell/sdk` |
| Java | [`pricebell-java`](https://github.com/pricebelldev/pricebell-java) | build from source, see its README |
| CLI | [`@pricebell/cli`](https://www.npmjs.com/package/@pricebell/cli) | `npm install -g @pricebell/cli` |
| MCP server | [`@pricebell/mcp`](https://www.npmjs.com/package/@pricebell/mcp) | `npx -y @pricebell/mcp` |

## Trademarks

Google and Google Shopping are trademarks of Google LLC. PriceBell is not affiliated with, endorsed or sponsored by Google.

## License

MIT — see [LICENSE](LICENSE).
