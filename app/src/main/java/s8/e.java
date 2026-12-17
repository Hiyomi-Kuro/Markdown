package s8;

import androidx.appcompat.app.g0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements o8.a, o8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f18291a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18292b = false;

    public void a() {
        q8.b.a();
        this.f18292b = true;
        Iterator it = this.f18291a.iterator();
        if (it.hasNext()) {
            g0.a(it.next());
            throw null;
        }
    }
}
