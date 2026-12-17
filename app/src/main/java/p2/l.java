package p2;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import f3.p;
import f3.s;
import h2.r;
import java.util.function.Consumer;
import m9.v;
import oc.k0;
import q2.u;
import r1.p3;
import x0.g2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2 f15835a = x0.a5.f(Boolean.FALSE, x0.a5.n());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class a extends m9.a implements l9.l {
        a(Object obj) {
            super(1, obj, z0.c.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void a(m mVar) {
            ((z0.c) this.f14389p).b(mVar);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((m) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f15836q = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable m(m mVar) {
            return Integer.valueOf(mVar.b());
        }

        @Override
        public Object m(Object codexArg1) {
            return m((m) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f15837q = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable m(m mVar) {
            return Integer.valueOf(mVar.d().e());
        }

        @Override
        public Object m(Object codexArg1) {
            return m((m) codexArg1);
        }
    }

    private final void e(boolean z10) {
        this.f15835a.setValue(Boolean.valueOf(z10));
    }

    @Override // p2.d.a
    public void a() {
        e(true);
    }

    @Override // p2.d.a
    public void b() {
        e(false);
    }

    public final boolean c() {
        return ((Boolean) this.f15835a.getValue()).booleanValue();
    }

    public final void d(View view, u uVar, c9.i iVar, Consumer consumer) {
        z0.c cVar = new z0.c(new m[16], 0);
        n.e(uVar.d(), 0, new a(cVar), 2, null);
        cVar.z(b9.a.b(b.f15836q, c.f15837q));
        m mVar = (m) (cVar.n() != 0 ? cVar.f24249p[cVar.n() - 1] : null);
        if (mVar == null) {
            return;
        }
        d dVar = new d(mVar.c(), mVar.d(), k0.a(iVar), this, view);
        q1.g gVarB = r.b(mVar.a());
        long jI = mVar.d().i();
        ScrollCaptureTarget scrollCaptureTargetA = i.a(view, p3.a(s.b(gVarB)), new Point(p.g(jI), p.h(jI)), j.a(dVar));
        scrollCaptureTargetA.setScrollBounds(p3.a(mVar.d()));
        consumer.accept(scrollCaptureTargetA);
    }
}
