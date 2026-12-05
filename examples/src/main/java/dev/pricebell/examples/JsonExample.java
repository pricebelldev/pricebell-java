package dev.pricebell.examples;

import dev.pricebell.ApiResponse;
import dev.pricebell.PriceBellClient;
import dev.pricebell.params.SearchGoogleShoppingParams;

/** Run with PRICEBELL_API_KEY set. */
public final class JsonExample {
  private JsonExample() {}

  public static void main(String[] args) throws Exception {
    PriceBellClient client = PriceBellClient.fromEnv();
    ApiResponse response = client.searchGoogleShopping(SearchGoogleShoppingParams.builder().query("airpods pro 2").build());
    System.out.println(response.json().toPrettyString());
  }
}
