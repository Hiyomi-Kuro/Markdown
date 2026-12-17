package jd;

import android.content.Context;
import l9.l;
import m9.g0;
import m9.p0;
import m9.t;
import p4.i;
import s4.f;
import s4.g;
import t9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ k[] f13031a = {p0.g(new g0(c.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p9.c f13032b = r4.a.b("quick_actions", new q4.b(new l() { // from class: jd.b
        @Override // l9.l
        public final Object m(Object obj) {
            return c.c((p4.d) obj);
        }
    }), null, null, 12, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final f c(p4.d dVar) {
        t.e(dVar, "it");
        return g.a(new f.b[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i d(Context context) {
        return (i) f13032b.a(context, f13031a[0]);
    }
}
