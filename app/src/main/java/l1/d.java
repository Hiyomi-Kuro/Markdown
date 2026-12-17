package l1;

import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f13578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0 f13579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AutofillManager f13580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AutofillId f13581d;

    public d(View view, y0 y0Var) {
        this.f13578a = view;
        this.f13579b = y0Var;
        AutofillManager autofillManagerA = b.a(view.getContext().getSystemService(a.a()));
        if (autofillManagerA == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f13580c = autofillManagerA;
        view.setImportantForAutofill(1);
        m2.b bVarA = m2.e.a(view);
        AutofillId autofillIdA = bVarA != null ? bVarA.a() : null;
        if (autofillIdA != null) {
            this.f13581d = autofillIdA;
        } else {
            g2.a.c("Required value was null.");
            throw new y8.k();
        }
    }

    public final AutofillManager a() {
        return this.f13580c;
    }

    public final y0 b() {
        return this.f13579b;
    }

    public final AutofillId c() {
        return this.f13581d;
    }

    public final View d() {
        return this.f13578a;
    }
}
