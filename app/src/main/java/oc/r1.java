package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends CancellationException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final transient q1 f15021p;

    public r1(String str, Throwable th, q1 q1Var) {
        super(str);
        this.f15021p = q1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return m9.t.a(r1Var.getMessage(), getMessage()) && m9.t.a(r1Var.f15021p, this.f15021p) && m9.t.a(r1Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        m9.t.b(message);
        int iHashCode = ((message.hashCode() * 31) + this.f15021p.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f15021p;
    }
}
