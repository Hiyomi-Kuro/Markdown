package a6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import m9.t;
import x0.g3;
import x0.j0;
import y8.e;
import y8.x;
import y8.y;
import z5.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f770a;

    static {
        Object objB;
        g3 g3Var;
        try {
            x.a aVar = x.f23732q;
            ClassLoader classLoader = i.class.getClassLoader();
            t.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            t.d(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof g3) {
                        g3Var = (g3) objInvoke;
                        break;
                    }
                } else if (!(annotations[i10] instanceof e)) {
                    i10++;
                }
                g3Var = null;
                break;
            }
            objB = x.b(g3Var);
        } catch (Throwable th) {
            x.a aVar2 = x.f23732q;
            objB = x.b(y.a(th));
        }
        g3 g3VarJ = (g3) (x.g(objB) ? null : objB);
        if (g3VarJ == null) {
            g3VarJ = j0.j(new l9.a() { // from class: a6.a
                @Override // l9.a
                public final Object b() {
                    return b.b();
                }
            });
        }
        f770a = g3VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    public static final g3 c() {
        return f770a;
    }
}
