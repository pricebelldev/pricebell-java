package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code DELETE /products/{id}/compare}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class LeaveComparisonParams implements PriceBellParams {
  private final Map<String, Object> values;

  private LeaveComparisonParams(Map<String, Object> values) {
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

  /** Builder for {@link LeaveComparisonParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. product_id of any of the compared products */
    public Builder id(String value) {
      values.put("id", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link LeaveComparisonParams}. */
    public LeaveComparisonParams build() {
      if (values.get("id") == null) {
        throw new PriceBellSerializationException("The \"id\" parameter is required.", "id");
      }
      return new LeaveComparisonParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
