package c3;

import android.text.Spannable;
import androidx.appcompat.app.g0;
import androidx.emoji2.text.j;
import java.util.List;
import t2.e0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    private static final void a(Spannable spannable, e0 e0Var, int i10, int i11, f3.e eVar) {
        Object[] spans = spannable.getSpans(i10, i11, j.class);
        for (Object obj : spans) {
            spannable.removeSpan((j) obj);
        }
        throw null;
    }

    public static final void b(Spannable spannable, List list, f3.e eVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2.e.d dVar = (t2.e.d) list.get(i10);
            g0.a(dVar.a());
            a(spannable, null, dVar.b(), dVar.c(), eVar);
        }
    }
}
