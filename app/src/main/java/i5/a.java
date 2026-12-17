package i5;

import java.util.LinkedHashMap;
import java.util.Map;
import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f11922a = new LinkedHashMap();

    /* JADX INFO: renamed from: i5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0210a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0210a f11923q = new C0210a();

        C0210a() {
            super(0);
        }

        @Override // l9.a
        public final Object b() {
            return null;
        }
    }

    @Override // i5.g
    public void a(f fVar, Object obj) {
        this.f11922a.put(fVar, obj);
    }

    public final Object b(f fVar, l9.a aVar) {
        Object obj = this.f11922a.get(fVar);
        return obj == null ? aVar.b() : obj;
    }

    public final Object c(f fVar) {
        return b(fVar, C0210a.f11923q);
    }
}
