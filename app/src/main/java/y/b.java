package y;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.Spanned;
import androidx.compose.ui.platform.x1;
import java.util.ArrayList;
import java.util.List;
import m9.t;
import t2.i2;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final t2.e a(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new t2.e(charSequence.toString(), null, 2, null);
        }
        Spanned spanned = (Spanned) charSequence;
        int i10 = 0;
        Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int iV = n.V(annotationArr);
        if (iV >= 0) {
            while (true) {
                Annotation annotation = annotationArr[i10];
                if (t.a(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    arrayList.add(new t2.e.d(new c(annotation.getValue()).k(), spanned.getSpanStart(annotation), spanned.getSpanEnd(annotation)));
                }
                if (i10 == iV) {
                    break;
                }
                i10++;
            }
        }
        return new t2.e(charSequence.toString(), arrayList, null, 4, null);
    }

    public static final CharSequence b(t2.e eVar) {
        if (eVar.f().isEmpty()) {
            return eVar.h();
        }
        SpannableString spannableString = new SpannableString(eVar.h());
        d dVar = new d();
        List listF = eVar.f();
        int size = listF.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2.e.d dVar2 = (t2.e.d) listF.get(i10);
            i2 i2Var = (i2) dVar2.a();
            int iB = dVar2.b();
            int iC = dVar2.c();
            dVar.q();
            dVar.h(i2Var);
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", dVar.p()), iB, iC, 33);
        }
        return spannableString;
    }

    public static final boolean c(x1 x1Var) {
        return a.a(x1Var);
    }

    public static final Object d(x1 x1Var, c9.e eVar) {
        return a.b(x1Var);
    }

    public static final x1 e(t2.e eVar) {
        return a.c(eVar);
    }
}
