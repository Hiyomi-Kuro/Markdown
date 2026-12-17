package ia;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends h implements xa.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Annotation f11992c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(gb.f fVar, Annotation annotation) {
        super(fVar, null);
        m9.t.e(annotation, "annotation");
        this.f11992c = annotation;
    }

    @Override // xa.c
    public xa.a a() {
        return new g(this.f11992c);
    }
}
