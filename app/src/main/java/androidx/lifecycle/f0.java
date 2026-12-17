package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4973c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q5.b f4975b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final f0 a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new f0();
            }
            ClassLoader classLoader = f0.class.getClassLoader();
            m9.t.b(classLoader);
            bundle.setClassLoader(classLoader);
            return new f0(z5.c.g(z5.c.a(bundle)));
        }

        private a() {
        }
    }

    public f0(Map map) {
        m9.t.e(map, "initialState");
        this.f4974a = new LinkedHashMap();
        this.f4975b = new q5.b(map);
    }

    public final z5.f.b a() {
        return this.f4975b.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f0() {
        this.f4974a = new LinkedHashMap();
        this.f4975b = new q5.b(null, 1, null);
    }
}
