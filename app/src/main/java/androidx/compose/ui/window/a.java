package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.platform.c2;
import androidx.compose.ui.platform.r0;
import h2.c0;
import h2.d0;
import h2.e0;
import h2.f0;
import h2.q;
import java.util.Spliterator;
import java.util.List;
import java.util.UUID;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import l9.p;
import m9.t;
import m9.v;
import p.r;
import q2.b0;
import q2.z;
import x0.a0;
import x0.a5;
import x0.b1;
import x0.g3;
import x0.g4;
import c.j0;
import x0.k0;
import x0.l3;
import x0.n5;
import x0.o;
import x0.r5;
import x0.__NativeAlias_x0_2c7c1a;
import x0.y;
import x0.__NativeAlias_y0_2c7c1a;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g3 f3231a = x0.j0.h(null, C0043a.f3232q, 1, null);

    /* JADX INFO: renamed from: androidx.compose.ui.window.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0043a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0043a f3232q = new C0043a();

        C0043a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String b() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3233q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.a f3234r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m f3235s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f3236t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ f3.v f3237u;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0044a implements __NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.window.f f3238a;

            public C0044a(androidx.compose.ui.window.f fVar) {
                this.f3238a = fVar;
            }


            public void a() {
                this.f3238a.e();
                this.f3238a.m();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.window.f fVar, l9.a aVar, m mVar, String str, f3.v vVar) {
            super(1);
            this.f3233q = fVar;
            this.f3234r = aVar;
            this.f3235s = mVar;
            this.f3236t = str;
            this.f3237u = vVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final __NativeAlias_x0_2c7c1a a(__NativeAlias_y0_2c7c1a y0Var) {
            this.f3233q.r();
            this.f3233q.t(this.f3234r, this.f3235s, this.f3236t, this.f3237u);
            return new C0044a(this.f3233q);
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((__NativeAlias_y0_2c7c1a) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3239q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.a f3240r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m f3241s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ String f3242t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ f3.v f3243u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.ui.window.f fVar, l9.a aVar, m mVar, String str, f3.v vVar) {
            super(0);
            this.f3239q = fVar;
            this.f3240r = aVar;
            this.f3241s = mVar;
            this.f3242t = str;
            this.f3243u = vVar;
        }

        public final void a() {
            this.f3239q.t(this.f3240r, this.f3241s, this.f3242t, this.f3243u);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3244q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l f3245r;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0045a implements __NativeAlias_x0_2c7c1a {

            public void a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.window.f fVar, l lVar) {
            super(1);
            this.f3244q = fVar;
            this.f3245r = lVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final __NativeAlias_x0_2c7c1a a(__NativeAlias_y0_2c7c1a y0Var) {
            this.f3244q.setPositionProvider(this.f3245r);
            this.f3244q.x();
            return new C0045a();
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((__NativeAlias_y0_2c7c1a) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f3246t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f3247u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3248v;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0046a extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0046a f3249q = new C0046a();

            C0046a() {
                super(1);
            }

            public final void a(long j10) {
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a(((Number) obj).longValue());
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.ui.window.f fVar, c9.e eVar) {
            super(2, eVar);
            this.f3248v = fVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f3248v, eVar);
            eVar2.f3247u = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029  */
        /* JADX WARN: Code duplicated, block: B:13:0x0035 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r3.f3246t
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.f3247u
                oc.j0 r1 = (oc.j0) r1
                y8.y.b(r4)
                goto L36
            L13:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L1b:
                y8.y.b(r4)
                java.lang.Object r4 = r3.f3247u
                oc.j0 r4 = (oc.j0) r4
                r1 = r4
            L23:
                boolean r4 = oc.k0.h(r1)
                if (r4 == 0) goto L3c
                androidx.compose.ui.window.a$e$a r4 = androidx.compose.ui.window.a.e.C0046a.f3249q
                r3.f3247u = r1
                r3.f3246t = r2
                java.lang.Object r4 = androidx.compose.ui.platform.v2.a(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.f r4 = r3.f3248v
                r4.p()
                goto L23
            L3c:
                y8.n0 r4 = y8.n0.f23721a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.window.a.e.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3250q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.ui.window.f fVar) {
            super(1);
            this.f3250q = fVar;
        }

        public final void a(q qVar) {
            q qVarB0 = qVar.b0();
            t.b(qVarB0);
            this.f3250q.v(qVarB0);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((q) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f3.v f3252b;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0047a extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0047a f3253q = new C0047a();

            C0047a() {
                super(1);
            }

            public final void a(s.a aVar) {
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((s.a) obj);
                return n0.f23721a;
            }
        }

        g(androidx.compose.ui.window.f fVar, f3.v vVar) {
            this.f3251a = fVar;
            this.f3252b = vVar;
        }

        @Override // h2.d0
        public /* synthetic */ int b(h2.m mVar, List list, int i10) {
            return c0.d(this, mVar, list, i10);
        }

        @Override // h2.d0
        public final e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
            this.f3251a.setParentLayoutDirection(this.f3252b);
            return f0.b(lVar, 0, 0, null, C0047a.f3253q, 4, null);
        }

        @Override // h2.d0
        public /* synthetic */ int d(h2.m mVar, List list, int i10) {
            return c0.c(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int h(h2.m mVar, List list, int i10) {
            return c0.a(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int i(h2.m mVar, List list, int i10) {
            return c0.b(this, mVar, list, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l f3254q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.a f3255r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ m f3256s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p f3257t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ int f3258u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f3259v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l lVar, l9.a aVar, m mVar, p pVar, int i10, int i11) {
            super(2);
            this.f3254q = lVar;
            this.f3255r = aVar;
            this.f3256s = mVar;
            this.f3257t = pVar;
            this.f3258u = i10;
            this.f3259v = i11;
        }

        public final void a(o oVar, int i10) {
            a.a(this.f3254q, this.f3255r, this.f3256s, this.f3257t, oVar, l3.a(this.f3258u | 1), this.f3259v);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final i f3260q = new i();

        i() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UUID b() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.window.f f3261q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n5 f3262r;

        /* JADX INFO: renamed from: androidx.compose.ui.window.a$j$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0048a extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0048a f3263q = new C0048a();

            C0048a() {
                super(1);
            }

            public final void a(b0 b0Var) {
                z.x(b0Var);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((b0) obj);
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.window.f f3264q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.window.f fVar) {
                super(1);
                this.f3264q = fVar;
            }

            public final void a(long j10) {
                this.f3264q.m3setPopupContentSizefhxjrPA(f3.t.b(j10));
                this.f3264q.x();
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a(((f3.t) obj).h());
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(androidx.compose.ui.window.f fVar, n5 n5Var) {
            super(2);
            this.f3261q = fVar;
            this.f3262r = n5Var;
        }

        public final void a(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(-297523940, i10, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:317)");
            }
            k1.n.a aVar = k1.n.f13140a;
            Object objG = oVar.g();
            o.a aVar2 = o.f22761a;
            if (objG == aVar2.a()) {
                objG = C0048a.f3263q;
                oVar.L(objG);
            }
            k1.n nVarD = q2.q.d(aVar, false, (l9.l) objG, 1, null);
            boolean zL = oVar.l(this.f3261q);
            androidx.compose.ui.window.f fVar = this.f3261q;
            Object objG2 = oVar.g();
            if (zL || objG2 == aVar2.a()) {
                objG2 = new b(fVar);
                oVar.L(objG2);
            }
            k1.n nVarA = o1.a.a(androidx.compose.ui.layout.__NativeAlias_p_c42ee6.a(nVarD, (l9.l) objG2), this.f3261q.getCanCalculatePosition() ? 1.0f : 0.0f);
            p pVarB = a.b(this.f3262r);
            Object objG3 = oVar.g();
            if (objG3 == aVar2.a()) {
                objG3 = androidx.compose.ui.window.b.f3265a;
                oVar.L(objG3);
            }
            d0 d0Var = (d0) objG3;
            int iA = r.a(x0.i.b(oVar, 0));
            k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar3 = j2.g.f12423f;
            l9.a aVarA = aVar3.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            o oVarA = r5.a(oVar);
            r5.b(oVarA, d0Var, aVar3.c());
            r5.b(oVarA, k0VarG, aVar3.e());
            p pVarB2 = aVar3.b();
            if (oVarA.m() || !t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB2);
            }
            r5.b(oVarA, nVarE, aVar3.d());
            pVarB.u(oVar, 0);
            oVar.R();
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:109:0x020b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225  */
    /* JADX WARN: Code duplicated, block: B:114:0x022b  */
    /* JADX WARN: Code duplicated, block: B:117:0x024c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0252  */
    /* JADX WARN: Code duplicated, block: B:122:0x027c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0288  */
    /* JADX WARN: Code duplicated, block: B:126:0x028c  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02df  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143  */
    /* JADX WARN: Code duplicated, block: B:70:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0175  */
    /* JADX WARN: Code duplicated, block: B:80:0x017b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x0199  */
    /* JADX WARN: Code duplicated, block: B:87:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e0  */
    public static final void a(l lVar, l9.a aVar, m mVar, p pVar, o oVar, int changed, int defaults) {
        o composer = oVar.p(-1772091631);
        int dirty = changed;
        if ((defaults & 1) != 0) dirty |= 0x6;
        else if ((changed & 0x6) == 0) dirty |= composer.U(lVar) ? 0x4 : 0x2;
        if ((defaults & 2) != 0) dirty |= 0x30;
        else if ((changed & 0x30) == 0) dirty |= composer.l(aVar) ? 0x20 : 0x10;
        if ((defaults & 4) != 0) dirty |= 0x180;
        else if ((changed & 0x180) == 0) dirty |= composer.U(mVar) ? 0x100 : 0x80;
        if ((defaults & 8) != 0) dirty |= 0xc00;
        else if ((changed & 0xc00) == 0) dirty |= composer.l(pVar) ? 0x800 : 0x400;
        if (composer.C((dirty & 0x493) != 0x492, dirty & 1)) {
            l9.a callback = (defaults & 2) != 0 ? null : aVar;
            m properties = (defaults & 4) != 0 ? new m(false, false, false, false, 15, null) : mVar;
            if (y.L()) {
                y.U(-1772091631, dirty, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:297)");
            }
            View view = (View) composer.A(r0.k());
            f3.e density = (f3.e) composer.A(c2.e());
            String tag = (String) composer.A(f3231a);
            f3.v direction = (f3.v) composer.A(c2.j());
            a0 coordinates = x0.i.e(composer, 0);
            n5 content = a5.l(pVar, composer, (dirty >> 9) & 14);
            Object empty = o.f22761a.a();
            Object factory = composer.g();
            if (factory == empty) {
                factory = i.f3260q;
                composer.L(factory);
            }
            UUID id = (UUID) g1.d.f(new Object[0], (l9.a) factory, composer, 48);
            Object cached = composer.g();
            if (cached == empty) {
                androidx.compose.ui.window.f popup = new androidx.compose.ui.window.f(callback, properties, tag, view,
                        density, lVar, id, null, Uuid.SIZE_BITS, null);
                popup.q(coordinates, f1.g.c(-297523940, true, new j(popup, content)));
                composer.L(popup);
                cached = popup;
            }
            androidx.compose.ui.window.f popup = (androidx.compose.ui.window.f) cached;
            int second = dirty & 0x70;
            int third = dirty & 0x380;
            boolean update = composer.l(popup) | (second == 0x20) | (third == 0x100)
                    | composer.U(tag) | composer.i(direction.ordinal());
            Object value = composer.g();
            if (update || value == empty) {
                value = new b(popup, callback, properties, tag, direction);
                composer.L(value);
            }
            b1.b(popup, (l9.l) value, composer, 0);
            update = composer.l(popup) | (second == 0x20) | (third == 0x100)
                    | composer.U(tag) | composer.i(direction.ordinal());
            value = composer.g();
            if (update || value == empty) {
                value = new c(popup, callback, properties, tag, direction);
                composer.L(value);
            }
            b1.e((l9.a) value, composer, 0);
            update = composer.l(popup) | ((dirty & 0xe) == 4);
            value = composer.g();
            if (update || value == empty) {
                value = new d(popup, lVar);
                composer.L(value);
            }
            b1.b(lVar, (l9.l) value, composer, dirty & 0xe);
            update = composer.l(popup);
            value = composer.g();
            if (update || value == empty) {
                value = new e(popup, null);
                composer.L(value);
            }
            b1.d(popup, (p) value, composer, 0);
            update = composer.l(popup);
            value = composer.g();
            if (update || value == empty) {
                value = new f(popup);
                composer.L(value);
            }
            k1.n node = androidx.compose.ui.layout.n.a(k1.n.f13140a, (l9.l) value);
            update = composer.l(popup) | composer.i(direction.ordinal());
            value = composer.g();
            if (update || value == empty) {
                value = new g(popup, direction);
                composer.L(value);
            }
            h2.d0 densityNode = (h2.d0) value;
            int key = r.a(x0.i.b(composer, 0));
            k0 context = composer.G();
            k1.n applied = k1.k.e(composer, node);
            j2.g.a updater = j2.g.f12423f;
            l9.a nodeFactory = updater.a();
            if (!j0.a(composer.u())) x0.i.d();
            composer.s();
            if (composer.m()) composer.f(nodeFactory); else composer.I();
            o target = r5.a(composer);
            r5.b(target, densityNode, updater.c());
            r5.b(target, context, updater.e());
            if (target.m() || !t.a(target.g(), Integer.valueOf(key))) {
                target.L(Integer.valueOf(key));
                target.r(Integer.valueOf(key), updater.b());
            }
            r5.b(target, applied, updater.d());
            composer.R();
            if (y.L()) y.T();
            aVar = callback;
            mVar = properties;
        } else {
            composer.z();
        }
        g4 restart = composer.w();
        if (restart != null) restart.a(new h(lVar, aVar, mVar, pVar, changed, defaults));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p b(n5 n5Var) {
        return (p) n5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(boolean z10, n nVar, boolean z11) {
        int i10 = !z10 ? 262152 : 262144;
        if (nVar == n.SecureOn) {
            i10 |= ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        return !z11 ? i10 | ConstantsKt.MINIMUM_BLOCK_SIZE : i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(m mVar, boolean z10) {
        if (mVar.e() && z10) {
            return mVar.d() | ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        return (!mVar.e() || z10) ? mVar.d() : mVar.d() & (-8193);
    }

    public static final boolean i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & ConstantsKt.DEFAULT_BUFFER_SIZE) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.r j(Rect rect) {
        return new f3.r(rect.left, rect.top, rect.right, rect.bottom);
    }
}
