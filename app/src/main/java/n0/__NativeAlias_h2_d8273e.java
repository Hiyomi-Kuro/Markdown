package n0;

import y.e;

import androidx.compose.ui.platform.k4;
import androidx.compose.ui.platform.t4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_h2_d8273e implements y2.p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f14627a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        oc.q1 Q(l9.p pVar);

        h2.q W0();

        k4 getSoftwareKeyboardController();

        t4 getViewConfiguration();

        d0.__NativeAlias_p1_98c4c2 q1();

        p0.n2 r0();
    }

    @Override // y2.p0
    public final void c() {
        k4 softwareKeyboardController;
        a aVar = this.f14627a;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.b();
    }

    @Override // y2.p0
    public final void g() {
        k4 softwareKeyboardController;
        a aVar = this.f14627a;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.a();
    }

    protected final a i() {
        return this.f14627a;
    }

    public final void j(a aVar) {
        if (!(this.f14627a == null)) {
            e.c("Expected textInputModifierNode to be null");
        }
        this.f14627a = aVar;
    }

    public abstract void k();

    public final void l(a aVar) {
        if (!(this.f14627a == aVar)) {
            e.c("Expected textInputModifierNode to be " + aVar + " but was " + this.f14627a);
        }
        this.f14627a = null;
    }
}
