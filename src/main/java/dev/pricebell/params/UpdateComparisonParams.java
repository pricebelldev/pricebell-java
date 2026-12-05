package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code PATCH /products/{id}/compare}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class UpdateComparisonParams implements PriceBellParams {
  private final Map<String, Object> values;

  private UpdateComparisonParams(Map<String, Object> values) {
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

  /** Builder for {@link UpdateComparisonParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. product_id of any of the compared products */
    public Builder id(String value) {
      values.put("id", value);
      return this;
    }

    /** Currency the prices are converted into; the comparison keeps the last one chosen (EUR or USD at first, after the account's language) Allowed values: EUR, USD, GBP. */
    public Builder currency(String value) {
      values.put("currency", value);
      return this;
    }

    /** Turn the alert on or off */
    public Builder alert(Boolean value) {
      values.put("alert", value);
      return this;
    }

    /** How much cheaper, in %, another country has to be Default: 10. */
    public Builder alertPercent(Long value) {
      values.put("alert_percent", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link UpdateComparisonParams}. */
    public UpdateComparisonParams build() {
      if (values.get("id") == null) {
        throw new PriceBellSerializationException("The \"id\" parameter is required.", "id");
      }
      return new UpdateComparisonParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
