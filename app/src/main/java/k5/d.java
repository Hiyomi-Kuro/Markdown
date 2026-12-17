package k5;

import android.content.Context;
import c9.e;
import java.io.File;
import m9.v;
import oc.j0;
import p4.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static j0 f13262b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f13261a = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13263c = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f13264q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f13265r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, String str) {
            super(0);
            this.f13264q = context;
            this.f13265r = str;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File b() {
            return r4.b.a(this.f13264q, this.f13265r);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f13266q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f13267r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f13266q = context;
            this.f13267r = str;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File b() {
            return r4.b.a(this.f13266q, this.f13267r);
        }
    }

    private d() {
    }

    @Override // k5.c
    public File a(Context context, String str) {
        return r4.b.a(context, str);
    }

    @Override // k5.c
    public Object b(Context context, String str, e eVar) {
        i iVarC;
        j0 j0Var = f13262b;
        return (j0Var == null || (iVarC = s4.e.c(s4.e.f18175a, null, null, j0Var, new a(context, str), 3, null)) == null) ? s4.e.c(s4.e.f18175a, null, null, null, new b(context, str), 7, null) : iVarC;
    }
}
