package androidx.compose.ui.platform;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i4 {
    public static final __NativeAlias_g4_7ca6ee a(List list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((__NativeAlias_g4_7ca6ee) list.get(i11)).d() == i10) {
                return (__NativeAlias_g4_7ca6ee) list.get(i11);
            }
        }
        return null;
    }

    public static final Float b(q2.k kVar) {
        l9.l lVar;
        ArrayList arrayList = new ArrayList();
        q2.a aVar = (q2.a) q2.l.a(kVar, q2.j.f16671a.h());
        if (aVar == null || (lVar = (l9.l) aVar.a()) == null || !((Boolean) lVar.m(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    public static final t2.s2 c(q2.k kVar) {
        l9.l lVar;
        ArrayList arrayList = new ArrayList();
        q2.a aVar = (q2.a) q2.l.a(kVar, q2.j.f16671a.i());
        if (aVar == null || (lVar = (l9.l) aVar.a()) == null || !((Boolean) lVar.m(arrayList)).booleanValue()) {
            return null;
        }
        return (t2.s2) arrayList.get(0);
    }

    public static final View d(d1 d1Var, int i10) {
        Object next;
        Iterator<?> it = d1Var.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((j2.n0) ((Map.Entry) next).getKey()).v() != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            androidx.appcompat.app.g0.a(entry.getValue());
        }
        return null;
    }

    public static final String e(int i10) {
        q2.f.a aVar = q2.f.f16645b;
        if (q2.f.m(i10, aVar.a())) {
            return "android.widget.Button";
        }
        if (q2.f.m(i10, aVar.c())) {
            return "android.widget.CheckBox";
        }
        if (q2.f.m(i10, aVar.f())) {
            return "android.widget.RadioButton";
        }
        if (q2.f.m(i10, aVar.e())) {
            return "android.widget.ImageView";
        }
        if (q2.f.m(i10, aVar.d())) {
            return "android.widget.Spinner";
        }
        if (q2.f.m(i10, aVar.i())) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
