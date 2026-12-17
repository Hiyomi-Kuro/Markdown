package ed;

import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f9875a = x0.g(zc.a.C(y8.f0.f23697q).a(), zc.a.D(y8.h0.f23702q).a(), zc.a.B(y8.d0.f23687q).a(), zc.a.E(y8.k0.f23709q).a());

    public static final boolean a(ad.f fVar) {
        m9.t.e(fVar, "<this>");
        return fVar.m() && m9.t.a(fVar, dd.i.h());
    }

    public static final boolean b(ad.f fVar) {
        m9.t.e(fVar, "<this>");
        return fVar.m() && f9875a.contains(fVar);
    }
}
