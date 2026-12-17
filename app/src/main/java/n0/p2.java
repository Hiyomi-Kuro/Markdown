package n0;

import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p2 f14653a = new p2();

    private p2() {
    }

    public final void a(EditorInfo editorInfo, a3.i iVar) {
        if (m9.t.a(iVar, a3.i.f23r.b())) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(z8.u.w(iVar, 10));
        Iterator<?> it = iVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a3.h) it.next()).a());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = o2.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
