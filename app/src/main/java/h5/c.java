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
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f11580y = new a();

        a() {
            super(0, h.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final h b() {
            return new h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f11581q = new b();

        b() {
            super(2);
        }

        public final void a(h hVar, y4.p pVar) {
            hVar.c(pVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((h) obj, (y4.p) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: renamed from: h5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0205c extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0205c f11582q = new C0205c();

        C0205c() {
            super(2);
        }

        public final void a(h hVar, int i10) {
            hVar.k(i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((h) obj, ((h5.a.b) obj2).j());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f11583q = new d();

        d() {
            super(2);
        }

        public final void a(h hVar, int i10) {
            hVar.l(i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((h) obj, ((h5.a.c) obj2).j());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ y4.p f11584q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f11585r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f11586s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.q f11587t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f11588u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f11589v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(y4.p pVar, int i10, int i11, l9.q qVar, int i12, int i13) {
            super(2);
            this.f11584q = pVar;
            this.f11585r = i10;
            this.f11586s = i11;
            this.f11587t = qVar;
            this.f11588u = i12;
            this.f11589v = i13;
        }

        public final void a(x0.o oVar, int i10) {
            c.a(this.f11584q, this.f11585r, this.f11586s, this.f11587t, oVar, this.f11588u | 1, this.f11589v);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public static final void a(y4.p pVar, int i10, int i11, l9.q qVar, x0.o oVar, int i12, int i13) {
        int i14;
        x0.o oVarP = oVar.p(-1883910253);
        int i15 = i13 & 1;
        if (i15 != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (oVarP.U(pVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i16 = i13 & 2;
        if (i16 != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= oVarP.i(i10) ? 32 : 16;
        }
        int i17 = i13 & 4;
        if (i17 != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= oVarP.i(i11) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i13 & 8) != 0) {
            i14 |= 3072;
        } else if ((i12 & 3072) == 0) {
            i14 |= oVarP.U(qVar) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i14 & 1171) == 1170 && oVarP.t()) {
            oVarP.z();
        } else {
            if (i15 != 0) {
                pVar = y4.p.f23596a;
            }
            if (i16 != 0) {
                i10 = h5.a.f11544c.e();
            }
            if (i17 != 0) {
                i11 = h5.a.f11544c.d();
            }
            if (y.L()) {
                y.U(-1883910253, i14, -1, "androidx.glance.layout.Column (Column.kt:87)");
            }
            a aVar = a.f11580y;
            oVarP.e(578571862);
            oVarP.e(-548224868);
            if (!(oVarP.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVarP.x();
            if (oVarP.m()) {
                oVarP.f(aVar);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, pVar, b.f11581q);
            r5.b(oVarA, h5.a.b.d(i11), C0205c.f11582q);
            r5.b(oVarA, h5.a.c.d(i10), d.f11583q);
            qVar.l(h5.e.f11590a, oVarP, Integer.valueOf(((i14 >> 6) & 112) | 6));
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (y.L()) {
                y.T();
            }
        }
        y4.p pVar2 = pVar;
        int i18 = i10;
        int i19 = i11;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new e(pVar2, i18, i19, qVar, i12, i13));
        }
    }
}
