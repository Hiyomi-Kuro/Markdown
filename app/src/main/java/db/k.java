package db;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static final boolean a(a aVar) {
        t.e(aVar, "version");
        return (aVar.a() == 1 && aVar.b() >= 4) || aVar.a() > 1;
    }

    public static final boolean b(a aVar) {
        t.e(aVar, "version");
        return a(aVar);
    }
}
