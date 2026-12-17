package l1;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final void a(d dVar, SparseArray sparseArray) {
        if (dVar.b().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValueA = e.a(sparseArray.get(iKeyAt));
            o0 o0Var = o0.f13600a;
            if (o0Var.e(autofillValueA)) {
                dVar.b().b(iKeyAt, o0Var.B(autofillValueA).toString());
            } else {
                if (o0Var.c(autofillValueA)) {
                    throw new y8.u("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (o0Var.d(autofillValueA)) {
                    throw new y8.u("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (o0Var.f(autofillValueA)) {
                    throw new y8.u("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(d dVar, ViewStructure viewStructure) {
        if (dVar.b().a().isEmpty()) {
            return;
        }
        o0 o0Var = o0.f13600a;
        int iA = o0Var.a(viewStructure, dVar.b().a().size());
        Iterator it = dVar.b().a().entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            androidx.appcompat.app.g0.a(entry.getValue());
            ViewStructure viewStructureG = o0Var.g(viewStructure, iA);
            o0Var.i(viewStructureG, dVar.c(), iIntValue);
            o0Var.v(viewStructureG, iIntValue, dVar.d().getContext().getPackageName(), null, null);
            o0Var.j(viewStructureG, a1.b(z0.f13606a.a()));
            throw null;
        }
    }
}
