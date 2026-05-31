package org.densy.eventbus.api.subscription.annotation;

import lombok.Getter;

import java.lang.annotation.Annotation;
import java.util.Objects;
import java.util.function.Function;

/**
 * Resolves event subscription options from an annotation instance.
 *
 * @param <A> annotation type
 */
@Getter
public final class SubscriptionAnnotationResolver<A extends Annotation> {

    private final Class<A> annotationType;
    private final Function<A, SubscriptionAnnotationInfo> mapper;

    private SubscriptionAnnotationResolver(Class<A> annotationType, Function<A, SubscriptionAnnotationInfo> mapper) {
        this.annotationType = Objects.requireNonNull(annotationType, "annotationType");
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }

    /**
     * Creates a typed resolver for a subscription annotation.
     *
     * @param annotationType annotation class to resolve
     * @param mapper         mapper that extracts subscription settings from annotation
     * @param <A>            annotation type
     * @return resolver instance
     */
    public static <A extends Annotation> SubscriptionAnnotationResolver<A> of(
            Class<A> annotationType,
            Function<A, SubscriptionAnnotationInfo> mapper
    ) {
        return new SubscriptionAnnotationResolver<>(annotationType, mapper);
    }

    /**
     * Resolves subscription options from annotation.
     *
     * @param annotation annotation instance
     * @return resolved subscription options
     */
    public SubscriptionAnnotationInfo resolve(A annotation) {
        return Objects.requireNonNull(mapper.apply(annotation), "mapper result");
    }
}
