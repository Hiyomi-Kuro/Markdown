package r4;

import android.content.Context;
import java.io.File;
import java.util.List;
import l9.l;
import m9.t;
import m9.v;
import oc.j0;
import p4.i;
import t9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q4.b f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j0 f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile i f17278f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f17279q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c f17280r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f17279q = context;
            this.f17280r = cVar;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File b() {
            Context context = this.f17279q;
            t.d(context, "applicationContext");
            return b.a(context, this.f17280r.f17273a);
        }
    }

    public c(String str, q4.b bVar, l lVar, j0 j0Var) {
        t.e(str, "name");
        t.e(lVar, "produceMigrations");
        t.e(j0Var, "scope");
        this.f17273a = str;
        this.f17274b = bVar;
        this.f17275c = lVar;
        this.f17276d = j0Var;
        this.f17277e = new Object();
    }


    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object a(Object context, t9.k property) { return a((Context) context, property); }

    public i a(Context context, k kVar) {
        i iVar;
        t.e(context, "thisRef");
        t.e(kVar, "property");
        i iVar2 = this.f17278f;
        if (iVar2 != null) {
            return iVar2;
        }
        synchronized (this.f17277e) {
            try {
                if (this.f17278f == null) {
                    Context applicationContext = context.getApplicationContext();
                    s4.e eVar = s4.e.f18175a;
                    q4.b bVar = this.f17274b;
                    l lVar = this.f17275c;
                    t.d(applicationContext, "applicationContext");
                    this.f17278f = eVar.b(bVar, (List) lVar.m(applicationContext), this.f17276d, new a(applicationContext, this));
                }
                iVar = this.f17278f;
                t.b(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }
}
