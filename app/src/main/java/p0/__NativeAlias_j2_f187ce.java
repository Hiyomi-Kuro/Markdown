package p0;

import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_j2_f187ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_j2_f187ce f15580a = new __NativeAlias_j2_f187ce();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15581a;

        static {
            int[] iArr = new int[q0.values().length];
            try {
                iArr[q0.EditableText.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[q0.StaticText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15581a = iArr;
        }
    }

    private __NativeAlias_j2_f187ce() {
    }

    public final TextClassifier a(Context context, q0 q0Var) {
        String str;
        TextClassificationManager textClassificationManagerA = (TextClassificationManager) context.getSystemService(b2.a());
        int i10 = a.f15581a[q0Var.ordinal()];
        if (i10 == 1) {
            str = "edittext";
        } else {
            if (i10 != 2) {
                throw new y8.t();
            }
            str = "textview";
        }
        i2.a();
        return textClassificationManagerA.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
    }

    public final boolean b(TextClassification textClassification) {
        if (textClassification.getIcon() == null && TextUtils.isEmpty(textClassification.getLabel())) {
            return false;
        }
        return (textClassification.getIntent() == null && textClassification.getOnClickListener() == null) ? false : true;
    }

    public final LocaleList c(a3.i iVar) {
        ArrayList arrayList = new ArrayList(z8.u.w(iVar, 10));
        Iterator<?> it = iVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a3.h) it.next()).a());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return n0.o2.a((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
