package dev.pricebell;

/** The client configuration is missing or unusable. */
public final class PriceBellConfigurationException extends PriceBellException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public PriceBellConfigurationException(String message) {
    super(message, null);
  }

  /** Creates the exception with a cause. */
  public PriceBellConfigurationException(String message, Throwable cause) {
    super(message, cause);
  }
}
