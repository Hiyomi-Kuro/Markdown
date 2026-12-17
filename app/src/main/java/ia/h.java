package ia;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements xa.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11987b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.f f11988a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final h a(Object obj, gb.f fVar) {
            m9.t.e(obj, "value");
            if (f.l(obj.getClass())) {
                return new v(fVar, (Enum) obj);
            }
            if (obj instanceof Annotation) {
                return new i(fVar, (Annotation) obj);
            }
            if (obj instanceof Object[]) {
                return new l(fVar, (Object[]) obj);
            }
            return obj instanceof Class ? new r(fVar, (Class) obj) : new x(fVar, obj);
        }

        private a() {
        }
    }

    public /* synthetic */ h(gb.f fVar, m9.k kVar) {
        this(fVar);
    }

    @Override // xa.b
    public gb.f getName() {
        return this.f11988a;
    }

    private h(gb.f fVar) {
        this.f11988a = fVar;
    }
}
