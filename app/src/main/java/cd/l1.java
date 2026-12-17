package cd;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f7310a = x0.a();

    public static final ad.f a(String str, ad.d dVar) {
        m9.t.e(str, "serialName");
        m9.t.e(dVar, "kind");
        b(str);
        return new k1(str, dVar);
    }

    public static final void b(String str) {
        m9.t.e(str, "serialName");
        for (Object serializer : f7310a.values()) {
            yc.b bVar = (yc.b) serializer;
            if (m9.t.a(str, bVar.a().n())) {
                throw new IllegalArgumentException(lc.p.m("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + m9.p0.b(bVar.getClass()).c() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
