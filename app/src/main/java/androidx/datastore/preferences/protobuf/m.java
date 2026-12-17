package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile m f4075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final m f4076c = new m(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4077a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f4078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4079b;

        a(Object obj, int i10) {
            this.f4078a = obj;
            this.f4079b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4078a == aVar.f4078a && this.f4079b == aVar.f4079b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f4078a) * 65535) + this.f4079b;
        }
    }

    m(boolean z10) {
    }

    public static m b() {
        m mVarA;
        if (v0.f4183d) {
            return f4076c;
        }
        m mVar = f4075b;
        if (mVar != null) {
            return mVar;
        }
        synchronized (m.class) {
            try {
                mVarA = f4075b;
                if (mVarA == null) {
                    mVarA = l.a();
                    f4075b = mVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVarA;
    }

    public t.c a(k0 k0Var, int i10) {
        androidx.appcompat.app.g0.a(this.f4077a.get(new a(k0Var, i10)));
        return null;
    }
}
