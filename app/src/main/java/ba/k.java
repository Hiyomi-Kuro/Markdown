package ba;

import ca.h0;
import fa.f0;
import java.util.List;
import m9.g0;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends z9.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f6326k = {p0.g(new g0(k.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f6327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l9.a f6328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final xb.i f6329j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ f9.a f6334t = f9.b.a(a());

        /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lba/k$a; */
        private static final /* synthetic */ a[] a() {
            return new a[]{FROM_DEPENDENCIES, FROM_CLASS_LOADER, FALLBACK};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h0 f6335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f6336b;

        public b(h0 h0Var, boolean z10) {
            m9.t.e(h0Var, "ownerModuleDescriptor");
            this.f6335a = h0Var;
            this.f6336b = z10;
        }

        public final h0 a() {
            return this.f6335a;
        }

        public final boolean b() {
            return this.f6336b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6337a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6337a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(xb.n nVar, a aVar) {
        super(nVar);
        m9.t.e(nVar, "storageManager");
        m9.t.e(aVar, "kind");
        this.f6327h = aVar;
        this.f6329j = nVar.f(new h(this, nVar));
        int i10 = c.f6337a[aVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                f(false);
            } else {
                if (i10 != 3) {
                    throw new y8.t();
                }
                f(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u J0(k kVar, xb.n nVar) {
        f0 f0VarS = kVar.s();
        m9.t.d(f0VarS, "getBuiltInsModule(...)");
        return new u(f0VarS, nVar, new j(kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b K0(k kVar) {
        l9.a aVar = kVar.f6328i;
        if (aVar == null) {
            throw new AssertionError("JvmBuiltins instance has not been initialized properly");
        }
        b bVar = (b) aVar.b();
        kVar.f6328i = null;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b O0(h0 h0Var, boolean z10) {
        return new b(h0Var, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // z9.i
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public List w() {
        Iterable iterableW = super.w();
        m9.t.d(iterableW, "getClassDescriptorFactories(...)");
        xb.n nVarV = V();
        m9.t.d(nVarV, "getStorageManager(...)");
        f0 f0VarS = s();
        m9.t.d(f0VarS, "getBuiltInsModule(...)");
        return z8.u.t0(iterableW, new g(nVarV, f0VarS, null, 4, null));
    }

    public final u M0() {
        return (u) xb.m.a(this.f6329j, this, f6326k[0]);
    }

    @Override // z9.i
    protected ea.c N() {
        return M0();
    }

    public final void N0(h0 h0Var, boolean z10) {
        m9.t.e(h0Var, "moduleDescriptor");
        P0(new i(h0Var, z10));
    }

    public final void P0(l9.a aVar) {
        m9.t.e(aVar, "computation");
        this.f6328i = aVar;
    }

    @Override // z9.i
    protected ea.a g() {
        return M0();
    }
}
