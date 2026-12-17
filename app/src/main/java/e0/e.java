package e0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import g0.g;
import java.util.List;
import l9.l;
import t2.v2;
import u.c0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final void b(f0.a aVar, Context context, final boolean z10, final CharSequence charSequence, final long j10) {
        if (!c0.f19719e || v2.h(j10) || charSequence.length() == 0 || Build.VERSION.SDK_INT < 23) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List listJ = c.f9521a.j(context2);
        if (listJ.isEmpty()) {
            return;
        }
        aVar.d();
        int size = listJ.size();
        int i10 = 0;
        while (i10 < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) listJ.get(i10);
            f0.c.b(aVar, new g0.a(i10), resolveInfo.loadLabel(packageManager).toString(), 0, new l() { // from class: e0.d
                @Override // l9.l
                public final Object m(Object obj) {
                    return e.c(context2, resolveInfo, z10, charSequence, j10, (g) obj);
                }
            }, 4, null);
            i10++;
        }
        aVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(Context context, ResolveInfo resolveInfo, boolean z10, CharSequence charSequence, long j10, g gVar) {
        c.f9521a.e().v(context, resolveInfo, Boolean.valueOf(z10), charSequence, v2.b(j10));
        gVar.close();
        return n0.f23721a;
    }
}
