package yc;

import m9.p0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final a a(cd.b bVar, bd.d dVar, String str) {
        t.e(bVar, "<this>");
        t.e(dVar, "decoder");
        a aVarH = bVar.h(dVar, str);
        if (aVarH != null) {
            return aVarH;
        }
        cd.c.a(str, bVar.j());
        throw new y8.k();
    }

    public static final j b(cd.b bVar, bd.j jVar, Object obj) {
        t.e(bVar, "<this>");
        t.e(jVar, "encoder");
        t.e(obj, "value");
        j jVarI = bVar.i(jVar, obj);
        if (jVarI != null) {
            return jVarI;
        }
        cd.c.b(p0.b(obj.getClass()), bVar.j());
        throw new y8.k();
    }
}
