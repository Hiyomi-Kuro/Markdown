package androidx.compose.ui.focus;

import java.util.Spliterator;
import j2.__NativeAlias_j1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2371b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k f2372c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f2373d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k f2374e = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f2375a = new z0.c(new p1.n[16], 0);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final k a() {
            return k.f2373d;
        }

        public final k b() {
            return k.f2372c;
        }

        public final k c() {
            return k.f2374e;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f2376q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(1);
            this.f2376q = i10;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(q qVar) {
            return Boolean.valueOf(qVar.K(this.f2376q));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q) codexArg1);
        }
    }

    public static /* synthetic */ boolean g(k kVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = d.f2344b.b();
        }
        return kVar.f(i10);
    }

    public final boolean d(l9.l lVar) {
        a aVar = f2371b;
        if (this == aVar.b()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == aVar.a()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this.f2375a.n() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        z0.c cVar = this.f2375a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        boolean z10 = false;
        for (int i10 = 0; i10 < iN; i10++) {
            p1.n nVar = (p1.n) objArr[i10];
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
            if (!nVar.B().I1()) {
                g2.a.b("visitChildren called on an unattached node");
            }
            z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
            k1.n.c cVarZ1 = nVar.B().z1();
            if (cVarZ1 == null) {
                j2.l.c(cVar2, nVar.B(), false);
            } else {
                cVar2.b(cVarZ1);
            }
            while (cVar2.n() != 0) {
                k1.n.c cVarI = (k1.n.c) cVar2.t(cVar2.n() - 1);
                if ((cVarI.y1() & iA) == 0) {
                    j2.l.c(cVar2, cVarI, false);
                } else {
                    while (cVarI != null) {
                        if ((cVarI.D1() & iA) != 0) {
                            z0.c cVar3 = null;
                            while (cVarI != null) {
                                if (cVarI instanceof q) {
                                    q qVar = (q) cVarI;
                                    if (qVar.j2().q() ? ((Boolean) lVar.m(qVar)).booleanValue() : w.k(qVar, d.f2344b.b(), lVar)) {
                                        z10 = true;
                                        break;
                                    }
                                } else if (((cVarI.D1() & iA) != 0) && (cVarI instanceof j2.n)) {
                                    int i11 = 0;
                                    for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVarI = cVarF2;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar3.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar3.b(cVarF2);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar3);
                            }
                            break;
                        }
                        cVarI = cVarI.z1();
                    }
                }
            }
        }
        return z10;
    }

    public final z0.c e() {
        return this.f2375a;
    }

    public final boolean f(int i10) {
        return d(new b(i10));
    }
}
