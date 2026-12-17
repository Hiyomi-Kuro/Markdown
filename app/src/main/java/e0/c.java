package e0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;
import l9.l;
import l9.s;
import t2.v2;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9521a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l f9522b = new l() { // from class: e0.a
        @Override // l9.l
        public final Object m(Object obj) {
            return c.i((Context) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s f9523c = new s() { // from class: e0.b
        @Override // l9.s
        public final Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return c.h((Context) obj, (ResolveInfo) obj2, ((Boolean) obj3).booleanValue(), (CharSequence) obj4, (v2) obj5);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9524d = 8;

    private c() {
    }

    private final Intent c() {
        return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
    }

    private final boolean f(ActivityInfo activityInfo, Context context) {
        if (!activityInfo.exported) {
            return false;
        }
        String str = activityInfo.permission;
        return str == null || context.checkSelfPermission(str) == 0;
    }

    private final boolean g(ResolveInfo resolveInfo, Context context) {
        return context.getPackageName().equals(resolveInfo.activityInfo.packageName) || f(resolveInfo.activityInfo, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h(Context context, ResolveInfo resolveInfo, boolean z10, CharSequence charSequence, v2 v2Var) {
        String string = charSequence.subSequence(v2.l(v2Var.r()), v2.k(v2Var.r())).toString();
        Intent intentD = f9521a.d(resolveInfo, z10);
        intentD.putExtra("android.intent.extra.PROCESS_TEXT", string);
        context.startActivity(intentD);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(Context context) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(f9521a.c(), 0);
        ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
        int size = listQueryIntentActivities.size();
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = listQueryIntentActivities.get(i10);
            if (f9521a.g(resolveInfo, context)) {
                arrayList.add(resolveInfo);
            }
        }
        return arrayList;
    }

    public final Intent d(ResolveInfo resolveInfo, boolean z10) {
        Intent intentPutExtra = c().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", z10);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
    }

    public final s e() {
        return f9523c;
    }

    public final List j(Context context) {
        return (List) f9522b.m(context);
    }
}
