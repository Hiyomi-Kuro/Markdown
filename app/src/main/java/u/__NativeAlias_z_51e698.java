package u;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.t4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_z_51e698 extends c {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final boolean f19869b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private d2.d0 f19870c0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: u.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0356a extends e9.m implements l9.q {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f19872t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f19873u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            /* synthetic */ long f19874v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_z_51e698 f19875w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0356a(__NativeAlias_z_51e698 zVar, c9.e eVar) {
                super(3, eVar);
                this.f19875w = zVar;
            }

            public final Object D(w.p0 p0Var, long j10, c9.e eVar) {
                C0356a c0356a = new C0356a(this.f19875w, eVar);
                c0356a.f19873u = p0Var;
                c0356a.f19874v = j10;
                return c0356a.z(y8.n0.f23721a);
            }

            @Override // l9.q
            public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
                return D((w.p0) obj, ((q1.e) obj2).t(), (c9.e) obj3);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f19872t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    w.p0 p0Var = (w.p0) this.f19873u;
                    long j10 = this.f19874v;
                    if (this.f19875w.B2()) {
                        __NativeAlias_z_51e698 zVar = this.f19875w;
                        this.f19872t = 1;
                        if (zVar.D2(p0Var, j10, this) == objF) {
                            return objF;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return y8.n0.f23721a;
            }
        }

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 b(__NativeAlias_z_51e698 zVar, q1.e eVar) {
            if (zVar.B2()) {
                zVar.C2().b();
            }
            return y8.n0.f23721a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            C0356a c0356a = new C0356a(__NativeAlias_z_51e698.this, null);
            final __NativeAlias_z_51e698 zVar = __NativeAlias_z_51e698.this;
            Object objI = w.l1.i(k0Var, c0356a, new l9.l() { // from class: u.y
                @Override // l9.l
                public final Object m(Object obj) {
                    return __NativeAlias_z_51e698.a.b(zVar, (q1.e) obj);
                }
            }, eVar);
            return objI == d9.b.f() ? objI : y8.n0.f23721a;
        }
    }

    public /* synthetic */ __NativeAlias_z_51e698(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar, m9.k kVar) {
        this(lVar, t0Var, z10, z11, str, fVar, aVar);
    }

    private final long Q2(long j10) {
        long jK1 = j2.l.l(this).k1(((t4) j2.i.a(this, androidx.compose.ui.platform.c2.p())).e());
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jK1 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        return q1.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jK1 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    @Override // u.c
    protected final boolean J2(KeyEvent keyEvent) {
        return false;
    }

    @Override // u.c
    protected final boolean K2(KeyEvent keyEvent) {
        C2().b();
        return true;
    }

    public final void R2(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar) {
        P2(lVar, t0Var, z10, z11, str, fVar, aVar);
    }

    @Override // u.c, j2.a2
    public void l0(d2.r rVar, d2.t tVar, long j10) {
        super.l0(rVar, tVar, j10);
        if (this.f19869b0) {
            return;
        }
        int i10 = 0;
        if (tVar != d2.t.Main) {
            if (tVar != d2.t.Final || this.f19870c0 == null) {
                return;
            }
            List listC = rVar.c();
            int size = listC.size();
            while (i10 < size) {
                d2.d0 d0Var = (d2.d0) listC.get(i10);
                if (d0Var.p() && !m9.t.a(d0Var, this.f19870c0)) {
                    this.f19870c0 = null;
                    E2();
                    return;
                }
                i10++;
            }
            return;
        }
        d2.d0 d0Var2 = this.f19870c0;
        if (d0Var2 == null) {
            if (w.l1.n(rVar, true, false, 2, null)) {
                d2.d0 d0Var3 = (d2.d0) rVar.c().get(0);
                d0Var3.a();
                this.f19870c0 = d0Var3;
                if (B2()) {
                    G2(d0Var3.h());
                    return;
                }
                return;
            }
            return;
        }
        List listC2 = rVar.c();
        int size2 = listC2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!d2.s.c((d2.d0) listC2.get(i11))) {
                long jQ2 = Q2(j10);
                List listC3 = rVar.c();
                int size3 = listC3.size();
                while (i10 < size3) {
                    d2.d0 d0Var4 = (d2.d0) listC3.get(i10);
                    if (d0Var4.p() || d2.s.f(d0Var4, j10, jQ2)) {
                        this.f19870c0 = null;
                        E2();
                        return;
                    }
                    i10++;
                }
                return;
            }
        }
        ((d2.d0) rVar.c().get(0)).a();
        if (B2()) {
            F2(d0Var2.h());
            C2().b();
        }
        this.f19870c0 = null;
    }

    @Override // u.c, j2.a2
    public void s0() {
        super.s0();
        if (this.f19870c0 != null) {
            this.f19870c0 = null;
            E2();
        }
    }

    @Override // u.c
    public d2.s0 w2() {
        if (this.f19869b0) {
            return d2.q0.a(new a());
        }
        return null;
    }

    private __NativeAlias_z_51e698(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar) {
        super(lVar, t0Var, z10, z11, str, fVar, aVar, null);
        this.f19869b0 = (c0.f19717c && c0.f19725k) ? false : true;
    }
}
