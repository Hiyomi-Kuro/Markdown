package x0;

import java.util.Spliterator;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k3 implements g4, i3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f22691h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f22692i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m3 f22693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f22695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l9.p f22696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f22697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p.k0 f22698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p.o0 f22699g;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final void a(m4 m4Var, List list, m3 m3Var) {
            if (list.isEmpty()) {
                return;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object objW0 = m4Var.W0((b) list.get(i10), 0);
                k3 k3Var = objW0 instanceof k3 ? (k3) objW0 : null;
                if (k3Var != null) {
                    k3Var.c(m3Var);
                }
            }
        }

        private a() {
        }
    }

    public k3(m3 m3Var) {
        this.f22693a = m3Var;
    }

    private final void J(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 32 : i10 & (-33);
    }

    private final void N(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 16 : i10 & (-17);
    }

    private final boolean d(u0 u0Var, p.o0 o0Var) {
        m9.t.c(u0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        z4 z4VarC = u0Var.c();
        if (z4VarC == null) {
            z4VarC = a5.n();
        }
        return !z4VarC.a(u0Var.q().a(), o0Var.e(u0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[LOOP:0: B:11:0x0020->B:35:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b A[EDGE_INSN: B:39:0x008b->B:36:0x008b BREAK  A[LOOP:0: B:11:0x0020->B:35:0x0088], SYNTHETIC] */
    public static final y8.n0 g(k3 k3Var, int i10, p.k0 k0Var, z zVar) {
        char c10;
        if (k3Var.f22697e == i10 && m9.t.a(k0Var, k3Var.f22698f) && (zVar instanceof d0)) {
            long[] jArr = k0Var.f15375a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = k0Var.f15376b[i14];
                                boolean z10 = k0Var.f15377c[i14] != i10;
                                if (z10) {
                                    d0 d0Var = (d0) zVar;
                                    d0Var.V(obj, k3Var);
                                    c10 = '\b';
                                    if (obj instanceof u0) {
                                        d0Var.U((u0) obj);
                                        p.o0 o0Var = k3Var.f22699g;
                                        if (o0Var != null) {
                                            o0Var.u(obj);
                                        }
                                    }
                                } else {
                                    c10 = '\b';
                                }
                                if (z10) {
                                    k0Var.s(i14);
                                }
                            } else {
                                c10 = '\b';
                            }
                            j10 >>= c10;
                        }
                        if (i12 != 8) {
                            break;
                        }
                        if (i11 != length) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return y8.n0.f23721a;
    }

    private final boolean o() {
        return (this.f22694b & 32) != 0;
    }

    public final void A() {
        m3 m3Var = this.f22693a;
        if (m3Var != null) {
            m3Var.g(this);
        }
        this.f22693a = null;
        this.f22698f = null;
        this.f22699g = null;
        this.f22696d = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055 A[LOOP:0: B:10:0x001b->B:23:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0058 A[EDGE_INSN: B:32:0x0058->B:24:0x0058 BREAK  A[LOOP:0: B:10:0x001b->B:23:0x0055], SYNTHETIC] */
    public final void B() {
        p.k0 k0Var;
        m3 m3Var = this.f22693a;
        if (m3Var == null || (k0Var = this.f22698f) == null) {
            return;
        }
        J(true);
        try {
            Object[] objArr = k0Var.f15376b;
            int[] iArr = k0Var.f15377c;
            long[] jArr = k0Var.f15375a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr[i13];
                                int i14 = iArr[i13];
                                m3Var.b(obj);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } finally {
            J(false);
        }
    }

    public final void C() {
        if (r()) {
            return;
        }
        N(true);
    }

    public final void D(b bVar) {
        this.f22695c = bVar;
    }

    public final void E(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 2 : i10 & (-3);
    }

    public final void F(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 4 : i10 & (-5);
    }

    public final void G(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 64 : i10 & (-65);
    }

    public final void H(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | Spliterator.NONNULL : i10 & (-257);
    }

    public final void I(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 8 : i10 & (-9);
    }

    public final void K(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | Spliterator.IMMUTABLE : i10 & (-1025);
    }

    public final void L(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | ConstantsKt.MINIMUM_BLOCK_SIZE : i10 & (-513);
    }

    public final void M(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | Uuid.SIZE_BITS : i10 & (-129);
    }

    public final void O(boolean z10) {
        int i10 = this.f22694b;
        this.f22694b = z10 ? i10 | 1 : i10 & (-2);
    }

    public final void P(int i10) {
        this.f22697e = i10;
        N(false);
    }

    @Override // x0.g4
    public void a(l9.p pVar) {
        this.f22696d = pVar;
    }

    public final void c(m3 m3Var) {
        this.f22693a = m3Var;
    }

    public final void e(o oVar) {
        l9.p pVar = this.f22696d;
        if (pVar == null) {
            throw new IllegalStateException("Invalid restart scope");
        }
        pVar.u(oVar, 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[LOOP:0: B:9:0x001c->B:22:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[SYNTHETIC] */
    public final l9.l f(final int i10) {
        final p.k0 k0Var = this.f22698f;
        if (k0Var != null && !s()) {
            Object[] objArr = k0Var.f15376b;
            int[] iArr = k0Var.f15377c;
            long[] jArr = k0Var.f15375a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                Object obj = objArr[i14];
                                if (iArr[i14] != i10) {
                                    return new l9.l() { // from class: x0.j3
                                        @Override // l9.l
                                        public final Object m(Object obj2) {
                                            return k3.g(k3.this, i10, k0Var, (z) obj2);
                                        }
                                    };
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 == 8) {
                            if (i11 != length) {
                                i11++;
                            }
                        }
                    } else if (i11 != length) {
                        i11++;
                    }
                }
            }
        }
        return null;
    }

    public final b h() {
        return this.f22695c;
    }

    public final boolean i() {
        return this.f22696d != null;
    }

    @Override // x0.i3
    public void invalidate() {
        m3 m3Var = this.f22693a;
        if (m3Var != null) {
            m3Var.f(this, null);
        }
    }

    public final boolean j() {
        return (this.f22694b & 2) != 0;
    }

    public final boolean k() {
        return (this.f22694b & 4) != 0;
    }

    public final boolean l() {
        return (this.f22694b & 64) != 0;
    }

    public final boolean m() {
        return (this.f22694b & Spliterator.NONNULL) != 0;
    }

    public final boolean n() {
        return (this.f22694b & 8) != 0;
    }

    public final boolean p() {
        return (this.f22694b & Spliterator.IMMUTABLE) != 0;
    }

    public final boolean q() {
        return (this.f22694b & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0;
    }

    public final boolean r() {
        return (this.f22694b & Uuid.SIZE_BITS) != 0;
    }

    public final boolean s() {
        return (this.f22694b & 16) != 0;
    }

    public final boolean t() {
        return (this.f22694b & 1) != 0;
    }

    public final boolean u() {
        if (this.f22693a != null) {
            b bVar = this.f22695c;
            if (bVar != null ? bVar.b() : false) {
                return true;
            }
        }
        return false;
    }

    public final l1 v(Object obj) {
        l1 l1VarF;
        m3 m3Var = this.f22693a;
        return (m3Var == null || (l1VarF = m3Var.f(this, obj)) == null) ? l1.IGNORED : l1VarF;
    }

    public final boolean w() {
        return this.f22699g != null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e A[LOOP:0: B:19:0x002f->B:33:0x006e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[EDGE_INSN: B:36:0x0071->B:34:0x0071 BREAK  A[LOOP:0: B:19:0x002f->B:33:0x006e], SYNTHETIC] */
    public final boolean x(Object obj) {
        p.o0 o0Var;
        if (obj == null || (o0Var = this.f22699g) == null) {
            return true;
        }
        if (obj instanceof u0) {
            return d((u0) obj, o0Var);
        }
        if (!(obj instanceof p.a1)) {
            return true;
        }
        p.a1 a1Var = (p.a1) obj;
        if (a1Var.e()) {
            Object[] objArr = a1Var.f15256b;
            long[] jArr = a1Var.f15255a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj2 = objArr[(i10 << 3) + i12];
                                if (!(obj2 instanceof u0) || d((u0) obj2, o0Var)) {
                                    return true;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    }
                }
            }
        }
        return false;
    }

    public final void y(u0 u0Var, Object obj) {
        p.o0 o0Var = this.f22699g;
        if (o0Var == null) {
            o0Var = new p.o0(0, 1, null);
            this.f22699g = o0Var;
        }
        o0Var.x(u0Var, obj);
    }

    public final boolean z(Object obj) {
        int i10 = 0;
        if (o()) {
            return false;
        }
        p.k0 k0Var = this.f22698f;
        int i11 = 1;
        if (k0Var == null) {
            k0Var = new p.k0(i10, i11, null);
            this.f22698f = k0Var;
        }
        return k0Var.q(obj, this.f22697e, -1) == this.f22697e;
    }
}
