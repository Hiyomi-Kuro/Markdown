package d2;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.x f9104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f9105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9106c;

    public h(p.x xVar, f0 f0Var) {
        this.f9104a = xVar;
        this.f9105b = f0Var;
    }

    public final boolean a(long j10) {
        Object obj;
        List listB = this.f9105b.b();
        int size = listB.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = listB.get(i10);
            if (c0.b(((g0) obj).d(), j10)) {
                break;
            }
            i10++;
        }
        g0 g0Var = (g0) obj;
        if (g0Var != null) {
            return g0Var.a();
        }
        return false;
    }

    public final p.x b() {
        return this.f9104a;
    }

    public final MotionEvent c() {
        return this.f9105b.a();
    }

    public final boolean d() {
        return this.f9106c;
    }
}
