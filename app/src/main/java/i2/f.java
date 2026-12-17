package i2;

import j2.__NativeAlias_j1_bf2635;
import j2.n0;
import j2.__NativeAlias_t1_bf2635;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import k1.n;
import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final __NativeAlias_t1_bf2635 f11815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z0.c f11816b = new z0.c(new j2.c[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z0.c f11817c = new z0.c(new c[16], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z0.c f11818d = new z0.c(new n0[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z0.c f11819e = new z0.c(new c[16], 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11820f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {
        final f owner;

        a(f owner) {
            super(0);
            this.owner = owner;
        }

        public final void a() {
            this.owner.e();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public f(__NativeAlias_t1_bf2635 t1Var) {
        this.f11815a = t1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    private final void c(n.c cVar, c cVar2, Set set) {
        int iA = __NativeAlias_j1_bf2635.a(32);
        if (!cVar.B().I1()) {
            g2.a.b("visitSubtreeIf called on an unattached node");
        }
        z0.c cVar3 = new z0.c(new n.c[16], 0);
        n.c cVarZ1 = cVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar3, cVar.B(), false);
        } else {
            cVar3.b(cVarZ1);
        }
        while (cVar3.n() != 0) {
            n.c cVar4 = (n.c) cVar3.t(cVar3.n() - 1);
            if ((cVar4.y1() & iA) != 0) {
                n.c cVarZ2 = cVar4;
                while (true) {
                    if (cVarZ2 != null) {
                        if ((cVarZ2.D1() & iA) != 0) {
                            n.c cVar5 = cVarZ2;
                            z0.c cVar6 = null;
                            while (cVar5 != null) {
                                if (cVar5 instanceof i) {
                                    i iVar = (i) cVar5;
                                    if (iVar instanceof j2.c) {
                                        j2.c cVar7 = (j2.c) iVar;
                                        if ((cVar7.e2() instanceof d) && cVar7.f2().contains(cVar2)) {
                                            set.add(iVar);
                                        }
                                    }
                                    if (iVar.G0().a(cVar2)) {
                                        break;
                                    }
                                } else if ((cVar5.D1() & iA) != 0 && (cVar5 instanceof j2.n)) {
                                    n.c cVarF2 = ((j2.n) cVar5).f2();
                                    int i10 = 0;
                                    while (cVarF2 != null) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVar5 = cVarF2;
                                            } else {
                                                if (cVar6 == null) {
                                                    cVar6 = new z0.c(new n.c[16], 0);
                                                }
                                                if (cVar5 != null) {
                                                    cVar6.b(cVar5);
                                                    cVar5 = null;
                                                }
                                                cVar6.b(cVarF2);
                                            }
                                        }
                                        cVarF2 = cVarF2.z1();
                                    }
                                    if (i10 == 1) {
                                        continue;
                                    }
                                }
                                cVar5 = j2.l.i(cVar6);
                            }
                        }
                        cVarZ2 = cVarZ2.z1();
                    }
                }
            }
            j2.l.c(cVar3, cVar4, false);
        }
    }

    public final void a(j2.c cVar, c cVar2) {
        this.f11816b.b(cVar);
        this.f11817c.b(cVar2);
        b();
    }

    public final void b() {
        if (this.f11820f) {
            return;
        }
        this.f11820f = true;
        this.f11815a.J(new a(this));
    }

    public final void d(j2.c cVar, c cVar2) {
        this.f11818d.b(j2.l.p(cVar));
        this.f11819e.b(cVar2);
        b();
    }

    public final void e() {
        this.f11820f = false;
        HashSet hashSet = new HashSet();
        z0.c cVar = this.f11818d;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            c cVar2 = (c) this.f11819e.f24249p[i10];
            if (n0Var.s0().k().I1()) {
                c(n0Var.s0().k(), cVar2, hashSet);
            }
        }
        this.f11818d.k();
        this.f11819e.k();
        z0.c cVar3 = this.f11816b;
        Object[] objArr2 = cVar3.f24249p;
        int iN2 = cVar3.n();
        for (int i11 = 0; i11 < iN2; i11++) {
            j2.c cVar4 = (j2.c) objArr2[i11];
            c cVar5 = (c) this.f11817c.f24249p[i11];
            if (cVar4.I1()) {
                c(cVar4, cVar5, hashSet);
            }
        }
        this.f11816b.k();
        this.f11817c.k();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((j2.c) it.next()).k2();
        }
    }

    public final void f(j2.c cVar, c cVar2) {
        this.f11816b.b(cVar);
        this.f11817c.b(cVar2);
        b();
    }
}
