package de.paladinsinn.pandurart.domain.api;


import java.util.Set;

/**
 * An interface for objects wich have Annotations.
 *
 * @author klenkes74 {@literal <rlichti@kaiserpfalz-edv.de>}
 * @since 2026-04-06
 */
public interface HasAnnotations {
  /** The annotations of this object. The annotations are objects, the reader has to know check if the data is of the type needed. */
  Set<Object> getAnnotations();
}
