package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f1.q f22534a = new f1.q();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f1.q f22535b = new f1.q();

    public static final f1.q a() {
        return f22534a;
    }

    public static final z0.c b() {
        f1.q qVar = f22535b;
        z0.c cVar = (z0.c) qVar.a();
        if (cVar != null) {
            return cVar;
        }
        z0.c cVar2 = new z0.c(new v0[0], 0);
        qVar.b(cVar2);
        return cVar2;
    }

    public static final n5 c(l9.a aVar) {
        return new t0(aVar, null);
    }

    public static final n5 d(z4 z4Var, l9.a aVar) {
        return new t0(aVar, z4Var);
    }
}
