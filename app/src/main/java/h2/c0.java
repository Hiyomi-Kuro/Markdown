package h2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c0 {
    public static int a(d0 d0Var, m mVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new h((l) list.get(i11), n.Max, o.Height));
        }
        return d0Var.c(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), arrayList, f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public static int b(d0 d0Var, m mVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new h((l) list.get(i11), n.Max, o.Width));
        }
        return d0Var.c(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), arrayList, f3.c.b(0, 0, 0, i10, 7, null)).c();
    }

    public static int c(d0 d0Var, m mVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new h((l) list.get(i11), n.Min, o.Height));
        }
        return d0Var.c(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), arrayList, f3.c.b(0, i10, 0, 0, 13, null)).a();
    }

    public static int d(d0 d0Var, m mVar, List list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new h((l) list.get(i11), n.Min, o.Width));
        }
        return d0Var.c(new androidx.compose.ui.layout.g(mVar, mVar.getLayoutDirection()), arrayList, f3.c.b(0, 0, 0, i10, 7, null)).c();
    }
}
