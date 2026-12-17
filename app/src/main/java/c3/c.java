package c3;

import a3.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import n0.o2;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f7012a = new c();

    private c() {
    }

    public final Object a(i iVar) {
        ArrayList arrayList = new ArrayList(u.w(iVar, 10));
        Iterator<?> it = iVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a3.h) it.next()).a());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return b.a(o2.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(b3.i iVar, i iVar2) {
        ArrayList arrayList = new ArrayList(u.w(iVar2, 10));
        Iterator<?> it = iVar2.iterator();
        while (it.hasNext()) {
            arrayList.add(((a3.h) it.next()).a());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        iVar.setTextLocales(o2.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
