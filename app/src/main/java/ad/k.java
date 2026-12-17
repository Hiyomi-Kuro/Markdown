package ad;

import cd.l1;
import lc.p;
import m9.t;
import y8.n0;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static final f b(String str, d dVar) {
        t.e(str, "serialName");
        t.e(dVar, "kind");
        if (p.g0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return l1.a(str, dVar);
    }

    public static final f c(String str, l lVar, f[] fVarArr, l9.l lVar2) {
        t.e(str, "serialName");
        t.e(lVar, "kind");
        t.e(fVarArr, "typeParameters");
        t.e(lVar2, "builder");
        if (p.g0(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (t.a(lVar, m.a.f1025a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a aVar = new a(str);
        lVar2.m(aVar);
        return new h(str, lVar, aVar.f().size(), n.B0(fVarArr), aVar);
    }

    public static /* synthetic */ f d(String str, l lVar, f[] fVarArr, l9.l lVar2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            lVar2 = new l9.l() { // from class: ad.j
                @Override // l9.l
                public final Object m(Object obj2) {
                    return k.e((a) obj2);
                }
            };
        }
        return c(str, lVar, fVarArr, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(a aVar) {
        t.e(aVar, "<this>");
        return n0.f23721a;
    }
}
