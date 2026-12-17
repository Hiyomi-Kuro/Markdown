package pa;

import java.util.ArrayList;
import java.util.List;
import m9.k;
import m9.p0;
import m9.t;
import na.j;
import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16544c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final na.f f16545d = new na.f(p0.b(g.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f16547b = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public final List a() {
        return this.f16547b;
    }

    public final void b(boolean z10) {
        this.f16546a = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t.a(g.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        t.c(obj, "null cannot be cast to non-null type kotlin.metadata.jvm.internal.JvmTypeExtension");
        g gVar = (g) obj;
        return this.f16546a == gVar.f16546a && t.a(this.f16547b, gVar.f16547b);
    }

    @Override // na.e
    public na.f getType() {
        return f16545d;
    }

    public int hashCode() {
        return (__NativeAlias_w_51e698.a(this.f16546a) * 31) + this.f16547b.hashCode();
    }
}
