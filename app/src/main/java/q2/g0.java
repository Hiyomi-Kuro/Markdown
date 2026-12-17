package q2;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f16666a = new g0();

    private g0() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(y8.v vVar, y8.v vVar2) {
        int iCompare = Float.compare(((q1.g) vVar.c()).k(), ((q1.g) vVar2.c()).k());
        return iCompare != 0 ? iCompare : Float.compare(((q1.g) vVar.c()).e(), ((q1.g) vVar2.c()).e());
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((y8.v) obj, (y8.v) obj2);
    }
}
