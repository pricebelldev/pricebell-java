package dev.pricebell.params;

import dev.pricebell.PriceBellParams;
import dev.pricebell.PriceBellSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code POST /products}.
 *
 * <p>Generated from the PriceBell OpenAPI document. Do not edit by hand.
 */
public final class TrackProductParams implements PriceBellParams {
  private final Map<String, Object> values;

  private TrackProductParams(Map<String, Object> values) {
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

  /** Builder for {@link TrackProductParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. product ID (6883422599141817139) or Google Shopping product link. A product ID alone works only for a product PriceBell already knows in that country (a search result, or one added by its link before): otherwise send its Google Shopping link. */
    public Builder product(String value) {
      values.put("product", value);
      return this;
    }

    /** Country whose Google Shopping results are read, in its currency, e.g. us (US): us (USD), gb (GBP), fr (EUR), de (EUR), es (EUR), it (EUR), nl (EUR), be (EUR), at (EUR), ch (CHF), ie (EUR), pt (EUR), pl (PLN), se (SEK), dk (DKK), no (NOK), fi (EUR), cz (CZK), hu (HUF), ro (RON), gr (EUR), ca (CAD),… Allowed values: us, gb, fr, de, es, it, nl, be, at, ch, ie, pt, pl, se, dk, no, fi, cz, hu, ro, gr,… */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** Email the owner when the price goes at or below this amount (on the free plan, for the first 5 products with an alert). null removes it. */
    public Builder targetPrice(Number value) {
      values.put("target_price", value);
      return this;
    }

    /** Minutes between two checks (1440 = daily). Checks faster than daily need a plan or a credit pack: every 60 minutes with a pack or Starter, 30 with Pro, 30 with Business, 5 with Scale, 5 with Volume, 5 with Enterprise. Default: 1440. */
    public Builder intervalMinutes(Long value) {
      values.put("interval_minutes", value);
      return this;
    }

    /** Answer once the first check is done (up to 45 seconds) Default: false. */
    public Builder wait(Boolean value) {
      values.put("wait", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link TrackProductParams}. */
    public TrackProductParams build() {
      if (values.get("product") == null) {
        throw new PriceBellSerializationException("The \"product\" parameter is required.", "product");
      }
      return new TrackProductParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
