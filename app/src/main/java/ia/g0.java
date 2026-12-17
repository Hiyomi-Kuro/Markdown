package ia;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends u implements xa.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f11983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation[] f11984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11986d;

    public g0(e0 e0Var, Annotation[] annotationArr, String str, boolean z10) {
        m9.t.e(e0Var, "type");
        m9.t.e(annotationArr, "reflectAnnotations");
        this.f11983a = e0Var;
        this.f11984b = annotationArr;
        this.f11985c = str;
        this.f11986d = z10;
    }

    @Override // xa.b0
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public e0 getType() {
        return this.f11983a;
    }

    @Override // xa.b0
    public boolean a() {
        return this.f11986d;
    }

    @Override // xa.b0
    public gb.f getName() {
        String str = this.f11985c;
        if (str != null) {
            return gb.f.j(str);
        }
        return null;
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g0.class.getName());
        sb2.append(": ");
        sb2.append(a() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }

    @Override // xa.d
    public g b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return k.a(this.f11984b, cVar);
    }

    @Override // xa.d
    public List getAnnotations() {
        return k.b(this.f11984b);
    }
}
