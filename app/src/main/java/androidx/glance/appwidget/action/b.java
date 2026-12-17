package androidx.glance.appwidget.action;

import android.content.Context;
import androidx.appcompat.app.g0;
import c9.e;
import java.lang.reflect.InvocationTargetException;
import m9.k;
import m9.t;
import y4.n;
import z4.d;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements z4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4667a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4668b = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final Object a(Context context, String str, n nVar, d dVar, e eVar) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException, NoSuchMethodException {
            Class<?> cls = Class.forName(str);
            if (!b5.a.class.isAssignableFrom(cls)) {
                throw new IllegalStateException("Provided class must implement ActionCallback.");
            }
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            t.c(objNewInstance, "null cannot be cast to non-null type androidx.glance.appwidget.action.ActionCallback");
            g0.a(objNewInstance);
            throw null;
        }

        private a() {
        }
    }
}
