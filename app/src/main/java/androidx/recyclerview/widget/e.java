package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final ThreadLocal f5466t = new ThreadLocal();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static Comparator f5467u = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    long f5469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    long f5470r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f5468p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f5471s = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Comparator {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f5479d;
            if ((recyclerView == null) != (cVar2.f5479d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f5476a;
            if (z10 != cVar2.f5476a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f5477b - cVar.f5477b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f5478c - cVar2.f5478c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((c) obj, (c) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int[] f5474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5475d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o.c
        public void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f5475d;
            int i13 = i12 * 2;
            int[] iArr = this.f5474c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f5474c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f5474c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f5474c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f5475d++;
        }

        void b() {
            int[] iArr = this.f5474c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5475d = 0;
        }

        void c(RecyclerView recyclerView, boolean z10) {
            this.f5475d = 0;
            int[] iArr = this.f5474c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.B;
            if (recyclerView.A == null || oVar == null || !oVar.x0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f5191s.p()) {
                    oVar.q(recyclerView.A.c(), this);
                }
            } else if (!recyclerView.l0()) {
                oVar.p(this.f5472a, this.f5473b, recyclerView.f5198v0, this);
            }
            int i10 = this.f5475d;
            if (i10 > oVar.f5263m) {
                oVar.f5263m = i10;
                oVar.f5264n = z10;
                recyclerView.f5187q.K();
            }
        }

        boolean d(int i10) {
            if (this.f5474c != null) {
                int i11 = this.f5475d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f5474c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        void e(int i10, int i11) {
            this.f5472a = i10;
            this.f5473b = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f5479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5480e;

        c() {
        }

        public void a() {
            this.f5476a = false;
            this.f5477b = 0;
            this.f5478c = 0;
            this.f5479d = null;
            this.f5480e = 0;
        }
    }

    e() {
    }

    private void b() {
        c cVar;
        int size = this.f5468p.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f5468p.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f5196u0.c(recyclerView, false);
                i10 += recyclerView.f5196u0.f5475d;
            }
        }
        this.f5471s.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f5468p.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f5196u0;
                int iAbs = Math.abs(bVar.f5472a) + Math.abs(bVar.f5473b);
                for (int i14 = 0; i14 < bVar.f5475d * 2; i14 += 2) {
                    if (i12 >= this.f5471s.size()) {
                        cVar = new c();
                        this.f5471s.add(cVar);
                    } else {
                        cVar = (c) this.f5471s.get(i12);
                    }
                    int[] iArr = bVar.f5474c;
                    int i15 = iArr[i14 + 1];
                    cVar.f5476a = i15 <= iAbs;
                    cVar.f5477b = iAbs;
                    cVar.f5478c = i15;
                    cVar.f5479d = recyclerView2;
                    cVar.f5480e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f5471s, f5467u);
    }

    private void c(c cVar, long j10) {
        RecyclerView.c0 c0VarI = i(cVar.f5479d, cVar.f5480e, cVar.f5476a ? LongCompanionObject.MAX_VALUE : j10);
        if (c0VarI == null || c0VarI.f5218b == null || !c0VarI.s() || c0VarI.t()) {
            return;
        }
        h((RecyclerView) c0VarI.f5218b.get(), j10);
    }

    private void d(long j10) {
        for (int i10 = 0; i10 < this.f5471s.size(); i10++) {
            c cVar = (c) this.f5471s.get(i10);
            if (cVar.f5479d == null) {
                return;
            }
            c(cVar, j10);
            cVar.a();
        }
    }

    static boolean e(RecyclerView recyclerView, int i10) {
        int iJ = recyclerView.f5193t.j();
        for (int i11 = 0; i11 < iJ; i11++) {
            RecyclerView.c0 c0VarF0 = RecyclerView.f0(recyclerView.f5193t.i(i11));
            if (c0VarF0.f5219c == i10 && !c0VarF0.t()) {
                return true;
            }
        }
        return false;
    }

    private void h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.R && recyclerView.f5193t.j() != 0) {
            recyclerView.T0();
        }
        b bVar = recyclerView.f5196u0;
        bVar.c(recyclerView, true);
        if (bVar.f5475d != 0) {
            try {
                z3.o.a("RV Nested Prefetch");
                recyclerView.f5198v0.f(recyclerView.A);
                for (int i10 = 0; i10 < bVar.f5475d * 2; i10 += 2) {
                    i(recyclerView, bVar.f5474c[i10], j10);
                }
                z3.o.b();
            } catch (Throwable th) {
                z3.o.b();
                throw th;
            }
        }
    }

    private RecyclerView.c0 i(RecyclerView recyclerView, int i10, long j10) {
        if (e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.u uVar = recyclerView.f5187q;
        try {
            recyclerView.F0();
            RecyclerView.c0 c0VarI = uVar.I(i10, false, j10);
            if (c0VarI != null) {
                if (!c0VarI.s() || c0VarI.t()) {
                    uVar.a(c0VarI, false);
                } else {
                    uVar.B(c0VarI.f5217a);
                }
            }
            return c0VarI;
        } finally {
            recyclerView.H0(false);
        }
    }

    public void a(RecyclerView recyclerView) {
        this.f5468p.add(recyclerView);
    }

    void f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f5469q == 0) {
            this.f5469q = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f5196u0.e(i10, i11);
    }

    void g(long j10) {
        b();
        d(j10);
    }

    public void j(RecyclerView recyclerView) {
        this.f5468p.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            z3.o.a("RV Prefetch");
            if (!this.f5468p.isEmpty()) {
                int size = this.f5468p.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f5468p.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f5470r);
                }
            }
        } finally {
            this.f5469q = 0L;
            z3.o.b();
        }
    }
}
