package t5;

import androidx.lifecycle.j;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.w0;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f19371a = new h();

    private h() {
    }

    public final s5.a a(w0 w0Var) {
        t.e(w0Var, "owner");
        return w0Var instanceof j ? ((j) w0Var).j() : s5.a.b.f18182c;
    }

    public final t0.c b(w0 w0Var) {
        t.e(w0Var, "owner");
        return w0Var instanceof j ? ((j) w0Var).i() : d.f19365a;
    }

    public final String c(t9.c cVar) {
        t.e(cVar, "modelClass");
        String strA = a.a(cVar);
        if (strA == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strA;
    }

    public final q0 d() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
