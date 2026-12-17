package a3;

import java.util.Locale;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f21b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Locale f22a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final h a() {
            return k.a().a().j(0);
        }

        private a() {
        }
    }

    public h(Locale locale) {
        this.f22a = locale;
    }

    public final Locale a() {
        return this.f22a;
    }

    public final String b() {
        return l.a(this.f22a);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return t.a(b(), ((h) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b();
    }

    public h(String str) {
        this(k.a().b(str));
    }
}
