package h5;

import java.util.Spliterator;
import kotlin.uuid.Uuid;
import m9.v;
import x0.g4;
import x0.r5;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f11572y = new a();

        a() {
            super(0, g.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final g b() {
            return new g();
        }
    }

    /* JADX INFO: renamed from: h5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0204b extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0204b f11573q = new C0204b();

        C0204b() {
            super(2);
        }

        public final void a(g gVar, y4.p pVar) {
            gVar.c(pVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((g) obj, (y4.p) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f11574q = new c();

        c() {
            super(2);
        }

        public final void a(g gVar, h5.a aVar) {
            gVar.j(aVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((g) obj, (h5.a) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ y4.p f11575q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ h5.a f11576r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f11577s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f11578t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f11579u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(y4.p pVar, h5.a aVar, l9.p pVar2, int i10, int i11) {
            super(2);
            this.f11575q = pVar;
            this.f11576r = aVar;
            this.f11577s = pVar2;
            this.f11578t = i10;
            this.f11579u = i11;
        }

        public final void a(x0.o oVar, int i10) {
            b.a(this.f11575q, this.f11576r, this.f11577s, oVar, this.f11578t | 1, this.f11579u);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public static final void a(y4.p pVar, h5.a aVar, l9.p pVar2, x0.o oVar, int i10, int i11) {
        int i12;
        x0.o oVarP = oVar.p(1959221577);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(aVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.U(pVar2) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i12 & 147) == 146 && oVarP.t()) {
            oVarP.z();
        } else {
            if (i13 != 0) {
                pVar = y4.p.f23596a;
            }
            if (i14 != 0) {
                aVar = h5.a.f11544c.f();
            }
            if (y.L()) {
                y.U(1959221577, i12, -1, "androidx.glance.layout.Box (Box.kt:64)");
            }
            a aVar2 = a.f11572y;
            oVarP.e(578571862);
            int i15 = i12 & 896;
            oVarP.e(-548224868);
            if (!(oVarP.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVarP.x();
            if (oVarP.m()) {
                oVarP.f(aVar2);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, pVar, C0204b.f11573q);
            r5.b(oVarA, aVar, c.f11574q);
            pVar2.u(oVarP, Integer.valueOf((i15 >> 6) & 14));
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (y.L()) {
                y.T();
            }
        }
        y4.p pVar3 = pVar;
        h5.a aVar3 = aVar;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new d(pVar3, aVar3, pVar2, i10, i11));
        }
    }
}
