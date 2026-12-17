package bb;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class __NativeAlias_f_9a900f extends ib.i { // ABI lowering: restore ib/q on emitted Lbb/f; metadata; do not ship raw.

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final __NativeAlias_f_9a900f f6485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static ib.r f6486v = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ib.d f6487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f6488r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f6489s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6490t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends ib.b {
        a() {
        }

        @Override // ib.r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public __NativeAlias_f_9a900f c(ib.e eVar, ib.g gVar) throws ib.k {
            return new __NativeAlias_f_9a900f(eVar, gVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends ib.i.b { // ABI lowering: restore ib/q on emitted builder metadata; do not ship raw.

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f6491q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private List f6492r = Collections.EMPTY_LIST;

        private b() {
            s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b q() {
            return new b();
        }

        private void r() {
            if ((this.f6491q & 1) != 1) {
                this.f6492r = new ArrayList(this.f6492r);
                this.f6491q |= 1;
            }
        }

        private void s() {
        }

        @Override // ib.p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public __NativeAlias_f_9a900f build() {
            __NativeAlias_f_9a900f fVarO = o();
            if (fVarO.d()) {
                return fVarO;
            }
            throw ib.a.AbstractC0213a.i(fVarO);
        }

        public __NativeAlias_f_9a900f o() {
            __NativeAlias_f_9a900f fVar = new __NativeAlias_f_9a900f(this);
            if ((this.f6491q & 1) == 1) {
                this.f6492r = Collections.unmodifiableList(this.f6492r);
                this.f6491q &= -2;
            }
            fVar.f6488r = this.f6492r;
            return fVar;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return q().k(o());
        }


        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b k(__NativeAlias_f_9a900f fVar) {
            if (fVar == __NativeAlias_f_9a900f.u()) {
                return this;
            }
            if (!fVar.f6488r.isEmpty()) {
                if (this.f6492r.isEmpty()) {
                    this.f6492r = fVar.f6488r;
                    this.f6491q &= -2;
                } else {
                    r();
                    this.f6492r.addAll(fVar.f6488r);
                }
            }
            l(j().h(fVar.f6487q));
            return this;
        }

        @Override // ib.i.b.k(ib.i) -- DEX bridge 187
        public ib.i.b k(ib.i iVar) {
            return k((__NativeAlias_f_9a900f) iVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // ib.p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b h(ib.e eVar, ib.g gVar) throws IOException {
            Throwable __nativeProbeThrowable;
            __NativeAlias_f_9a900f fVar = null;
            try {
                try {
                    __NativeAlias_f_9a900f fVar2 = (__NativeAlias_f_9a900f) __NativeAlias_f_9a900f.f6486v.c(eVar, gVar);
                    if (fVar2 != null) {
                        k(fVar2);
                    }
                    return this;
                } catch (ib.k e10) {
                    __NativeAlias_f_9a900f fVar3 = (__NativeAlias_f_9a900f) e10.a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        fVar = fVar3;
                        if (fVar != null) {
                            k(fVar);
                        }
                        throw sneakyThrow(th);
                    }
                }
            } catch (Throwable th2) {
                __nativeProbeThrowable = th2;
                if (fVar != null) {
                    k(fVar);
                }
                throw sneakyThrow(__nativeProbeThrowable);
            }
        }
    }

    static {
        __NativeAlias_f_9a900f fVar = new __NativeAlias_f_9a900f(true);
        f6485u = fVar;
        fVar.y();
    }

    public static b A(__NativeAlias_f_9a900f fVar) {
        return z().k(fVar);
    }

    public static __NativeAlias_f_9a900f u() {
        return f6485u;
    }

    private void y() {
        this.f6488r = Collections.EMPTY_LIST;
    }

    public static b z() {
        return b.q();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b c() {
        return z();
    }

    @Override // ib.p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b f() {
        return A(this);
    }

    @Override // ib.p
    public int b() {
        int i10 = this.f6490t;
        if (i10 != -1) {
            return i10;
        }
        int iR = 0;
        for (int i11 = 0; i11 < this.f6488r.size(); i11++) {
            iR += ib.f.r(1, (ib.p) this.f6488r.get(i11));
        }
        int size = iR + this.f6487q.size();
        this.f6490t = size;
        return size;
    }

    @Override // ib.q
    public final boolean d() {
        byte b10 = this.f6489s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < w(); i10++) {
            if (!v(i10).d()) {
                this.f6489s = (byte) 0;
                return false;
            }
        }
        this.f6489s = (byte) 1;
        return true;
    }

    @Override // ib.p
    public void g(ib.f fVar) throws IOException {
        b();
        for (int i10 = 0; i10 < this.f6488r.size(); i10++) {
            fVar.c0(1, (ib.p) this.f6488r.get(i10));
        }
        fVar.h0(this.f6487q);
    }

    public g v(int i10) {
        return (g) this.f6488r.get(i10);
    }

    public int w() {
        return this.f6488r.size();
    }

    public List x() {
        return this.f6488r;
    }

    private __NativeAlias_f_9a900f(ib.i.b bVar) {
        super(bVar);
        this.f6489s = (byte) -1;
        this.f6490t = -1;
        this.f6487q = bVar.j();
    }

    private __NativeAlias_f_9a900f(boolean z10) {
        this.f6489s = (byte) -1;
        this.f6490t = -1;
        this.f6487q = ib.d.f12023p;
    }

    private __NativeAlias_f_9a900f(ib.e eVar, ib.g gVar) throws ib.k {
        this.f6489s = (byte) -1;
        this.f6490t = -1;
        y();
        ib.d.b bVarW = ib.d.w();
        ib.f fVarI = ib.f.I(bVarW, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iJ = eVar.J();
                        if (iJ != 0) {
                            if (iJ != 10) {
                                if (!p(eVar, fVarI, gVar, iJ)) {
                                }
                            } else {
                                if (!z11) {
                                    this.f6488r = new ArrayList();
                                    z11 = true;
                                }
                                this.f6488r.add(eVar.t(g.A, gVar));
                            }
                        }
                        z10 = true;
                    } catch (ib.k e10) {
                        throw e10.i(this);
                    }
                } catch (IOException e11) {
                    throw new ib.k(e11.getMessage()).i(this);
                }
            } finally {
                if (z11) {
                    this.f6488r = Collections.unmodifiableList(this.f6488r);
                }
                try {
                    fVarI.H();
                } catch (IOException unused) {
                } finally {
                    this.f6487q = bVarW.f();
                }
                m();
            }
        }
        if (z11) {
            this.f6488r = Collections.unmodifiableList(this.f6488r);
        }
        try {
            fVarI.H();
        } catch (IOException unused2) {
        } finally {
            this.f6487q = bVarW.f();
        }
        m();
    }
}
