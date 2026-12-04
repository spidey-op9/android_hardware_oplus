package com.oplus.util;

/**
 * Minimal compatibility stub for the OPLUS type-casting helper.
 *
 * OPLUS framework builds rely on classes such as Configuration and
 * WindowManager.LayoutParams extending OPLUS base classes, so their
 * OplusTypeCastingHelper is effectively a checked cast. On AOSP-derived
 * builds that inheritance does not exist, so this implementation falls back
 * to a fresh instance of the requested type (when it has a no-arg
 * constructor). Callers that null-check the result simply skip the OPLUS
 * specific path; callers that dereference an OPLUS base class then hit the
 * missing field, which the OPLUS apps already catch as NoSuchFieldError.
 */
public class OplusTypeCastingHelper {

    @SuppressWarnings("unchecked")
    public static <T> T typeCasting(Class<T> clazz, Object obj) {
        if (obj != null && clazz.isInstance(obj)) {
            return (T) obj;
        }
        try {
            java.lang.reflect.Constructor<T> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            return constructor.newInstance();
        } catch (Throwable t) {
            return null;
        }
    }
}
