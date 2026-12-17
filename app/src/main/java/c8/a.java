package c8;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f7086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0119a f7087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7088c;

    /* JADX INFO: renamed from: c8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0119a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0119a interfaceC0119a, Typeface typeface) {
        this.f7086a = typeface;
        this.f7087b = interfaceC0119a;
    }

    private void d(Typeface typeface) {
        if (this.f7088c) {
            return;
        }
        this.f7087b.a(typeface);
    }

    @Override // c8.f
    public void a(int i10) {
        d(this.f7086a);
    }

    @Override // c8.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f7088c = true;
    }
}
