package a5;

import android.os.Build;
import android.os.Bundle;
import java.util.Spliterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.h3;
import x0.r5;
import nativeprobe.alias.F1GStaticOwner;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x0_0e8c43 f706q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f707r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f708s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f709t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(__NativeAlias_x0_0e8c43 x0Var, long j10, l9.p pVar, int i10) {
            super(2);
            this.f706q = x0Var;
            this.f707r = j10;
            this.f708s = pVar;
            this.f709t = i10;
        }

        public final void a(x0.o oVar, int i10) {
            w0.a(this.f706q, this.f707r, this.f708s, oVar, this.f709t | 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f710q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10) {
            super(0);
            this.f710q = j10;
        }

        public final long a() {
            return this.f710q;
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            return f3.l.c(a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f711q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f712r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x0_0e8c43 f713s;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        /* synthetic */ static final class a extends m9.q implements l9.a {

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public static final a f714y = new a();

            a() {
                super(0, t.class, "<init>", "<init>()V", 0);
            }

            @Override // l9.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public final t b() {
                return new t();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final b f715q = new b();

            b() {
                super(2);
            }

            public final void a(t tVar, long j10) {
                tVar.k(j10);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                a((t) obj, ((f3.l) obj2).k());
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: renamed from: a5.w0$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0008c extends m9.v implements l9.p {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0008c f716q = new C0008c();

            C0008c() {
                super(2);
            }

            public final void a(t tVar, __NativeAlias_x0_0e8c43 x0Var) {
                tVar.l(x0Var);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                a((t) obj, (__NativeAlias_x0_0e8c43) obj2);
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l9.p pVar, long j10, __NativeAlias_x0_0e8c43 x0Var) {
            super(2);
            this.f711q = pVar;
            this.f712r = j10;
            this.f713s = x0Var;
        }

        public final void a(x0.o oVar, int i10) {
            if ((i10 & 3) == 2 && oVar.t()) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1209815847, i10, -1, "androidx.glance.appwidget.SizeBox.<anonymous> (SizeBox.kt:74)");
            }
            a aVar = a.f714y;
            long j10 = this.f712r;
            __NativeAlias_x0_0e8c43 x0Var = this.f713s;
            l9.p pVar = this.f711q;
            oVar.e(578571862);
            oVar.e(-548224868);
            if (!(oVar.u() instanceof y4.b)) {
                x0.i.d();
            }
            oVar.x();
            if (oVar.m()) {
                oVar.f(aVar);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, f3.l.c(j10), b.f715q);
            r5.b(oVarA, x0Var, C0008c.f716q);
            pVar.u(oVar, 0);
            oVar.R();
            oVar.Q();
            oVar.Q();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f717q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x0_0e8c43 f718r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f719s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ int f720t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, __NativeAlias_x0_0e8c43 x0Var, l9.p pVar, int i10) {
            super(2);
            this.f717q = j10;
            this.f718r = x0Var;
            this.f719s = pVar;
            this.f720t = i10;
        }

        public final void a(x0.o oVar, int i10) {
            w0.b(this.f717q, this.f718r, this.f719s, oVar, this.f720t | 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public static final void a(__NativeAlias_x0_0e8c43 x0Var, long j10, l9.p pVar, x0.o oVar, int i10) {
        int i11;
        l9.p pVar2;
        List listF;
        x0.o oVarP = oVar.p(1526030150);
        if ((i10 & 6) == 0) {
            int i12 = i10 & 8;
            i11 = (oVarP.U(x0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.j(j10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            pVar2 = pVar;
            i11 |= oVarP.U(pVar2) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        } else {
            pVar2 = pVar;
        }
        if ((i11 & 147) == 146 && oVarP.t()) {
            oVarP.z();
        } else {
            if (x0.y.L()) {
                x0.y.U(1526030150, i11, -1, "androidx.glance.appwidget.ForEachSize (SizeBox.kt:94)");
            }
            if (x0Var instanceof __NativeAlias_x0_0e8c43.b) {
                oVarP.e(-1173540356);
                oVarP.Q();
                listF = z8.u.e(f3.l.c(j10));
            } else {
                if (!(x0Var instanceof __NativeAlias_x0_0e8c43.a)) {
                    oVarP.e(-1173645715);
                    oVarP.Q();
                    throw new y8.t();
                }
                oVarP.e(-1173538668);
                if (Build.VERSION.SDK_INT >= 31) {
                    oVarP.e(-2019914396);
                    Bundle bundle = (Bundle) oVarP.A(k.a());
                    oVarP.e(-1173535336);
                    boolean zJ = oVarP.j(j10);
                    Object objG = oVarP.g();
                    if (zJ || objG == x0.o.f22761a.a()) {
                        objG = new b(j10);
                        oVarP.L(objG);
                    }
                    oVarP.Q();
                    listF = g.d(bundle, (l9.a) objG);
                    oVarP.Q();
                } else {
                    oVarP.e(-2019826759);
                    listF = g.f((Bundle) oVarP.A(k.a()));
                    if (listF.isEmpty()) {
                        listF = z8.u.e(f3.l.c(j10));
                    }
                    oVarP.Q();
                }
                oVarP.Q();
            }
            List listW = z8.u.W(listF);
            ArrayList arrayList = new ArrayList(z8.u.w(listW, 10));
            Iterator it = listW.iterator();
            while (it.hasNext()) {
                b(((f3.l) it.next()).k(), x0Var, pVar2, oVarP, ((i11 << 3) & 112) | (i11 & 896));
                arrayList.add(y8.n0.f23721a);
                pVar2 = pVar;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new a(x0Var, j10, pVar, i10));
        }
    }

    public static final void b(long j10, __NativeAlias_x0_0e8c43 x0Var, l9.p pVar, x0.o oVar, int i10) {
        int i11;
        x0.o oVarP = oVar.p(-53921383);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.j(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            int i12 = i10 & 64;
            i11 |= oVarP.U(x0Var) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.U(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i11 & 147) == 146 && oVarP.t()) {
            oVarP.z();
        } else {
            if (x0.y.L()) {
                x0.y.U(-53921383, i11, -1, "androidx.glance.appwidget.SizeBox (SizeBox.kt:72)");
            }
            x0.j0.d(new h3[]{y4.h.d().d(f3.l.c(j10))}, F1GStaticOwner.remember(oVarP, -1209815847, true, new c(pVar, j10, x0Var)), oVarP, 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new d(j10, x0Var, pVar, i10));
        }
    }
}
