package la;

import java.util.Map;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f13973b;

    public e(String str, Map map) {
        m9.t.e(str, "className");
        m9.t.e(map, "arguments");
        this.f13972a = str;
        this.f13973b = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(y8.v vVar) {
        m9.t.e(vVar, "<destruct>");
        return ((String) vVar.a()) + " = " + ((f) vVar.b());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return m9.t.a(this.f13972a, eVar.f13972a) && m9.t.a(this.f13973b, eVar.f13973b);
    }

    public int hashCode() {
        return (this.f13972a.hashCode() * 31) + this.f13973b.hashCode();
    }

    public String toString() {
        return '@' + this.f13972a + '(' + z8.u.k0(p0.w(this.f13973b), null, null, null, 0, null, d.f13966p, 31, null) + ')';
    }
}
