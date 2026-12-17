package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f1 extends RuntimeException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f3974p;

    public f1(k0 k0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f3974p = null;
    }

    public v a() {
        return new v(getMessage());
    }
}
