package dev.pricebell;

import java.util.Map;

/** Parameters of one endpoint, in wire order. Implemented by every class in {@code dev.pricebell.params}. */
public interface PriceBellParams {
  /** Wire name to value; null values are omitted from requests. */
  Map<String, Object> toMap();
}
