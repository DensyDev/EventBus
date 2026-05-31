package org.densy.eventbus.api.subscription.annotation;

/**
 * Execution options resolved from an event subscription annotation.
 *
 * @param priority        handler execution priority, higher values are executed first
 * @param async           whether the handler should execute asynchronously
 * @param handleCancelled whether the handler should process cancelled events
 */
public record SubscriptionAnnotationInfo(int priority, boolean async, boolean handleCancelled) {

}
