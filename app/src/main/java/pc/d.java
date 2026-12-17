package pc;

import android.os.Handler;
import android.os.Looper;
import c9.i;
import java.util.concurrent.CancellationException;
import kotlin.time.DurationKt;
import l9.l;
import m9.k;
import m9.t;
import m9.v;
import oc.e2;
import oc.m;
import oc.s0;
import oc.u1;
import oc.x0;
import oc.y0;
import s9.g;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends e implements s0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f16572r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f16573s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f16574t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final d f16575u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m f16576p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ d f16577q;

        public a(m mVar, d dVar) {
            this.f16576p = mVar;
            this.f16577q = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16576p.B(this.f16577q, n0.f23721a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends v implements l {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Runnable f16579r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Runnable runnable) {
            super(1);
            this.f16579r = runnable;
        }

        public final void a(Throwable th) {
            d.this.f16572r.removeCallbacks(this.f16579r);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    private d(Handler handler, String str, boolean z10) {
        super(null);
        this.f16572r = handler;
        this.f16573s = str;
        this.f16574t = z10;
        this.f16575u = z10 ? this : new d(handler, str, true);
    }

    private final void j0(i iVar, Runnable runnable) {
        u1.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        x0.b().a0(iVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(d dVar, Runnable runnable) {
        dVar.f16572r.removeCallbacks(runnable);
    }

    @Override // oc.f0
    public void a0(i iVar, Runnable runnable) {
        if (this.f16572r.post(runnable)) {
            return;
        }
        j0(iVar, runnable);
    }

    @Override // oc.f0
    public boolean c0(i iVar) {
        return (this.f16574t && t.a(Looper.myLooper(), this.f16572r.getLooper())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f16572r == this.f16572r && dVar.f16574t == this.f16574t;
    }

    public int hashCode() {
        return System.identityHashCode(this.f16572r) ^ (this.f16574t ? 1231 : 1237);
    }

    @Override // pc.e
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public d g0() {
        return this.f16575u;
    }

    @Override
    public oc.b2 e0() {
        return this.f16575u;
    }

    @Override // oc.s0
    public void l(long j10, m mVar) {
        a aVar = new a(mVar, this);
        if (this.f16572r.postDelayed(aVar, g.i(j10, DurationKt.MAX_MILLIS))) {
            mVar.h(new b(aVar));
        } else {
            j0(mVar.getContext(), aVar);
        }
    }

    @Override // oc.f0
    public String toString() {
        String strF0 = f0();
        if (strF0 != null) {
            return strF0;
        }
        String string = this.f16573s;
        if (string == null) {
            string = this.f16572r.toString();
        }
        if (!this.f16574t) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // oc.s0
    public y0 u(long j10, final Runnable runnable, i iVar) {
        if (this.f16572r.postDelayed(runnable, g.i(j10, DurationKt.MAX_MILLIS))) {
            return new y0() { // from class: pc.c
                @Override // oc.y0
                public final void a() {
                    d.l0(d.this, runnable);
                }
            };
        }
        j0(iVar, runnable);
        return e2.f14973p;
    }

    public /* synthetic */ d(Handler handler, String str, int i10, k kVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
