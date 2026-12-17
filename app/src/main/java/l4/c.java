package l4;

import java.util.ArrayList;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f13796a = new ArrayList();

    public final void a(b bVar) {
        t.e(bVar, "listener");
        this.f13796a.add(bVar);
    }

    public final void b(b bVar) {
        t.e(bVar, "listener");
        this.f13796a.remove(bVar);
    }
}
