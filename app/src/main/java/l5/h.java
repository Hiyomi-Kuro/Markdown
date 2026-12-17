package l5;

import java.util.Spliterator;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import l9.p;
import m9.q;
import m9.t;
import m9.v;
import x0.g4;
import x0.o;
import x0.r5;
import x0.y;
import y4.r;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends q implements l9.a {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f13809y = new a();

        a() {
            super(0, l5.a.class, "<init>", "<init>()V", 0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final l5.a b() {
            return new l5.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f13810q = new b();

        b() {
            super(2);
        }

        public final void a(l5.a aVar, String str) {
            aVar.i(str);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((l5.a) obj, (String) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f13811q = new c();

        c() {
            super(2);
        }

        public final void a(l5.a aVar, y4.p pVar) {
            aVar.c(pVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((l5.a) obj, (y4.p) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f13812q = new d();

        d() {
            super(2);
        }

        public final void a(l5.a aVar, i iVar) {
            aVar.h(iVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((l5.a) obj, (i) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f13813q = new e();

        e() {
            super(2);
        }

        public final void a(l5.a aVar, int i10) {
            aVar.g(i10);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((l5.a) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f13814q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y4.p f13815r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ i f13816s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f13817t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f13818u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f13819v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, y4.p pVar, i iVar, int i10, int i11, int i12) {
            super(2);
            this.f13814q = str;
            this.f13815r = pVar;
            this.f13816s = iVar;
            this.f13817t = i10;
            this.f13818u = i11;
            this.f13819v = i12;
        }

        public final void a(o oVar, int i10) {
            h.a(this.f13814q, this.f13815r, this.f13816s, this.f13817t, oVar, this.f13818u | 1, this.f13819v);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public static final void a(String str, y4.p pVar, i iVar, int i10, o oVar, int i11, int i12) {
        int i13;
        o oVarP = oVar.p(-192911377);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (oVarP.U(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= oVarP.U(pVar) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= ((i12 & 4) == 0 && oVarP.U(iVar)) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        int i15 = i12 & 8;
        if (i15 != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= oVarP.i(i10) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i13 & 1171) == 1170 && oVarP.t()) {
            oVarP.z();
        } else {
            oVarP.o();
            if ((i11 & 1) == 0 || oVarP.H()) {
                if (i14 != 0) {
                    pVar = y4.p.f23596a;
                }
                if ((i12 & 4) != 0) {
                    iVar = g.f13805a.b();
                    i13 &= -897;
                }
                if (i15 != 0) {
                    i10 = IntCompanionObject.MAX_VALUE;
                }
            } else {
                oVarP.z();
                if ((i12 & 4) != 0) {
                    i13 &= -897;
                }
            }
            oVarP.T();
            if (y.L()) {
                y.U(-192911377, i13, -1, "androidx.glance.text.Text (Text.kt:43)");
            }
            a aVar = a.f13809y;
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
            o oVarA = r5.a(oVarP);
            r5.b(oVarA, str, b.f13810q);
            r5.b(oVarA, pVar, c.f13811q);
            r5.b(oVarA, iVar, d.f13812q);
            e eVar = e.f13813q;
            if (oVarA.m() || !t.a(oVarA.g(), Integer.valueOf(i10))) {
                oVarA.L(Integer.valueOf(i10));
                oVarA.r(Integer.valueOf(i10), eVar);
            }
            oVarP.R();
            oVarP.Q();
            oVarP.Q();
            if (y.L()) {
                y.T();
            }
        }
        y4.p pVar2 = pVar;
        i iVar2 = iVar;
        int i16 = i10;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new f(str, pVar2, iVar2, i16, i11, i12));
        }
    }
}
