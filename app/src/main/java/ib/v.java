package ib;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class v extends RuntimeException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f12118p;

    public v(p pVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f12118p = null;
    }

    public k a() {
        return new k(getMessage());
    }
}
