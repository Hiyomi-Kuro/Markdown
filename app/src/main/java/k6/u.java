package k6;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    protected u() {
    }

    public static u e(Context context) {
        return l6.j.m(context);
    }

    public static void g(Context context, androidx.work.a aVar) {
        l6.j.g(context, aVar);
    }

    public abstract n a(List list);

    public final n b(v vVar) {
        return a(Collections.singletonList(vVar));
    }

    public abstract n c(String str, d dVar, List list);

    public n d(String str, d dVar, m mVar) {
        return c(str, dVar, Collections.singletonList(mVar));
    }

    public abstract m8.a f(String str);
}
