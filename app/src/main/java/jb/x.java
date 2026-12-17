package jb;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum x {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    private static final /* synthetic */ f9.a I = f9.b.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f13017q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Set f13018r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Set f13019s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f13027p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
        x[] xVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (x xVar : xVarArrValues) {
            if (xVar.f13027p) {
                arrayList.add(xVar);
            }
        }
        f13018r = z8.u.N0(arrayList);
        f13019s = z8.n.N0(values());
    }

    x(boolean z10) {
        this.f13027p = z10;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Ljb/x; */
    private static final /* synthetic */ x[] a() {
        return new x[]{VISIBILITY, MODALITY, OVERRIDE, ANNOTATIONS, INNER, MEMBER_KIND, DATA, INLINE, EXPECT, ACTUAL, CONST, LATEINIT, FUN, VALUE};
    }
}
