package g;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import m9.k;
import m9.t;
import y8.c0;
import y8.v;
import z8.n;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a<String[], Map> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10617a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final Intent a(String[] strArr) {
            t.e(strArr, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            t.d(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        t.e(context, "context");
        t.e(strArr, "input");
        return f10617a.a(strArr);
    }

    @Override // g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g.a.C0181a b(Context context, String[] strArr) {
        t.e(context, "context");
        t.e(strArr, "input");
        if (strArr.length == 0) {
            return new g.a.C0181a(p0.i());
        }
        for (String str : strArr) {
            if (r3.a.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(p0.e(strArr.length), 16));
        for (String str2 : strArr) {
            v vVarA = c0.a(str2, Boolean.TRUE);
            linkedHashMap.put(vVarA.c(), vVarA.d());
        }
        return new g.a.C0181a(linkedHashMap);
    }

    @Override // g.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i10, Intent intent) {
        if (i10 != -1) {
            return p0.i();
        }
        if (intent == null) {
            return p0.i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return p0.i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return p0.r(u.R0(n.N(stringArrayExtra), arrayList));
    }
}
