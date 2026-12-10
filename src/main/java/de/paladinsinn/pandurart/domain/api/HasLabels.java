package de.paladinsinn.pandurart.domain.api;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Set;

/**
 * An interface for objects which have tags.
 *
 * @author klenkes74 {@literal <rlichti@kaiserpfalz-edv.de>}
 * @since 2026-04-06
 */
public interface HasLabels {
  /** The tags of this object. */
  @NotNull(message = "The labels set must be valid.")
  @Size(max = 100, message = "The labels set must not exceed {max} elements.")
  Set<String> getLabels();
}
