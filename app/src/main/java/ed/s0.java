package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 {
    public static final Object a(dd.b bVar, String str, dd.a0 a0Var, yc.a aVar) {
        m9.t.e(bVar, "<this>");
        m9.t.e(str, "discriminator");
        m9.t.e(a0Var, "element");
        m9.t.e(aVar, "deserializer");
        return new g0(bVar, a0Var, str, aVar.a()).q(aVar);
    }
}
