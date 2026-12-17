package ib;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f12048b = new g(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f12049a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f12050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12051b;

        a(Object obj, int i10) {
            this.f12050a = obj;
            this.f12051b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f12050a == aVar.f12050a && this.f12051b == aVar.f12051b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f12050a) * 65535) + this.f12051b;
        }
    }

    g() {
        this.f12049a = new HashMap();
    }

    public static g c() {
        return f12048b;
    }

    public static g d() {
        return new g();
    }

    public final void a(i.f fVar) {
        this.f12049a.put(new a(fVar.b(), fVar.d()), fVar);
    }

    public i.f b(p pVar, int i10) {
        return (i.f) this.f12049a.get(new a(pVar, i10));
    }

    private g(boolean z10) {
        this.f12049a = Collections.EMPTY_MAP;
    }
}
