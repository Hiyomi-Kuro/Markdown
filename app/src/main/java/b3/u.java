package b3;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import java.util.WeakHashMap;
import t2.__NativeAlias_a3_2a5bd0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakHashMap f6228a = new WeakHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakHashMap f6229b = new WeakHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap f6230c = new WeakHashMap();

    public final ClickableSpan a(t2.e.d dVar) {
        WeakHashMap weakHashMap = this.f6230c;
        Object lVar = weakHashMap.get(dVar);
        if (lVar == null) {
            lVar = new l((t2.j) dVar.g());
            weakHashMap.put(dVar, lVar);
        }
        return (ClickableSpan) lVar;
    }

    public final URLSpan b(t2.e.d dVar) {
        WeakHashMap weakHashMap = this.f6229b;
        Object uRLSpan = weakHashMap.get(dVar);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(((t2.j.b) dVar.g()).c());
            weakHashMap.put(dVar, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }

    public final URLSpan c(__NativeAlias_a3_2a5bd0 a3Var) {
        WeakHashMap weakHashMap = this.f6228a;
        Object uRLSpan = weakHashMap.get(a3Var);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(a3Var.a());
            weakHashMap.put(a3Var, uRLSpan);
        }
        return (URLSpan) uRLSpan;
    }
}
