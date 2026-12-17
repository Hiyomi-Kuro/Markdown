package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import b2.e;
import k1.n;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b extends n.c implements e {
    private l D;
    private l E;

    public b(l lVar, l lVar2) {
        this.D = lVar;
        this.E = lVar2;
    }

    @Override // b2.e
    public boolean N(KeyEvent keyEvent) {
        l lVar = this.E;
        if (lVar != null) {
            return ((Boolean) lVar.m(b2.b.a(keyEvent))).booleanValue();
        }
        return false;
    }

    public final void e2(l lVar) {
        this.D = lVar;
    }

    public final void f2(l lVar) {
        this.E = lVar;
    }

    @Override // b2.e
    public boolean m0(KeyEvent keyEvent) {
        l lVar = this.D;
        if (lVar != null) {
            return ((Boolean) lVar.m(b2.b.a(keyEvent))).booleanValue();
        }
        return false;
    }
}
