package ha;

import ca.g1;
import ca.h1;
import java.lang.annotation.Annotation;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Annotation f11648b;

    public b(Annotation annotation) {
        t.e(annotation, "annotation");
        this.f11648b = annotation;
    }

    @Override // ca.g1
    public h1 a() {
        h1 h1Var = h1.f7162a;
        t.d(h1Var, "NO_SOURCE_FILE");
        return h1Var;
    }

    public final Annotation d() {
        return this.f11648b;
    }
}
