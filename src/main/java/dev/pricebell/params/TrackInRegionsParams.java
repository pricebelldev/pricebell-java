package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Parameters for {@code POST /products/{id}/compare}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class TrackInRegionsParams implements PriceBellParams {
  private final Map<String, Object> values;

  private TrackInRegionsParams(Map<String, Object> values) {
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

  /** Builder for {@link TrackInRegionsParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. product_id of any of the compared products */
    public Builder id(String value) {
      values.put("id", value);
      return this;
    }

    /** Required. Countries (marketplace ids) to also track the product in Allowed values: us, gb, fr, de, es, it, nl, be, at, ch, ie, pt, pl, se, dk, no, fi, cz, hu, ro, gr, ca, mx, br, ar…. */
    public Builder regions(List<String> value) {
      values.put("regions", value);
      return this;
    }

    /** Currency the prices are converted into; the comparison keeps the last one chosen (EUR or USD at first, after the account's language) Allowed values: EUR, USD, GBP. */
    public Builder currency(String value) {
      values.put("currency", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link TrackInRegionsParams}. */
    public TrackInRegionsParams build() {
      if (values.get("id") == null) {
        throw new PriceBellSerializationException("The \"id\" parameter is required.", "id");
      }
      if (values.get("regions") == null) {
        throw new PriceBellSerializationException("The \"regions\" parameter is required.", "regions");
      }
      return new TrackInRegionsParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
