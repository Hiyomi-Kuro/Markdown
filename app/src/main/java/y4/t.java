package y4;

import java.util.Spliterator;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f23601y = new a();

        a() {
            super(0, j.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final j b() {
            return new j();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f23602q = new b();

        b() {
            super(2);
        }

        public final void a(j jVar, u uVar) {
            jVar.i(uVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((j) obj, (u) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f23603q = new c();

        c() {
            super(2);
        }

        public final void a(j jVar, p pVar) {
            jVar.c(pVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((j) obj, (p) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f23604q = new d();

        d() {
            super(2);
        }

        public final void a(j jVar, int i10) {
            jVar.h(i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((j) obj, ((h5.f) obj2).j());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f23605q = new e();

        e() {
            super(2);
        }

        public final void a(j jVar, y4.e eVar) {
            jVar.g(eVar != null ? eVar.a() : null);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((j) obj, (y4.e) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ u f23606q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f23607r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ p f23608s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f23609t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ y4.e f23610u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f23611v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ int f23612w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(u uVar, String str, p pVar, int i10, y4.e eVar, int i11, int i12) {
            super(2);
            this.f23606q = uVar;
            this.f23607r = str;
            this.f23608s = pVar;
            this.f23609t = i10;
            this.f23610u = eVar;
            this.f23611v = i11;
            this.f23612w = i12;
        }

        public final void a(x0.o oVar, int i10) {
            t.a(this.f23606q, this.f23607r, this.f23608s, this.f23609t, this.f23610u, oVar, this.f23611v | 1, this.f23612w);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f23613q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str) {
            super(1);
            this.f23613q = str;
        }

        public final void a(i5.g gVar) {
            i5.e.a(gVar, this.f23613q);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((i5.g) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class h extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final h f23614q = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object a(Object obj, p.b bVar) {
            return bVar instanceof i5.b ? bVar : obj;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((Object) obj, (p.b) obj2);
        }
    }

    public static final void a(u uVar, String str, p pVar, int i10, y4.e eVar, x0.o oVar, int i11, int i12) {
        int i13;
        p pVarA;
        p pVar2;
        int i14;
        y4.e eVar2 = eVar;
        x0.o oVarP = oVar.p(491792371);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            int i15 = i11 & 8;
            i13 = (oVarP.U(uVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= oVarP.U(str) ? 32 : 16;
        }
        int i16 = i12 & 4;
        if (i16 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= oVarP.U(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        int i17 = i12 & 8;
        if (i17 != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= oVarP.i(i10) ? 2048 : Spliterator.IMMUTABLE;
        }
        int i18 = i12 & 16;
        if (i18 != 0) {
            i13 |= 24576;
        } else if ((i11 & 24576) == 0) {
            int i19 = 32768 & i11;
            i13 |= oVarP.U(eVar2) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if ((i13 & 9363) == 9362 && oVarP.t()) {
            oVarP.z();
            pVar2 = pVar;
            i14 = i10;
        } else {
            p pVar3 = i16 != 0 ? p.f23596a : pVar;
            int iC = i17 != 0 ? h5.f.f11591b.c() : i10;
            if (i18 != 0) {
                eVar2 = null;
            }
            if (y.L()) {
                y.U(491792371, i13, -1, "androidx.glance.Image (Image.kt:153)");
            }
            oVarP.e(135631275);
            if (str != null) {
                oVarP.e(135633130);
                boolean zU = oVarP.U(str);
                Object objG = oVarP.g();
                if (zU || objG == x0.o.f22761a.a()) {
                    objG = new g(str);
                    oVarP.L(objG);
                }
                oVarP.Q();
                pVarA = i5.c.a(pVar3, (l9.l) objG);
            } else {
                pVarA = pVar3;
            }
            oVarP.Q();
            a aVar = a.f23601y;
            oVarP.e(-1115894518);
            oVarP.e(1886828752);
            if (!(oVarP.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVarP.x();
            if (oVarP.m()) {
                oVarP.f(new r(aVar));
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, uVar, b.f23602q);
            r5.b(oVarA, pVarA, c.f23603q);
            r5.b(oVarA, h5.f.d(iC), d.f23604q);
            r5.b(oVarA, eVar2, e.f23605q);
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (y.L()) {
                y.T();
            }
            pVar2 = pVar3;
            i14 = iC;
        }
        y4.e eVar3 = eVar2;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new f(uVar, str, pVar2, i14, eVar3, i11, i12));
        }
    }

    public static final u b(int i10) {
        return new y4.a(i10);
    }

    public static final boolean c(j jVar) {
        List list;
        String str = null;
        i5.b bVar = (i5.b) jVar.a().b(null, h.f23614q);
        i5.a aVarE = bVar != null ? bVar.e() : null;
        if (aVarE != null && (list = (List) aVarE.c(i5.d.f11925a.a())) != null) {
            str = (String) list.get(0);
        }
        return str == null || str.length() == 0;
    }
}
