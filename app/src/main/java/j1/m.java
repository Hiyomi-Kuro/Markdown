package j1;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends RuntimeException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f12315p;

    public m(List list) {
        this.f12315p = list;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Composition stack when thrown:");
        m9.t.d(sb2, "append(...)");
        sb2.append('\n');
        m9.t.d(sb2, "append(...)");
        d.a(sb2, this.f12315p);
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }
}
