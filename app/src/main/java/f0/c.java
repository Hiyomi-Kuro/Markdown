package f0;

import android.view.textclassifier.TextClassification;
import g0.d;
import g0.h;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final void a(a aVar, Object obj, String str, int i10, l lVar) {
        aVar.a(new d(obj, str, i10, lVar));
    }

    public static /* synthetic */ void b(a aVar, Object obj, String str, int i10, l lVar, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        a(aVar, obj, str, i10, lVar);
    }

    public static final void c(a aVar, Object obj, TextClassification textClassification, int i10) {
        aVar.a(new h(obj, textClassification, i10));
    }
}
