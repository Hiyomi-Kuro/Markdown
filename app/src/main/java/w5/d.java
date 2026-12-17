package w5;

import androidx.room.h;
import c6.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f22109a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f22110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile f f22111c;

    public d(h hVar) {
        this.f22110b = hVar;
    }

    private f c() {
        return this.f22110b.d(d());
    }

    private f e(boolean z10) {
        if (!z10) {
            return c();
        }
        if (this.f22111c == null) {
            this.f22111c = c();
        }
        return this.f22111c;
    }

    public f a() {
        b();
        return e(this.f22109a.compareAndSet(false, true));
    }

    protected void b() {
        this.f22110b.a();
    }

    protected abstract String d();

    public void f(f fVar) {
        if (fVar == this.f22111c) {
            this.f22109a.set(false);
        }
    }
}
