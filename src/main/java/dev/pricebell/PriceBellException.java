package dev.pricebell;

/** Base class for every SDK-defined exception. */
public class PriceBellException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public PriceBellException(String message, Throwable cause) {
    super(message, cause);
  }
}
