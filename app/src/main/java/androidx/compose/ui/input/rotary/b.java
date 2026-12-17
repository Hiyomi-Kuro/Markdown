package androidx.compose.ui.input.rotary;

import k1.n;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b extends n.c implements f2.a {
    private l D;
    private l E;

    public b(l lVar, l lVar2) {
        this.D = lVar;
        this.E = lVar2;
    }

    @Override // f2.a
    public boolean d1(f2.b bVar) {
        l lVar = this.E;
        if (lVar != null) {
            return ((Boolean) lVar.m(bVar)).booleanValue();
        }
        return false;
    }

    public final void e2(l lVar) {
        this.D = lVar;
    }

    public final void f2(l lVar) {
        this.E = lVar;
    }

    @Override // f2.a
    public boolean n1(f2.b bVar) {
        l lVar = this.D;
        if (lVar != null) {
            return ((Boolean) lVar.m(bVar)).booleanValue();
        }
        return false;
    }
}
