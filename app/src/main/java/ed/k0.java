package ed;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9854a;

        static {
            int[] iArr = new int[dd.a.values().length];
            try {
                iArr[dd.a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[dd.a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[dd.a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9854a = iArr;
        }
    }

    public static final void b(ad.l lVar) {
        m9.t.e(lVar, "kind");
        if (lVar instanceof ad.l.b) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (lVar instanceof ad.d) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (lVar instanceof ad.c) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String c(ad.f fVar, dd.b bVar) {
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "json");
        for (Annotation annotation : (java.lang.Iterable<Annotation>) fVar.getAnnotations()) {
            if (annotation instanceof dd.e) {
                return ((dd.e) annotation).discriminator();
            }
        }
        return bVar.c().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yc.j jVar, yc.j jVar2, String str) {
        if ((jVar instanceof yc.h) && cd.g0.a(jVar2.a()).contains(str)) {
            String strN = ((yc.h) jVar).a().n();
            throw new IllegalStateException(("Sealed class '" + jVar2.a().n() + "' cannot be serialized as base class '" + strN + "' because it has property name that conflicts with JSON class discriminator '" + str + "'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism").toString());
        }
    }
}
