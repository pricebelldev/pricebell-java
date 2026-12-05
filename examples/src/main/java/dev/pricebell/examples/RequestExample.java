package dev.pricebell.examples;

import dev.pricebell.ApiResponse;
import dev.pricebell.PriceBellApiException;
import dev.pricebell.PriceBellClient;
import java.util.Map;

/** Run with PRICEBELL_API_KEY set. */
public final class RequestExample {
  private RequestExample() {}

  public static void main(String[] args) throws Exception {
    PriceBellClient client = PriceBellClient.fromEnv();
    try {
      ApiResponse response = client.request("GET", "/account", Map.of());
      System.out.println(response.text());
    } catch (PriceBellApiException e) {
      System.err.println("HTTP " + e.status() + ": " + e.getMessage());
    }
  }
}
