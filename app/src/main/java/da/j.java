package da;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final h a(h hVar, h hVar2) {
        t.e(hVar, "first");
        t.e(hVar2, "second");
        if (hVar.isEmpty()) {
            return hVar2;
        }
        return hVar2.isEmpty() ? hVar : new o(hVar, hVar2);
    }
}
