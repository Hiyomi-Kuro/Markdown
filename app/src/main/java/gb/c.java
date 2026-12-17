package gb;

import java.util.List;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10915c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f10916d = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f10917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f10918b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final c a(f fVar) {
            t.e(fVar, "shortName");
            return new c(d.f10919e.a(fVar));
        }

        private a() {
        }
    }

    public c(String str) {
        t.e(str, "fqName");
        this.f10917a = new d(str, this);
    }

    public final String a() {
        return this.f10917a.a();
    }

    public final c b(f fVar) {
        t.e(fVar, "name");
        return new c(this.f10917a.b(fVar), this);
    }

    public final boolean c() {
        return this.f10917a.e();
    }

    public final c d() {
        c cVar = this.f10918b;
        if (cVar != null) {
            return cVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        c cVar2 = new c(this.f10917a.g());
        this.f10918b = cVar2;
        return cVar2;
    }

    public final List e() {
        return this.f10917a.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && t.a(this.f10917a, ((c) obj).f10917a);
    }

    public final f f() {
        return this.f10917a.j();
    }

    public final f g() {
        return this.f10917a.k();
    }

    public final boolean h(f fVar) {
        t.e(fVar, "segment");
        return this.f10917a.l(fVar);
    }

    public int hashCode() {
        return this.f10917a.hashCode();
    }

    public final d i() {
        return this.f10917a;
    }

    public String toString() {
        return this.f10917a.toString();
    }

    public c(d dVar) {
        t.e(dVar, "fqName");
        this.f10917a = dVar;
    }

    private c(d dVar, c cVar) {
        this.f10917a = dVar;
        this.f10918b = cVar;
    }
}
