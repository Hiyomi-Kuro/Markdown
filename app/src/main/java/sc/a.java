package sc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient Object f18322p;

    public a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f18322p = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
