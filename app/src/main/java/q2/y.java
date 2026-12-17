package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends m9.v implements l9.p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final y f16766q = new y();

    public y() {
        super(2);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final a a(a aVar, a aVar2) {
        String strB;
        y8.i iVarA;
        if (aVar == null || (strB = aVar.b()) == null) {
            strB = aVar2.b();
        }
        if (aVar == null || (iVarA = aVar.a()) == null) {
            iVarA = aVar2.a();
        }
        return new a(strB, iVarA);
    }

    @Override // l9.p
    public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
        return a((a) obj, (a) obj2);
    }
}
