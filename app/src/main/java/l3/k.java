package l3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f13793a = new boolean[3];

    static void a(f fVar, i3.d dVar, e eVar) {
        eVar.f13712t = -1;
        eVar.f13714u = -1;
        e.b bVar = fVar.Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.Z[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.O.f13660g;
            int iW = fVar.W() - eVar.Q.f13660g;
            d dVar2 = eVar.O;
            dVar2.f13662i = dVar.q(dVar2);
            d dVar3 = eVar.Q;
            dVar3.f13662i = dVar.q(dVar3);
            dVar.f(eVar.O.f13662i, i10);
            dVar.f(eVar.Q.f13662i, iW);
            eVar.f13712t = 2;
            eVar.O0(i10, iW);
        }
        if (fVar.Z[1] == bVar2 || eVar.Z[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.P.f13660g;
        int iX = fVar.x() - eVar.R.f13660g;
        d dVar4 = eVar.P;
        dVar4.f13662i = dVar.q(dVar4);
        d dVar5 = eVar.R;
        dVar5.f13662i = dVar.q(dVar5);
        dVar.f(eVar.P.f13662i, i11);
        dVar.f(eVar.R.f13662i, iX);
        if (eVar.f13697l0 > 0 || eVar.V() == 8) {
            d dVar6 = eVar.S;
            dVar6.f13662i = dVar.q(dVar6);
            dVar.f(eVar.S.f13662i, eVar.f13697l0 + i11);
        }
        eVar.f13714u = 2;
        eVar.f1(i11, iX);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
