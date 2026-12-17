package q2;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16638a = new d();

    private d() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(r rVar, r rVar2) {
        q1.g gVarL = rVar.l();
        q1.g gVarL2 = rVar2.l();
        int iCompare = Float.compare(gVarL.h(), gVarL2.h());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(gVarL.k(), gVarL2.k());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(gVarL.e(), gVarL2.e());
        return iCompare3 != 0 ? iCompare3 : Float.compare(gVarL.i(), gVarL2.i());
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((r) obj, (r) obj2);
    }
}
