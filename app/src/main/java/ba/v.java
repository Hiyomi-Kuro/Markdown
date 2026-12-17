package ba;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.f f6368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.f f6369b;

    static {
        gb.f fVarL = gb.f.l("getFirst");
        m9.t.d(fVarL, "identifier(...)");
        f6368a = fVarL;
        gb.f fVarL2 = gb.f.l("getLast");
        m9.t.d(fVarL2, "identifier(...)");
        f6369b = fVarL2;
    }

    public static final gb.f a() {
        return f6368a;
    }

    public static final gb.f b() {
        return f6369b;
    }

}
