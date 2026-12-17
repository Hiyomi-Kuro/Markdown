package g;

import android.content.Context;
import android.content.Intent;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<I, O> implements migration.probe.alias.__NativeAliasRootActivityResult.GA {

    /* JADX INFO: renamed from: g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0181a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10616a;

        public C0181a(Object obj) {
            this.f10616a = obj;
        }

        public final Object a() {
            return this.f10616a;
        }
    }

    public abstract Intent a(Context context, I obj);

    public C0181a b(Context context, I obj) {
        t.e(context, "context");
        return null;
    }

    public abstract O c(int i10, Intent intent);
}
