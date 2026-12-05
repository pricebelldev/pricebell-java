package dev.pricebell;

/** The request failed before a complete HTTP response was received (network error, timeout). */
public final class PriceBellTransportException extends PriceBellException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public PriceBellTransportException(String message, Throwable cause) {
    super(message, cause);
  }
}
