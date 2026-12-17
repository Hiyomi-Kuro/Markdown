package o2;

import android.content.res.Configuration;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f14866a = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w1.d f14867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14868b;

        public a(w1.d dVar, int i10) {
            this.f14867a = dVar;
            this.f14868b = i10;
        }

        public final int a() {
            return this.f14868b;
        }

        public final w1.d b() {
            return this.f14867a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t.a(this.f14867a, aVar.f14867a) && this.f14868b == aVar.f14868b;
        }

        public int hashCode() {
            return (this.f14867a.hashCode() * 31) + this.f14868b;
        }

        public String toString() {
            return "ImageVectorEntry(imageVector=" + this.f14867a + ", configFlags=" + this.f14868b + ')';
        }
    }

    /* JADX INFO: renamed from: o2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0289b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources.Theme f14869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14870b;

        public C0289b(Resources.Theme theme, int i10) {
            this.f14869a = theme;
            this.f14870b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0289b)) {
                return false;
            }
            C0289b c0289b = (C0289b) obj;
            return t.a(this.f14869a, c0289b.f14869a) && this.f14870b == c0289b.f14870b;
        }

        public int hashCode() {
            return (this.f14869a.hashCode() * 31) + this.f14870b;
        }

        public String toString() {
            return "Key(theme=" + this.f14869a + ", id=" + this.f14870b + ')';
        }
    }

    public final void a() {
        this.f14866a.clear();
    }

    public final a b(C0289b c0289b) {
        WeakReference weakReference = (WeakReference) this.f14866a.get(c0289b);
        if (weakReference != null) {
            return (a) weakReference.get();
        }
        return null;
    }

    public final void c(int i10) {
        Iterator it = this.f14866a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = (a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (aVar == null || Configuration.needNewResources(i10, aVar.a())) {
                it.remove();
            }
        }
    }

    public final void d(C0289b c0289b, a aVar) {
        this.f14866a.put(c0289b, new WeakReference(aVar));
    }
}
