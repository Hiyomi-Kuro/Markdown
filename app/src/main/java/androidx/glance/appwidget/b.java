package androidx.glance.appwidget;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4669a = new LinkedHashMap();

    private final String b(int i10, int i11, String str) {
        return i10 + '-' + i11 + '-' + str;
    }

    public final a a(int i10, int i11, String str) {
        a aVar = (a) this.f4669a.get(b(i10, i11, str));
        return aVar == null ? a.f4654e.a() : aVar;
    }

    public final void c(int i10, int i11, String str) {
        this.f4669a.remove(b(i10, i11, str));
    }
}
