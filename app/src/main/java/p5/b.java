package p5;

import androidx.lifecycle.p;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import m9.t;
import x0.g3;
import x0.j0;
import y8.e;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f16155a;

    static {
        Object objB;
        g3 g3Var;
        try {
            x.a aVar = x.f23732q;
            ClassLoader classLoader = p.class.getClassLoader();
            t.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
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
            g3VarJ = j0.j(new l9.a() { // from class: p5.a
                @Override // l9.a
                public final Object b() {
                    return b.b();
                }
            });
        }
        f16155a = g3VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p b() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static final g3 c() {
        return f16155a;
    }
}
