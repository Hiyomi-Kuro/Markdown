package y8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements o, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f23707p;

    public j(Object obj) {
        this.f23707p = obj;
    }

    @Override // y8.o
    public boolean d() {
        return true;
    }

    @Override // y8.o
    public Object getValue() {
        return this.f23707p;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
