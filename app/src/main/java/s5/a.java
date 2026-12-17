package s5;

import java.util.LinkedHashMap;
import java.util.Map;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0337a f18180b = new C0337a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18181a = new LinkedHashMap();

    /* JADX INFO: renamed from: s5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0337a {
        public /* synthetic */ C0337a(k kVar) {
            this();
        }

        private C0337a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f18182c = new b();

        private b() {
        }

        @Override // s5.a
        public Object a(c cVar) {
            t.e(cVar, "key");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c {
    }

    public abstract Object a(c cVar);

    public final Map b() {
        return this.f18181a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && t.a(this.f18181a, ((a) obj).f18181a);
    }

    public int hashCode() {
        return this.f18181a.hashCode();
    }

    public String toString() {
        return "CreationExtras(extras=" + this.f18181a + ')';
    }
}
