package k0;

import l9.p;
import l9.s;
import u.c1;
import x0.g2;
import x0.g4;
import x0.l3;
import x0.o;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f13057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1 f13058b = new c1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2 f13059c = x0.a5.f(null, x0.a5.n());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements g0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f13060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qc.d f13061b = qc.g.b(0, null, null, 7, null);

        public a(i iVar) {
            this.f13060a = iVar;
        }

        public final Object a(c9.e eVar) {
            Object objK = this.f13061b.k(eVar);
            return objK == d9.b.f() ? objK : n0.f23721a;
        }

        public final i b() {
            return this.f13060a;
        }

        @Override // g0.g
        public void close() {
            this.f13061b.n(n0.f23721a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.l {

        final c u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f13063t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ a f13065v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c cVar, a aVar, c9.e eVar) {
            super(1, eVar);
            this.u = cVar;
            this.f13065v = aVar;
        }

        public final c9.e D(c9.e eVar) {
            return new b(this.u, this.f13065v, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object m(c9.e eVar) {
            return ((b) D(eVar)).z(n0.f23721a);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((c9.e) codexArg1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f13063t;
            try {
                if (i10 == 0) {
                    y.b(obj);
                    this.u.j(this.f13065v);
                    a aVar = this.f13065v;
                    this.f13063t = 1;
                    if (aVar.a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y.b(obj);
                }
                this.u.j(null);
                return n0.f23721a;
            } catch (Throwable th) {
                this.u.j(null);
                throw th;
            }
        }
    }

    public c(s sVar) {
        this.f13057a = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(c cVar, l9.a aVar, int i10, o oVar, int i11) {
        cVar.d(aVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f(c cVar, l9.a aVar, int i10, o oVar, int i11) {
        cVar.d(aVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }

    private final a i() {
        return (a) this.f13059c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        this.f13059c.setValue(aVar);
    }

    @Override // k0.j
    public Object a(i iVar, c9.e eVar) {
        Object objE = c1.e(this.f13058b, null, new b(this, new a(iVar), null), eVar, 1, null);
        return objE == d9.b.f() ? objE : n0.f23721a;
    }

    public final void d(final l9.a aVar, o oVar, final int i10) {
        int i11;
        final l9.a aVar2;
        o oVarP = oVar.p(723898654);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(this) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(723898654, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            a aVarI = i();
            if (aVarI == null) {
                if (x0.y.L()) {
                    x0.y.T();
                }
                g4 g4VarW = oVarP.w();
                if (g4VarW != null) {
                    g4VarW.a(new p() { // from class: k0.a
                        @Override // l9.p
                        public final Object u(Object obj, Object obj2) {
                            return c.e(c.this, aVar, i10, (o) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            aVar2 = aVar;
            this.f13057a.v(aVarI, aVarI.b(), aVar2, oVarP, Integer.valueOf((i11 << 6) & 896));
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            aVar2 = aVar;
            oVarP.z();
        }
        g4 g4VarW2 = oVarP.w();
        if (g4VarW2 != null) {
            g4VarW2.a(new p() { // from class: k0.b
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c.f(c.this, aVar2, i10, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void h() {
        a aVarI = i();
        if (aVarI != null) {
            aVarI.close();
        }
    }
}
