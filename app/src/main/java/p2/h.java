package p2;

import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f15830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f15831c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f15832s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15834u;

        final h owner;

        a(h owner, c9.e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15832s = obj;
            this.f15834u |= IntCompanionObject.MIN_VALUE;
            return this.owner.e(0.0f, this);
        }
    }

    public h(int i10, p pVar) {
        this.f15829a = i10;
        this.f15830b = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(float f10, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f15834u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f15834u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object objU = aVar.f15832s;
        Object objF = d9.b.f();
        int i11 = aVar.f15834u;
        if (i11 == 0) {
            y.b(objU);
            p pVar = this.f15830b;
            Float fB = e9.b.b(f10);
            aVar.f15834u = 1;
            objU = pVar.u(fB, aVar);
            if (objU == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(objU);
        }
        this.f15831c += ((Number) objU).floatValue();
        return n0.f23721a;
    }

    public final float b() {
        return this.f15831c;
    }

    public final int c(int i10) {
        return s9.g.l(i10 - o9.a.b(this.f15831c), 0, this.f15829a);
    }

    public final void d() {
        this.f15831c = 0.0f;
    }

    public final Object f(int i10, int i11, c9.e eVar) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("Expected min=" + i10 + " ≤ max=" + i11).toString());
        }
        int i12 = i11 - i10;
        int i13 = this.f15829a;
        if (i12 > i13) {
            throw new IllegalArgumentException(("Expected range (" + i12 + ") to be ≤ viewportSize=" + this.f15829a).toString());
        }
        float f10 = i10;
        float f11 = this.f15831c;
        if (f10 >= f11 && i11 <= i13 + f11) {
            return n0.f23721a;
        }
        if (f10 >= f11) {
            i10 = i11 - i13;
        }
        Object objG = g(i10, eVar);
        return objG == d9.b.f() ? objG : n0.f23721a;
    }

    public final Object g(float f10, c9.e eVar) {
        Object objE = e(f10 - this.f15831c, eVar);
        return objE == d9.b.f() ? objE : n0.f23721a;
    }
}
