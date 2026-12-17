package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import static i.a.b;

/** Routes spinner resource loading to the original package-level implementation. */
public final class SpinnerResourceBridge {
    private SpinnerResourceBridge() {
    }

    public static Drawable load(Context context, int resourceId) {
        return b(context, resourceId);
    }
}
