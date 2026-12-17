package aa;

import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum c {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ f9.a f848w = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f841p = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final c a(f fVar) {
            t.e(fVar, "functionTypeKind");
            if (t.a(fVar, f.a.f854f)) {
                return c.Function;
            }
            if (t.a(fVar, f.d.f857f)) {
                return c.SuspendFunction;
            }
            if (t.a(fVar, f.b.f855f)) {
                return c.KFunction;
            }
            return t.a(fVar, f.c.f856f) ? c.KSuspendFunction : c.UNKNOWN;
        }

        private a() {
        }
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Laa/c; */
    private static final /* synthetic */ c[] a() {
        return new c[]{Function, SuspendFunction, KFunction, KSuspendFunction, UNKNOWN};
    }
}
