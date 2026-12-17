package y0;

import java.util.Spliterator;
import x0.m4;
import x0.z3;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23386b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23388d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23391g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d[] f23385a = new d[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f23387c = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f23389e = new Object[16];

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23394c;

        public a() {
        }

        @Override // y0.e
        public Object a(int i10) {
            return i.this.f23389e[this.f23394c + i10];
        }

        public final d b() {
            return i.this.f23385a[this.f23392a];
        }

        public final boolean c() {
            if (this.f23392a >= i.this.f23386b) {
                return false;
            }
            d dVarB = b();
            this.f23393b += dVarB.d();
            this.f23394c += dVarB.f();
            int i10 = this.f23392a + 1;
            this.f23392a = i10;
            return i10 < i.this.f23386b;
        }

        @Override // y0.e
        public int getInt(int i10) {
            return i.this.f23387c[this.f23393b + i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public static i a(i iVar) {
            return iVar;
        }

        public static final void b(i iVar, int i10, Object obj) {
            iVar.f23389e[(iVar.f23390f - iVar.f23385a[iVar.f23386b - 1].f()) + i10] = obj;
        }

        public static final void c(i iVar, int i10, Object obj, int i11, Object obj2) {
            int iF = iVar.f23390f - iVar.f23385a[iVar.f23386b - 1].f();
            Object[] objArr = iVar.f23389e;
            objArr[i10 + iF] = obj;
            objArr[iF + i11] = obj2;
        }

        public static final void d(i iVar, int i10, Object obj, int i11, Object obj2, int i12, Object obj3, int i13, Object obj4) {
            int iF = iVar.f23390f - iVar.f23385a[iVar.f23386b - 1].f();
            Object[] objArr = iVar.f23389e;
            objArr[i10 + iF] = obj;
            objArr[i11 + iF] = obj2;
            objArr[i12 + iF] = obj3;
            objArr[iF + i13] = obj4;
        }

        public static final void e(i iVar, int i10, Object obj, int i11, Object obj2, int i12, Object obj3) {
            int iF = iVar.f23390f - iVar.f23385a[iVar.f23386b - 1].f();
            Object[] objArr = iVar.f23389e;
            objArr[i10 + iF] = obj;
            objArr[i11 + iF] = obj2;
            objArr[iF + i12] = obj3;
        }
    }

    private final int b(int i10, int i11) {
        return s9.g.e(i10 + s9.g.h(i10, Spliterator.IMMUTABLE), i11);
    }

    private final void k(int i10, int i11) {
        int[] iArr = new int[b(i10, i11)];
        n.i(this.f23387c, iArr, 0, 0, i10);
        this.f23387c = iArr;
    }

    private final void l(int i10, int i11) {
        Object[] objArr = new Object[b(i10, i11)];
        System.arraycopy(this.f23389e, 0, objArr, 0, i10);
        this.f23389e = objArr;
    }

    private final void m() {
        int iH = s9.g.h(this.f23386b, Spliterator.IMMUTABLE);
        int i10 = this.f23386b;
        d[] dVarArr = new d[iH + i10];
        System.arraycopy(this.f23385a, 0, dVarArr, 0, i10);
        this.f23385a = dVarArr;
    }

    public final void a() {
        this.f23386b = 0;
        this.f23388d = 0;
        n.s(this.f23389e, null, 0, this.f23390f);
        this.f23390f = 0;
    }

    public final void c(d dVar) {
        int i10 = this.f23391g;
        int iD = dVar.d();
        if (i10 == ((iD == 0 ? 0 : -1) >>> (32 - iD))) {
            dVar.f();
        }
    }

    public final void d(x0.e eVar, m4 m4Var, z3 z3Var, f fVar) {
        if (g()) {
            a aVar = new a();
            while (true) {
                x0.e eVar2 = eVar;
                m4 m4Var2 = m4Var;
                z3 z3Var2 = z3Var;
                f fVar2 = fVar;
                try {
                    aVar.b().b(aVar, eVar2, m4Var2, z3Var2, fVar2);
                } catch (Throwable failure) {
                    throw i.<RuntimeException>__r971Rethrow(failure);
                }
                if (!aVar.c()) {
                    break;
                }
                eVar = eVar2;
                m4Var = m4Var2;
                z3Var = z3Var2;
                fVar = fVar2;
            }
        }
        a();
    }

    public final int e() {
        return this.f23386b;
    }

    public final boolean f() {
        return e() == 0;
    }

    public final boolean g() {
        return e() != 0;
    }

    public final void h(i iVar) {
        d[] dVarArr = this.f23385a;
        int i10 = this.f23386b - 1;
        this.f23386b = i10;
        d dVar = dVarArr[i10];
        dVarArr[i10] = null;
        iVar.j(dVar);
        Object[] objArr = this.f23389e;
        Object[] objArr2 = iVar.f23389e;
        int iF = iVar.f23390f - dVar.f();
        int iF2 = this.f23390f - dVar.f();
        System.arraycopy(objArr, iF2, objArr2, iF, this.f23390f - iF2);
        n.s(this.f23389e, null, this.f23390f - dVar.f(), this.f23390f);
        n.i(this.f23387c, iVar.f23387c, iVar.f23388d - dVar.d(), this.f23388d - dVar.d(), this.f23388d);
        this.f23390f -= dVar.f();
        this.f23388d -= dVar.d();
    }

    public final void i(d dVar) {
        j(dVar);
    }

    public final void j(d dVar) {
        if (this.f23386b == this.f23385a.length) {
            m();
        }
        int iD = this.f23388d + dVar.d();
        int length = this.f23387c.length;
        if (iD > length) {
            k(length, iD);
        }
        int iF = this.f23390f + dVar.f();
        int length2 = this.f23389e.length;
        if (iF > length2) {
            l(length2, iF);
        }
        d[] dVarArr = this.f23385a;
        int i10 = this.f23386b;
        this.f23386b = i10 + 1;
        dVarArr[i10] = dVar;
        this.f23388d += dVar.d();
        this.f23390f += dVar.f();
    }

    public String toString() {
        return super.toString();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T __r971Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
