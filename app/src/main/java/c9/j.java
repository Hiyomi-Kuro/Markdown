package c9;

import java.io.Serializable;
import l9.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final j f7120p = new j();

    private j() {
    }

    @Override // c9.i
    public i R(i.c cVar) {
        t.e(cVar, "key");
        return this;
    }

    @Override // c9.i
    public Object U(Object obj, p pVar) {
        t.e(pVar, "operation");
        return obj;
    }

    @Override // c9.i
    public i.b c(i.c cVar) {
        t.e(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // c9.i
    public i y(i iVar) {
        t.e(iVar, "context");
        return iVar;
    }
}
