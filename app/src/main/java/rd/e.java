package rd;

import android.content.Context;
import java.io.File;
import kd.g;
import m9.k;
import m9.t;
import p4.j;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements k5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17589b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f17590a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public e(g gVar) {
        t.e(gVar, "defaultQuickActionKind");
        this.f17590a = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File d(e eVar, Context context, String str) {
        return eVar.a(context, str);
    }

    @Override // k5.c
    public File a(Context context, String str) {
        t.e(context, "context");
        t.e(str, "fileKey");
        return o4.a.a(context, u.k0(u.o("quote_widget_state", str), "_", null, null, 0, null, null, 62, null));
    }

    @Override // k5.c
    public Object b(final Context context, final String str, c9.e eVar) {
        return j.c(j.f15948a, new hd.c(this.f17590a), null, null, null, new l9.a() { // from class: rd.d
            @Override // l9.a
            public final Object b() {
                return e.d(e.this, context, str);
            }
        }, 14, null);
    }
}
