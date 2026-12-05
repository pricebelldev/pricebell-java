package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /history}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class GetGoogleProductHistoryParams implements PriceBellParams {
  private final Map<String, Object> values;

  private GetGoogleProductHistoryParams(Map<String, Object> values) {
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

  /** Builder for {@link GetGoogleProductHistoryParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. Google Shopping product ID (the catalogid in a Google Shopping link) */
    public Builder googleProductId(String value) {
      values.put("google_product_id", value);
      return this;
    }

    /** Country whose Google Shopping results are read, in its currency, e.g. us (US): us (USD), gb (GBP), fr (EUR), de (EUR), es (EUR), it (EUR), nl (EUR), be (EUR), at (EUR), ch (CHF), ie (EUR), pt (EUR), pl (PLN), se (SEK), dk (DKK), no (NOK), fi (EUR), cz (CZK), hu (HUF), ro (RON), gr (EUR), ca (CAD),… Allowed values: us, gb, fr, de, es, it, nl, be, at, ch, ie, pt, pl, se, dk, no, fi, cz, hu, ro, gr,… */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** History period in days. The free plan reads the last 30: history_days says which period was returned. Default: 90. */
    public Builder days(Long value) {
      values.put("days", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link GetGoogleProductHistoryParams}. */
    public GetGoogleProductHistoryParams build() {
      if (values.get("google_product_id") == null) {
        throw new PriceBellSerializationException("The \"google_product_id\" parameter is required.", "google_product_id");
      }
      return new GetGoogleProductHistoryParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
