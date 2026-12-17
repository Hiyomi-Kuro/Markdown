package bd;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i {
    public static f a(j jVar, ad.f fVar, int i10) {
        t.e(fVar, "descriptor");
        return jVar.c(fVar);
    }

    public static void b(j jVar) {
    }

    public static void c(j jVar, yc.j jVar2, Object obj) {
        t.e(jVar2, "serializer");
        if (jVar2.a().o()) {
            jVar.m(jVar2, obj);
        } else if (obj == null) {
            jVar.e();
        } else {
            jVar.s();
            jVar.m(jVar2, obj);
        }
    }

    public static void d(j jVar, yc.j jVar2, Object obj) {
        t.e(jVar2, "serializer");
        jVar2.d(jVar, obj);
    }
}
