package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.g0;
import com.google.android.material.internal.CheckableImageButton;
import f4.f0;
import f4.u0;
import f4.u1;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k<S> extends androidx.fragment.app.h {

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    static final Object f8095g1 = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    static final Object f8096h1 = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    static final Object f8097i1 = "TOGGLE_BUTTON_TAG";
    private final LinkedHashSet I0 = new LinkedHashSet();
    private final LinkedHashSet J0 = new LinkedHashSet();
    private final LinkedHashSet K0 = new LinkedHashSet();
    private final LinkedHashSet L0 = new LinkedHashSet();
    private int M0;
    private q N0;
    private com.google.android.material.datepicker.a O0;
    private j P0;
    private int Q0;
    private CharSequence R0;
    private boolean S0;
    private int T0;
    private int U0;
    private CharSequence V0;
    private int W0;
    private CharSequence X0;
    private TextView Y0;
    private TextView Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private CheckableImageButton f8098a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private f8.g f8099b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private Button f8100c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private boolean f8101d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private CharSequence f8102e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private CharSequence f8103f1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements f0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f8104p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f8105q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f8106r;

        a(int i10, View view, int i11) {
            this.f8104p = i10;
            this.f8105q = view;
            this.f8106r = i11;
        }

        @Override // f4.f0
        public u1 a(View view, u1 u1Var) {
            int i10 = u1Var.f(u1.m.h()).f20221b;
            if (this.f8104p >= 0) {
                this.f8105q.getLayoutParams().height = this.f8104p + i10;
                View view2 = this.f8105q;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f8105q;
            view3.setPadding(view3.getPaddingLeft(), this.f8106r + i10, this.f8105q.getPaddingRight(), this.f8105q.getPaddingBottom());
            return u1Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends p {
        b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Button unused = k.this.f8100c1;
            k.O1(k.this);
            throw null;
        }
    }

    static /* synthetic */ d O1(k kVar) {
        kVar.S1();
        return null;
    }

    private static Drawable Q1(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, migration.probe.alias.__NativeAliasRootI.b(context, p7.d.f16221b));
        stateListDrawable.addState(new int[0], migration.probe.alias.__NativeAliasRootI.b(context, p7.d.f16222c));
        return stateListDrawable;
    }

    private void R1(Window window) {
        if (this.f8101d1) {
            return;
        }
        View viewFindViewById = q1().findViewById(p7.e.f16236g);
        com.google.android.material.internal.c.a(window, true, com.google.android.material.internal.m.c(viewFindViewById), null);
        u0.C0(viewFindViewById, new a(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f8101d1 = true;
    }

    private d S1() {
        g0.a(p().getParcelable("DATE_SELECTOR_KEY"));
        return null;
    }

    private static CharSequence T1(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    private String U1() {
        S1();
        p1();
        throw null;
    }

    private static int W1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(p7.c.B);
        int i10 = m.i().f8116s;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(p7.c.D) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p7.c.G));
    }

    private int X1(Context context) {
        int i10 = this.M0;
        if (i10 != 0) {
            return i10;
        }
        S1();
        throw null;
    }

    private void Y1(Context context) {
        this.f8098a1.setTag(f8097i1);
        this.f8098a1.setImageDrawable(Q1(context));
        this.f8098a1.setChecked(this.T0 != 0);
        u0.o0(this.f8098a1, null);
        g2(this.f8098a1);
        this.f8098a1.setOnClickListener(new c());
    }

    static boolean Z1(Context context) {
        return c2(context, R.attr.windowFullscreen);
    }

    private boolean a2() {
        return M().getConfiguration().orientation == 2;
    }

    static boolean b2(Context context) {
        return c2(context, p7.a.E);
    }

    static boolean c2(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(c8.b.d(context, p7.a.f16181t, j.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    private void d2() {
        q qVarE1;
        int iX1 = X1(p1());
        S1();
        this.P0 = j.S1(null, iX1, this.O0, null);
        boolean zIsChecked = this.f8098a1.isChecked();
        if (zIsChecked) {
            S1();
            qVarE1 = com.google.android.material.datepicker.l.E1(null, iX1, this.O0);
        } else {
            qVarE1 = this.P0;
        }
        this.N0 = qVarE1;
        f2(zIsChecked);
        e2(V1());
        androidx.fragment.app.x xVarM = r().m();
        xVarM.l(p7.e.f16253x, this.N0);
        xVarM.g();
        this.N0.C1(new b());
    }

    private void f2(boolean z10) {
        this.Y0.setText((z10 && a2()) ? this.f8103f1 : this.f8102e1);
    }

    private void g2(CheckableImageButton checkableImageButton) {
        this.f8098a1.setContentDescription(this.f8098a1.isChecked() ? checkableImageButton.getContext().getString(p7.h.f16292r) : checkableImageButton.getContext().getString(p7.h.f16294t));
    }

    @Override // androidx.fragment.app.h, androidx.fragment.app.i
    public final void I0(Bundle bundle) {
        super.I0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.M0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        com.google.android.material.datepicker.a.b bVar = new com.google.android.material.datepicker.a.b(this.O0);
        j jVar = this.P0;
        m mVarN1 = jVar == null ? null : jVar.N1();
        if (mVarN1 != null) {
            bVar.b(mVarN1.f8118u);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.Q0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.R0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.U0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.V0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.W0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.X0);
    }

    @Override // androidx.fragment.app.h
    public final Dialog I1(Bundle bundle) {
        Dialog dialog = new Dialog(p1(), X1(p1()));
        Context context = dialog.getContext();
        this.S0 = Z1(context);
        int iD = c8.b.d(context, p7.a.f16172k, k.class.getCanonicalName());
        f8.g gVar = new f8.g(context, null, p7.a.f16181t, p7.i.f16310m);
        this.f8099b1 = gVar;
        gVar.H(context);
        this.f8099b1.R(ColorStateList.valueOf(iD));
        this.f8099b1.Q(u0.x(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.h, androidx.fragment.app.i
    public void J0() {
        super.J0();
        Window window = M1().getWindow();
        if (this.S0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f8099b1);
            R1(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = M().getDimensionPixelOffset(p7.c.F);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f8099b1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new v7.a(M1(), rect));
        }
        d2();
    }

    @Override // androidx.fragment.app.h, androidx.fragment.app.i
    public void K0() {
        this.N0.D1();
        super.K0();
    }

    public String V1() {
        S1();
        s();
        throw null;
    }

    void e2(String str) {
        this.Z0.setContentDescription(U1());
        this.Z0.setText(str);
    }

    @Override // androidx.fragment.app.h, androidx.fragment.app.i
    public final void m0(Bundle bundle) {
        super.m0(bundle);
        if (bundle == null) {
            bundle = p();
        }
        this.M0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        g0.a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.O0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        g0.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.Q0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.R0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.T0 = bundle.getInt("INPUT_MODE_KEY");
        this.U0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.V0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.W0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.X0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence text = this.R0;
        if (text == null) {
            text = p1().getResources().getText(this.Q0);
        }
        this.f8102e1 = text;
        this.f8103f1 = T1(text);
    }

    @Override // androidx.fragment.app.h, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.K0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.h, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.L0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) U();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.i
    public final View q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.S0 ? p7.g.f16274r : p7.g.f16273q, viewGroup);
        Context context = viewInflate.getContext();
        if (this.S0) {
            viewInflate.findViewById(p7.e.f16253x).setLayoutParams(new LinearLayout.LayoutParams(W1(context), -2));
        } else {
            viewInflate.findViewById(p7.e.f16254y).setLayoutParams(new LinearLayout.LayoutParams(W1(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(p7.e.B);
        this.Z0 = textView;
        u0.q0(textView, 1);
        this.f8098a1 = (CheckableImageButton) viewInflate.findViewById(p7.e.C);
        this.Y0 = (TextView) viewInflate.findViewById(p7.e.D);
        Y1(context);
        this.f8100c1 = (Button) viewInflate.findViewById(p7.e.f16233d);
        S1();
        throw null;
    }
}
