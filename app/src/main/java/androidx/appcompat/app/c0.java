package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class c0 {
    private static z3.g a(z3.g gVar, z3.g gVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < gVar.g() + gVar2.g()) {
            Locale localeD = i10 < gVar.g() ? gVar.d(i10) : gVar2.d(i10 - gVar.g());
            if (localeD != null) {
                linkedHashSet.add(localeD);
            }
            i10++;
        }
        return z3.g.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static z3.g b(z3.g gVar, z3.g gVar2) {
        return (gVar == null || gVar.f()) ? z3.g.e() : a(gVar, gVar2);
    }
}
