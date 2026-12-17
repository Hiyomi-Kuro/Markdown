package t8;

import androidx.lifecycle.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s5.a f19452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f0 f19453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19454c;

    public f(s5.a aVar) {
        this.f19454c = aVar != null;
        this.f19452a = aVar;
    }

    public void a() {
        this.f19452a = null;
    }

    public boolean b() {
        return this.f19453b == null && this.f19452a == null;
    }

    public void c(s5.a aVar) {
        v8.c.b(this.f19454c, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        if (this.f19453b != null) {
            return;
        }
        this.f19452a = aVar;
    }
}
