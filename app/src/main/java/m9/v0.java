package m9;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {
    public static Collection a(Object obj) {
        if ((obj instanceof n9.a) && !(obj instanceof n9.b)) {
            n(obj, "kotlin.collections.MutableCollection");
        }
        return e(obj);
    }

    public static Map b(Object obj) {
        if ((obj instanceof n9.a) && !(obj instanceof n9.d)) {
            n(obj, "kotlin.collections.MutableMap");
        }
        return f(obj);
    }

    public static Set c(Object obj) {
        if ((obj instanceof n9.a) && !(obj instanceof n9.e)) {
            n(obj, "kotlin.collections.MutableSet");
        }
        return g(obj);
    }

    public static Object d(Object obj, int i10) {
        if (obj != null && !i(obj, i10)) {
            n(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Collection e(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw m(e10);
        }
    }

    public static Map f(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw m(e10);
        }
    }

    public static Set g(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            throw m(e10);
        }
    }

    public static int h(Object obj) {
        if (obj instanceof o) {
            return ((o) obj).e();
        }
        if (obj instanceof l9.a) {
            return 0;
        }
        if (obj instanceof l9.l) {
            return 1;
        }
        if (obj instanceof l9.p) {
            return 2;
        }
        if (obj instanceof l9.q) {
            return 3;
        }
        if (obj instanceof l9.r) {
            return 4;
        }
        if (obj instanceof l9.s) {
            return 5;
        }
        if (obj instanceof l9.t) {
            return 6;
        }
        if (obj instanceof l9.u) {
            return 7;
        }
        if (obj instanceof l9.v) {
            return 8;
        }
        if (obj instanceof l9.w) {
            return 9;
        }
        if (obj instanceof l9.b) {
            return 10;
        }
        if (obj instanceof l9.c) {
            return 11;
        }
        if (obj instanceof l9.d) {
            return 12;
        }
        if (obj instanceof l9.e) {
            return 13;
        }
        if (obj instanceof l9.f) {
            return 14;
        }
        if (obj instanceof l9.g) {
            return 15;
        }
        if (obj instanceof l9.h) {
            return 16;
        }
        if (obj instanceof l9.i) {
            return 17;
        }
        if (obj instanceof l9.j) {
            return 18;
        }
        if (obj instanceof l9.k) {
            return 19;
        }
        if (obj instanceof l9.m) {
            return 20;
        }
        if (obj instanceof l9.n) {
            return 21;
        }
        return obj instanceof l9.o ? 22 : -1;
    }

    public static boolean i(Object obj, int i10) {
        return (obj instanceof y8.i) && h(obj) == i10;
    }

    public static boolean j(Object obj) {
        if (obj instanceof List) {
            return !(obj instanceof n9.a) || (obj instanceof n9.c);
        }
        return false;
    }

    public static boolean k(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof n9.a) || (obj instanceof n9.e);
        }
        return false;
    }

    private static Throwable l(Throwable th) {
        return t.k(th, v0.class.getName());
    }

    public static ClassCastException m(ClassCastException classCastException) {
        throw ((ClassCastException) l(classCastException));
    }

    public static void n(Object obj, String str) {
        o((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void o(String str) {
        throw m(new ClassCastException(str));
    }
}
