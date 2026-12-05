package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /products/{id}/sellers}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class GetSellersParams implements PriceBellParams {
  private final Map<String, Object> values;

  private GetSellersParams(Map<String, Object> values) {
    this.values = values;
  }

  /** Returns a new builder. */
  public static Builder builder() {
    return new Builder();
  }

  @Override
  public Map<String, Object> toMap() {
    return values;
  }

  /** Builder for {@link GetSellersParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. product_id */
    public Builder id(String value) {
      values.put("id", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link GetSellersParams}. */
    public GetSellersParams build() {
      if (values.get("id") == null) {
        throw new PriceBellSerializationException("The \"id\" parameter is required.", "id");
      }
      return new GetSellersParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
