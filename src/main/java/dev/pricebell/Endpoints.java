package dev.pricebell;

import java.util.List;
import java.util.Map;

/**
 * Path, methods, response kind and parameter names of every documented operation.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class Endpoints {
  private Endpoints() {}

  /** One documented operation. */
  public record Endpoint(String path, List<String> methods, boolean json, List<String> required) {}

  /** Every documented operation keyed by its snake_case name. */
  public static final Map<String, Endpoint> ALL = Map.ofEntries(
      Map.entry("check_product", new Endpoint("/products/{id}/check", List.of("POST"), true, List.of("id"))),
      Map.entry("compare_regions", new Endpoint("/products/{id}/compare", List.of("GET"), true, List.of("id"))),
      Map.entry("delete_product", new Endpoint("/products/{id}", List.of("DELETE"), true, List.of("id"))),
      Map.entry("get_account", new Endpoint("/account", List.of("GET"), true, List.of())),
      Map.entry("get_google_product_history", new Endpoint("/history", List.of("GET"), true, List.of("google_product_id"))),
      Map.entry("get_product", new Endpoint("/products/{id}", List.of("GET"), true, List.of("id"))),
      Map.entry("get_sellers", new Endpoint("/products/{id}/sellers", List.of("GET"), true, List.of("id"))),
      Map.entry("leave_comparison", new Endpoint("/products/{id}/compare", List.of("DELETE"), true, List.of("id"))),
      Map.entry("list_products", new Endpoint("/products", List.of("GET"), true, List.of())),
      Map.entry("search_google_shopping", new Endpoint("/search", List.of("GET"), true, List.of("query"))),
      Map.entry("track_in_regions", new Endpoint("/products/{id}/compare", List.of("POST"), true, List.of("id", "regions"))),
      Map.entry("track_product", new Endpoint("/products", List.of("POST"), true, List.of("product"))),
      Map.entry("update_comparison", new Endpoint("/products/{id}/compare", List.of("PATCH"), true, List.of("id"))),
      Map.entry("update_product", new Endpoint("/products/{id}", List.of("PATCH"), true, List.of("id")))
  );
}
