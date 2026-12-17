package m1;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.h4;
import androidx.compose.ui.platform.i4;
import f3.x;
import j2.s1;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.internal.IntCompanionObject;
import m9.v;
import p.f0;
import p.o0;
import q2.a0;
import q2.r;
import q2.t;
import q2.w;
import t2.r2;
import t2.s2;
import y8.n0;
import y8.y;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements __NativeAlias_p_ae23b9, androidx.lifecycle.f, View.OnAttachStateChangeListener {
    public static final a E = new a(null);
    public static final int F = 8;
    private h4 B;
    private boolean C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AndroidComposeView f14227p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private l9.a f14228q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private m2.d f14229r;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f14237z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f14230s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f14231t = 100;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private EnumC0264b f14232u = EnumC0264b.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f14233v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final qc.d f14234w = qc.g.b(1, null, null, 6, null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Handler f14235x = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private p.m f14236y = p.n.b();
    private f0 A = p.n.c();
    private final Runnable D = new m1.a(this);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: m1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum EnumC0264b {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f14241s = f9.b.a(a());

        private static final EnumC0264b[] a() {
            return new EnumC0264b[]{SHOW_ORIGINAL, SHOW_TRANSLATED};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f14242a = new c();

        private c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void b(b bVar, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            t tVar;
            r rVarB;
            q2.a aVar;
            l9.l lVar;
            int size = longSparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                long jKeyAt = longSparseArray.keyAt(i10);
                ViewTranslationResponse viewTranslationResponseA = j.a(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (tVar = (t) bVar.o().b((int) jKeyAt)) != null && (rVarB = tVar.b()) != null && (aVar = (q2.a) q2.l.a(rVarB.y(), q2.j.f16671a.z())) != null && (lVar = (l9.l) aVar.a()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f14242a.b(bVar, longSparseArray);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x006d  */
        /* JADX WARN: Multi-variable type inference failed */
        public final void c(b bVar, long[] jArr, int[] iArr, Consumer consumer) {
            r rVarB;
            String strD;
            for (long j10 : jArr) {
                t tVar = (t) bVar.o().b((int) j10);
                if (tVar != null && (rVarB = tVar.b()) != null) {
                    m1.d.a();
                    ViewTranslationRequest.Builder builderA = m1.c.a(bVar.p().getAutofillId(), rVarB.q());
                    List list = (List) q2.l.a(rVarB.y(), w.f16720a.H());
                    if (list != null && (strD = h3.a.d(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderA.setValue("android:text", TranslationRequestValue.forText(new t2.e(strD, null, 2, null)));
                        consumer.accept(builderA.build());
                    }
                }
            }
        }

        public final void d(final b bVar, final LongSparseArray longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (m9.t.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(bVar, longSparseArray);
            } else {
                bVar.p().post(new Runnable() { // from class: m1.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(bVar, longSparseArray);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14243a;

        static {
            int[] iArr = new int[o.values().length];
            try {
                iArr[o.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14243a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.d {
        final b owner;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f14244s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f14245t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f14247v;

        e(b owner, c9.e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f14245t = obj;
            this.f14247v |= IntCompanionObject.MIN_VALUE;
            return this.owner.d(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ h4 f14248q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ b f14249r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(h4 h4Var, b bVar) {
            super(2);
            this.f14248q = h4Var;
            this.f14249r = bVar;
        }

        public final void a(int i10, r rVar) {
            if (this.f14248q.a().a(rVar.q())) {
                return;
            }
            b.c(this.f14249r, i10, rVar);
            b.b(this.f14249r);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (r) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends v implements l9.p {
        final b owner;

        g(b owner) {
            super(2);
            this.owner = owner;
        }

        public final void a(int i10, r rVar) {
            b.c(this.owner, i10, rVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (r) obj2);
            return n0.f23721a;
        }
    }

    public b(AndroidComposeView androidComposeView, l9.a aVar) {
        this.f14227p = androidComposeView;
        this.f14228q = aVar;
        this.B = new h4(androidComposeView.getSemanticsOwner().d(), p.n.b());
    }

    private final void D(r rVar, h4 h4Var) {
        n(rVar, new f(h4Var, this));
        List listV = rVar.v();
        int size = listV.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar2 = (r) listV.get(i10);
            if (o().a(rVar2.q()) && this.A.a(rVar2.q())) {
                Object objB = this.A.b(rVar2.q());
                if (objB == null) {
                    g2.a.c("node not present in pruned tree before this change");
                    throw new y8.k();
                }
                D(rVar2, (h4) objB);
            }
        }
    }

    private final void F() {
        f0 f0Var = this.A;
        int[] iArr = f0Var.f15326b;
        long[] jArr = f0Var.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = iArr[(i10 << 3) + i12];
                        if (!o().a(i13)) {
                            h(i13);
                            u();
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void G(int i10, String str) {
        m2.d dVar;
        if (Build.VERSION.SDK_INT >= 29 && (dVar = this.f14229r) != null) {
            AutofillId autofillIdB = dVar.b(i10);
            if (autofillIdB != null) {
                dVar.f(autofillIdB, str);
            } else {
                g2.a.c("Invalid content capture ID");
                throw new y8.k();
            }
        }
    }

    private final void H() {
        q2.a aVar;
        l9.l lVar;
        p.m mVarO = o();
        Object[] objArr = mVarO.f15327c;
        long[] jArr = mVarO.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        q2.k kVarY = ((t) objArr[(i10 << 3) + i12]).b().y();
                        if (m9.t.a(q2.l.a(kVarY, w.f16720a.t()), Boolean.FALSE) && (aVar = (q2.a) q2.l.a(kVarY, q2.j.f16671a.A())) != null && (lVar = (l9.l) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final m2.f I(r rVar, int i10) {
        m2.b bVarA;
        AutofillId autofillIdA;
        String strE;
        m2.d dVar = this.f14229r;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || (bVarA = m2.e.a(this.f14227p)) == null) {
            return null;
        }
        r rVarT = rVar.t();
        if (rVarT != null) {
            autofillIdA = dVar.b(rVarT.q());
            if (autofillIdA == null) {
                return null;
            }
        } else {
            autofillIdA = bVarA.a();
        }
        m2.f fVarC = dVar.c(autofillIdA, rVar.q());
        if (fVarC == null) {
            return null;
        }
        q2.k kVarY = rVar.y();
        w wVar = w.f16720a;
        if (kVarY.j(wVar.z())) {
            return null;
        }
        Bundle bundleA = fVarC.a();
        if (bundleA != null) {
            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f14237z);
            bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i10);
        }
        String str = (String) q2.l.a(kVarY, wVar.G());
        if (str != null) {
            fVarC.e(rVar.q(), null, null, str);
        }
        if (((Boolean) q2.l.a(kVarY, wVar.u())) != null) {
            fVarC.b("android.widget.ViewGroup");
        }
        List list = (List) q2.l.a(kVarY, wVar.H());
        if (list != null) {
            fVarC.b("android.widget.TextView");
            fVarC.f(h3.a.d(list, "\n", null, null, 0, null, null, 62, null));
        }
        t2.e eVar = (t2.e) q2.l.a(kVarY, wVar.g());
        if (eVar != null) {
            fVarC.b("android.widget.EditText");
            fVarC.f(eVar);
        }
        List list2 = (List) q2.l.a(kVarY, wVar.d());
        if (list2 != null) {
            fVarC.c(h3.a.d(list2, "\n", null, null, 0, null, null, 62, null));
        }
        q2.f fVar = (q2.f) q2.l.a(kVarY, wVar.B());
        if (fVar != null && (strE = i4.e(fVar.p())) != null) {
            fVarC.b(strE);
        }
        s2 s2VarC = i4.c(kVarY);
        if (s2VarC != null) {
            r2 r2VarL = s2VarC.l();
            fVarC.g(x.h(r2VarL.i().l()) * r2VarL.b().getDensity() * r2VarL.b().L0(), 0, 0, 0);
        }
        q1.g gVarJ = rVar.j();
        fVarC.d((int) gVarJ.h(), (int) gVarJ.k(), 0, 0, (int) (gVarJ.i() - gVarJ.h()), (int) (gVarJ.e() - gVarJ.k()));
        return fVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void J(int i10, r rVar) {
        if (r()) {
            M(rVar);
            e(rVar.q(), I(rVar, i10));
            n(rVar, new g(this));
        }
    }

    private final void K(r rVar) {
        if (r()) {
            h(rVar.q());
            List listV = rVar.v();
            int size = listV.size();
            for (int i10 = 0; i10 < size; i10++) {
                K((r) listV.get(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    private final void L() {
        this.A.g();
        p.m mVarO = o();
        int[] iArr = mVarO.f15326b;
        Object[] objArr = mVarO.f15327c;
        long[] jArr = mVarO.f15325a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            this.A.r(iArr[i13], new h4(((t) objArr[i13]).b(), o()));
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.B = new h4(this.f14227p.getSemanticsOwner().d(), o());
    }

    private final void M(r rVar) {
        q2.a aVar;
        l9.l lVar;
        l9.l lVar2;
        q2.k kVarY = rVar.y();
        Boolean bool = (Boolean) q2.l.a(kVarY, w.f16720a.t());
        if (this.f14232u == EnumC0264b.SHOW_ORIGINAL && m9.t.a(bool, Boolean.TRUE)) {
            q2.a aVar2 = (q2.a) q2.l.a(kVarY, q2.j.f16671a.A());
            if (aVar2 == null || (lVar2 = (l9.l) aVar2.a()) == null) {
                return;
            }
            return;
        }
        if (this.f14232u != EnumC0264b.SHOW_TRANSLATED || !m9.t.a(bool, Boolean.FALSE) || (aVar = (q2.a) q2.l.a(kVarY, q2.j.f16671a.A())) == null || (lVar = (l9.l) aVar.a()) == null) {
            return;
        }
    }

    private final void e(int i10, m2.f fVar) {
        if (fVar == null) {
            return;
        }
        this.f14230s.add(new n(i10, this.f14237z, o.VIEW_APPEAR, fVar));
    }

    private final void h(int i10) {
        this.f14230s.add(new n(i10, this.f14237z, o.VIEW_DISAPPEAR, null));
    }

    private final void j(p.m mVar) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j10;
        long j11;
        r rVar;
        int i10;
        r rVar2;
        long j12;
        int i11;
        long[] jArr3;
        p.m mVar2 = mVar;
        int[] iArr3 = mVar2.f15326b;
        long[] jArr4 = mVar2.f15325a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j13 = jArr4[i12];
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((j13 & 255) < 128) {
                        int i15 = iArr3[(i12 << 3) + i14];
                        h4 h4Var = (h4) this.A.b(i15);
                        t tVar = (t) mVar2.b(i15);
                        r rVarB = tVar != null ? tVar.b() : null;
                        if (rVarB == null) {
                            g2.a.c("no value for specified key");
                            throw new y8.k();
                        }
                        if (h4Var != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j11 = j14;
                            o0 o0VarV = rVarB.y().v();
                            Object[] objArr = o0VarV.f15416b;
                            long[] jArr5 = o0VarV.f15415a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j15 = jArr5[i16];
                                    long[] jArr6 = jArr5;
                                    Object[] objArr2 = objArr;
                                    if ((((~j15) << 7) & j15 & j11) != j11) {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        int i18 = 0;
                                        while (i18 < i17) {
                                            if ((j15 & 255) < 128) {
                                                i10 = i18;
                                                a0 a0Var = (a0) objArr2[(i16 << 3) + i18];
                                                w wVar = w.f16720a;
                                                rVar2 = rVarB;
                                                j12 = j13;
                                                if (m9.t.a(a0Var, wVar.H())) {
                                                    List list = (List) q2.l.a(h4Var.b(), wVar.H());
                                                    t2.e eVar = list != null ? (t2.e) u.d0(list) : null;
                                                    List list2 = (List) q2.l.a(rVar2.y(), wVar.H());
                                                    t2.e eVar2 = list2 != null ? (t2.e) u.d0(list2) : null;
                                                    if (!m9.t.a(eVar, eVar2)) {
                                                        G(rVar2.q(), String.valueOf(eVar2));
                                                    }
                                                }
                                                j15 >>= 8;
                                                i18 = i10 + 1;
                                                rVarB = rVar2;
                                                j13 = j12;
                                            } else {
                                                i10 = i18;
                                                rVar2 = rVarB;
                                            }
                                            j12 = j13;
                                            j15 >>= 8;
                                            i18 = i10 + 1;
                                            rVarB = rVar2;
                                            j13 = j12;
                                        }
                                        rVar = rVarB;
                                        j10 = j13;
                                        if (i17 != 8) {
                                            break;
                                        }
                                    } else {
                                        rVar = rVarB;
                                        j10 = j13;
                                    }
                                    if (i16 == length2) {
                                        break;
                                    }
                                    i16++;
                                    objArr = objArr2;
                                    jArr5 = jArr6;
                                    rVarB = rVar;
                                    j13 = j10;
                                }
                            }
                        } else {
                            o0 o0VarV2 = rVarB.y().v();
                            j11 = j14;
                            Object[] objArr3 = o0VarV2.f15416b;
                            long[] jArr7 = o0VarV2.f15415a;
                            int length3 = jArr7.length - 2;
                            if (length3 >= 0) {
                                int i19 = 0;
                                while (true) {
                                    long j16 = jArr7[i19];
                                    iArr2 = iArr3;
                                    if ((((~j16) << 7) & j16 & j11) != j11) {
                                        int i20 = 8 - ((~(i19 - length3)) >>> 31);
                                        int i21 = 0;
                                        while (i21 < i20) {
                                            if ((j16 & 255) < 128) {
                                                i11 = i21;
                                                a0 a0Var2 = (a0) objArr3[(i19 << 3) + i21];
                                                w wVar2 = w.f16720a;
                                                jArr3 = jArr4;
                                                if (m9.t.a(a0Var2, wVar2.H())) {
                                                    List list3 = (List) q2.l.a(rVarB.y(), wVar2.H());
                                                    G(rVarB.q(), String.valueOf(list3 != null ? (t2.e) u.d0(list3) : null));
                                                }
                                            } else {
                                                i11 = i21;
                                                jArr3 = jArr4;
                                            }
                                            j16 >>= 8;
                                            i21 = i11 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i20 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i19 == length3) {
                                        break;
                                    }
                                    i19++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        }
                        j10 = j13;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j10 = j13;
                        j11 = j14;
                    }
                    j13 = j10 >> 8;
                    i14++;
                    mVar2 = mVar;
                    j14 = j11;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i13 != 8) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i12 == length) {
                return;
            }
            i12++;
            mVar2 = mVar;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void k() {
        q2.a aVar;
        l9.a aVar2;
        p.m mVarO = o();
        Object[] objArr = mVarO.f15327c;
        long[] jArr = mVarO.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        q2.k kVarY = ((t) objArr[(i10 << 3) + i12]).b().y();
                        if (q2.l.a(kVarY, w.f16720a.t()) != null && (aVar = (q2.a) q2.l.a(kVarY, q2.j.f16671a.a())) != null && (aVar2 = (l9.a) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(b bVar) {
        if (bVar.r()) {
            Trace.beginSection("ContentCapture:changeChecker");
            try {
                s1.c(bVar.f14227p, false, 1, null);
                bVar.F();
                Trace.beginSection("ContentCapture:sendAppearEvents");
                try {
                    bVar.D(bVar.f14227p.getSemanticsOwner().d(), bVar.B);
                    n0 n0Var = n0.f23721a;
                    Trace.endSection();
                    bVar.j(bVar.o());
                    bVar.L();
                    bVar.C = false;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public static void a(b bVar) {
        m(bVar);
    }

    public static final void b(b bVar) {
        bVar.u();
    }

    public static final void c(b bVar, int i10, r rVar) {
        bVar.J(i10, rVar);
    }

    private final void n(r rVar, l9.p pVar) {
        List listV = rVar.v();
        int size = listV.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = listV.get(i11);
            if (o().a(((r) obj).q())) {
                pVar.u(Integer.valueOf(i10), obj);
                i10++;
            }
        }
    }

    private final void q() {
        q2.a aVar;
        l9.l lVar;
        p.m mVarO = o();
        Object[] objArr = mVarO.f15327c;
        long[] jArr = mVarO.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        q2.k kVarY = ((t) objArr[(i10 << 3) + i12]).b().y();
                        if (m9.t.a(q2.l.a(kVarY, w.f16720a.t()), Boolean.TRUE) && (aVar = (q2.a) q2.l.a(kVarY, q2.j.f16671a.A())) != null && (lVar = (l9.l) aVar.a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void s() {
        m2.d dVar = this.f14229r;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || this.f14230s.isEmpty()) {
            return;
        }
        List list = this.f14230s;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) list.get(i10);
            int i11 = d.f14243a[nVar.c().ordinal()];
            if (i11 == 1) {
                m2.f fVarB = nVar.b();
                if (fVarB != null) {
                    dVar.d(fVarB.h());
                }
            } else {
                if (i11 != 2) {
                    throw new y8.t();
                }
                AutofillId autofillIdB = dVar.b(nVar.a());
                if (autofillIdB != null) {
                    dVar.e(autofillIdB);
                }
            }
        }
        dVar.a();
        this.f14230s.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void u() {
        this.f14234w.n(n0.f23721a);
    }

    public final void A() {
        this.f14233v = true;
        if (!r() || this.C) {
            return;
        }
        this.C = true;
        this.f14235x.post(this.D);
    }

    public final void B() {
        this.f14232u = EnumC0264b.SHOW_TRANSLATED;
        H();
    }

    public final void C(b bVar, LongSparseArray longSparseArray) {
        c.f14242a.d(bVar, longSparseArray);
    }

    @Override // androidx.lifecycle.f
    public void E(androidx.lifecycle.p pVar) {
        this.f14229r = (m2.d) this.f14228q.b();
        J(-1, this.f14227p.getSemanticsOwner().d());
        s();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (oc.t0.b(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(c9.e eVar) {
        e eVar2;
        qc.f it;
        qc.f fVar;
        Object objB;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f14247v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar2.f14247v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar2 = new e(this, eVar);
            }
        } else {
            eVar2 = new e(this, eVar);
        }
        Object obj = eVar2.f14245t;
        Object objF = d9.b.f();
        int i11 = eVar2.f14247v;
        if (i11 == 0) {
            y.b(obj);
            it = this.f14234w.iterator();
            eVar2.f14244s = it;
            eVar2.f14247v = 1;
            objB = it.b(eVar2);
            if (objB != objF) {
                fVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    return n0.f23721a;
                }
                fVar.next();
                if (r()) {
                    s();
                }
                if (!this.C) {
                    this.C = true;
                    this.f14235x.post(this.D);
                }
                long j10 = this.f14231t;
                eVar2.f14244s = fVar;
                eVar2.f14247v = 2;
            }
            return objF;
        }
        if (i11 == 1) {
            fVar = (qc.f) eVar2.f14244s;
            y.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                return n0.f23721a;
            }
            fVar.next();
            if (r()) {
                s();
            }
            if (!this.C) {
                this.C = true;
                this.f14235x.post(this.D);
            }
            long j11 = this.f14231t;
            eVar2.f14244s = fVar;
            eVar2.f14247v = 2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (qc.f) eVar2.f14244s;
            y.b(obj);
        }
        it = fVar;
        eVar2.f14244s = it;
        eVar2.f14247v = 1;
        objB = it.b(eVar2);
        if (objB != objF) {
            fVar = it;
            obj = objB;
            if (!((Boolean) obj).booleanValue()) {
                return n0.f23721a;
            }
            fVar.next();
            if (r()) {
                s();
            }
            if (!this.C) {
                this.C = true;
                this.f14235x.post(this.D);
            }
            long j12 = this.f14231t;
            eVar2.f14244s = fVar;
            eVar2.f14247v = 2;
        }
        return objF;
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void f(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.d(this, pVar);
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void g(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.a(this, pVar);
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void l(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.c(this, pVar);
    }

    public final p.m o() {
        if (this.f14233v) {
            this.f14233v = false;
            this.f14236y = q2.v.a(this.f14227p.getSemanticsOwner(), -1);
            this.f14237z = System.currentTimeMillis();
        }
        return this.f14236y;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f14235x.removeCallbacks(this.D);
        this.f14229r = null;
    }

    public final AndroidComposeView p() {
        return this.f14227p;
    }

    public final boolean r() {
        return __NativeAlias_p_ae23b9.f14261i.a() && this.f14229r != null;
    }

    @Override // androidx.lifecycle.f
    public void t(androidx.lifecycle.p pVar) {
        K(this.f14227p.getSemanticsOwner().d());
        s();
        this.f14229r = null;
    }

    @Override // androidx.lifecycle.f
    public /* synthetic */ void v(androidx.lifecycle.p pVar) {
        androidx.lifecycle.e.b(this, pVar);
    }

    public final void w() {
        this.f14232u = EnumC0264b.SHOW_ORIGINAL;
        k();
    }

    public final void x(long[] jArr, int[] iArr, Consumer consumer) {
        c.f14242a.c(this, jArr, iArr, consumer);
    }

    public final void y() {
        this.f14232u = EnumC0264b.SHOW_ORIGINAL;
        q();
    }

    public final void z() {
        this.f14233v = true;
        if (r()) {
            u();
        }
    }
}
