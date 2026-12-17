package nativeprobe.alias;

import f1.b;
import f1.g;
import x0.o;

/** Source namespace bridge for call sites whose package contains a class named f1. */
public final class F1GStaticOwner {

    private F1GStaticOwner() {
    }

    public static b remember(o composer, int key, boolean tracked, Object content) {
        return g.b(composer, key, tracked, content);
    }

    public static b lambda(int key, boolean tracked, Object content) {
        return g.c(key, tracked, content);
    }

    public static b composableLambda(int key, boolean tracked, Object content, o composer, int changed) {
        return g.e(key, tracked, content, composer, changed);
    }
}
