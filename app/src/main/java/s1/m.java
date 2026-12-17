package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p.f0 f18099a;

    static {
        k kVar = k.f18063a;
        int iB = kVar.G().b();
        int iB2 = kVar.G().b();
        r.a aVar = r.f18117a;
        m9.k kVar2 = null;
        f18099a = p.n.d(iB | (iB2 << 6) | (aVar.b() << 12), l.f18089g.c(kVar.G()), kVar.G().b() | (kVar.D().b() << 6) | (aVar.b() << 12), new l(kVar.G(), kVar.D(), aVar.b(), kVar2), kVar.D().b() | (kVar.G().b() << 6) | (aVar.b() << 12), new l(kVar.D(), kVar.G(), aVar.b(), kVar2));
    }

    public static final p.f0 a() {
        return f18099a;
    }
}
