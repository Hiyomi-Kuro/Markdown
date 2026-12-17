package g0;

import java.util.List;
import m9.k;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10621b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10622c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f10623d = new c(u.l());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10624a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final c a() {
            return c.f10623d;
        }

        private a() {
        }
    }

    public c(List list) {
        this.f10624a = list;
    }

    public final List b() {
        return this.f10624a;
    }

    public String toString() {
        return "TextContextMenuData(components=" + h3.a.d(this.f10624a, "\n\t", "[\n\t", "\n]", 0, null, null, 56, null) + ')';
    }
}
