package j5;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends CancellationException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f12821p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f12822q;

    public p(String str, int i10) {
        super(str);
        this.f12821p = str;
        this.f12822q = i10;
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p fillInStackTrace() {
        return this;
    }

    public final int b() {
        return this.f12822q;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f12821p;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "TimeoutCancellationException(" + getMessage() + ", " + this.f12822q + ')';
    }
}
