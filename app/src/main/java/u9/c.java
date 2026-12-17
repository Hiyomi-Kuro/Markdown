package u9;

import java.util.ArrayList;
import java.util.List;
import m9.t;
import t9.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final List a(t9.b bVar) {
        t.e(bVar, "<this>");
        List listA = bVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((j) obj).k() == j.a.CONTEXT) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final j b(t9.b bVar) {
        t.e(bVar, "<this>");
        Object obj = null;
        boolean z10 = false;
        Object obj2 = null;
        for (Object obj3 : bVar.a()) {
            if (((j) obj3).k() == j.a.EXTENSION_RECEIVER) {
                if (z10) {
                    return (j) obj;
                }
                z10 = true;
                obj2 = obj3;
            }
        }
        if (z10) {
            obj = obj2;
        }
        return (j) obj;
    }

    public static final List c(t9.b bVar) {
        t.e(bVar, "<this>");
        List listA = bVar.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((j) obj).k() == j.a.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
