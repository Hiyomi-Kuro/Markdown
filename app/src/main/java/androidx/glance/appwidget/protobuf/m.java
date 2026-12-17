package androidx.glance.appwidget.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile m f4801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final m f4802c = new m(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4803a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f4804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4805b;

        a(Object obj, int i10) {
            this.f4804a = obj;
            this.f4805b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4804a == aVar.f4804a && this.f4805b == aVar.f4805b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f4804a) * 65535) + this.f4805b;
        }
    }

    m(boolean z10) {
    }

    public static m b() {
        m mVarA;
        if (u0.f4897d) {
            return f4802c;
        }
        m mVar = f4801b;
        if (mVar != null) {
            return mVar;
        }
        synchronized (m.class) {
            try {
                mVarA = f4801b;
                if (mVarA == null) {
                    mVarA = l.a();
                    f4801b = mVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVarA;
    }

    public t.c a(j0 j0Var, int i10) {
        androidx.appcompat.app.g0.a(this.f4803a.get(new a(j0Var, i10)));
        return null;
    }
}
