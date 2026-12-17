package g1;

import java.util.Map;
import p.o0;
import x0.g3;
import x0.j0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f10661a = j0.j(new l9.a() { // from class: g1.i
        @Override // l9.a
        public final Object b() {
            return j.b();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final g b() {
        return null;
    }

    public static final g c(Map map, l9.l lVar) {
        return new h(map, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!lc.a.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final g3 g() {
        return f10661a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 h(Map map) {
        o0 o0Var = new o0(map.size());
        o0Var.s(map);
        return o0Var;
    }
}
