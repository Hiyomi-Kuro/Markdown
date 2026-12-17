package db;

import bb.w;
import bb.x;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9462b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f9463c = new j(u.l());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9464a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final j a(x xVar) {
            t.e(xVar, "table");
            if (xVar.v() == 0) {
                return b();
            }
            List listW = xVar.w();
            t.d(listW, "getRequirementList(...)");
            return new j(listW, null);
        }

        public final j b() {
            return j.f9463c;
        }

        private a() {
        }
    }

    public /* synthetic */ j(List list, m9.k kVar) {
        this(list);
    }

    public final w b(int i10) {
        return (w) u.e0(this.f9464a, i10);
    }

    private j(List list) {
        this.f9464a = list;
    }
}
