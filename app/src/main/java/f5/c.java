package f5;

import a5.c1;
import a5.d0;
import a5.h0;
import a5.k0;
import a5.p0;
import android.os.Build;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.widget.h;
import f3.x;
import java.util.ArrayList;
import java.util.Iterator;
import l5.d;
import l5.i;
import m5.e;
import m5.f;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final void a(RemoteViews remoteViews, c1 c1Var, int i10, String str, i iVar, int i11, int i12) {
        int i13;
        if (i11 != Integer.MAX_VALUE) {
            h.h(remoteViews, i10, i11);
        }
        if (iVar == null) {
            remoteViews.setTextViewText(i10, str);
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length();
        x xVarC = iVar.c();
        if (xVarC != null) {
            long jL = xVarC.l();
            if (!x.j(jL)) {
                throw new IllegalArgumentException("Only Sp is currently supported for font sizes");
            }
            remoteViews.setTextViewTextSize(i10, 2, x.h(jL));
        }
        ArrayList arrayList = new ArrayList();
        iVar.g();
        iVar.d();
        d dVarE = iVar.e();
        if (dVarE != null) {
            int i14 = dVarE.i();
            d.a aVar = d.f13800b;
            if (d.f(i14, aVar.a())) {
                i13 = p0.f681a;
            } else {
                i13 = d.f(i14, aVar.b()) ? p0.f682b : p0.f683c;
            }
            arrayList.add(new TextAppearanceSpan(c1Var.j(), i13));
        }
        iVar.b();
        iVar.f();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            spannableString.setSpan((ParcelableSpan) it.next(), 0, length, 17);
        }
        remoteViews.setTextViewText(i10, spannableString);
        m5.a aVarA = iVar.a();
        if (aVarA instanceof e) {
            remoteViews.setTextColor(i10, p1.i(((e) aVarA).b()));
            return;
        }
        if (aVarA instanceof f) {
            if (Build.VERSION.SDK_INT >= 31) {
                h.i(remoteViews, i10, ((f) aVarA).b());
                return;
            } else {
                remoteViews.setTextColor(i10, p1.i(aVarA.a(c1Var.j())));
                return;
            }
        }
        Log.w("GlanceAppWidget", "Unexpected text color: " + aVarA);
    }

    public static /* synthetic */ void b(RemoteViews remoteViews, c1 c1Var, int i10, String str, i iVar, int i11, int i12, int i13, Object obj) {
        a(remoteViews, c1Var, i10, str, iVar, i11, (i13 & 32) != 0 ? 48 : i12);
    }

    public static final void c(RemoteViews remoteViews, c1 c1Var, l5.a aVar) {
        d0 d0VarD = h0.d(remoteViews, c1Var, k0.Text, aVar.a());
        b(remoteViews, c1Var, d0VarD.e(), aVar.f(), aVar.e(), aVar.d(), 0, 32, null);
        a5.i.d(c1Var, remoteViews, aVar.a(), d0VarD);
    }
}
