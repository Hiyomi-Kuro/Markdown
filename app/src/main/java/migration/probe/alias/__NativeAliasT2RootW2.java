package migration.probe.alias;

import android.graphics.Paint;
import android.text.style.LeadingMarginSpan;

// Source-only access to root-package w2 span classes shadowed by t2.w2.
public final class __NativeAliasT2RootW2 {
    private __NativeAliasT2RootW2() {
    }

    public static Class<?> placeholderSpanClass() {
        return w2.j.class;
    }

    public static Paint.FontMetricsInt fontMetrics(Object span) {
        return ((w2.j) span).a();
    }

    public static int spanHeight(Object span) {
        return ((w2.j) span).b();
    }

    public static int verticalAlignment(Object span) {
        return ((w2.j) span).c();
    }

    public static int spanWidth(Object span) {
        return ((w2.j) span).d();
    }

    public static Class<?> lastLineMarkerClass() {
        return w2.c.class;
    }

    public static LeadingMarginSpan newLastLineMarker() {
        return new w2.c();
    }
}
