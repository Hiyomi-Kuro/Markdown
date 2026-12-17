package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.e1;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements n.a, AbsListView.SelectionBoundsAdjuster {
    private Context A;
    private boolean B;
    private Drawable C;
    private boolean D;
    private LayoutInflater E;
    private boolean F;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i f1345p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f1346q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RadioButton f1347r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f1348s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private CheckBox f1349t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f1350u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f1351v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f1352w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private LinearLayout f1353x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Drawable f1354y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f1355z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h.a.A);
    }

    private void a(View view) {
        b(view, -1);
    }

    private void b(View view, int i10) {
        LinearLayout linearLayout = this.f1353x;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    private void e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(h.g.f11179h, (ViewGroup) this, false);
        this.f1349t = checkBox;
        a(checkBox);
    }

    private void f() {
        ImageView imageView = (ImageView) getInflater().inflate(h.g.f11180i, (ViewGroup) this, false);
        this.f1346q = imageView;
        b(imageView, 0);
    }

    private void g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(h.g.f11182k, (ViewGroup) this, false);
        this.f1347r = radioButton;
        a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.E == null) {
            this.E = LayoutInflater.from(getContext());
        }
        return this.E;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f1351v;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f1352w;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f1352w.getLayoutParams();
        rect.top += this.f1352w.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void d(i iVar, int i10) {
        this.f1345p = iVar;
        setVisibility(iVar.isVisible() ? 0 : 8);
        setTitle(iVar.i(this));
        setCheckable(iVar.isCheckable());
        h(iVar.A(), iVar.g());
        setIcon(iVar.getIcon());
        setEnabled(iVar.isEnabled());
        setSubMenuArrowVisible(iVar.hasSubMenu());
        setContentDescription(iVar.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1345p;
    }

    public void h(boolean z10, char c10) {
        int i10 = (z10 && this.f1345p.A()) ? 0 : 8;
        if (i10 == 0) {
            this.f1350u.setText(this.f1345p.h());
        }
        if (this.f1350u.getVisibility() != i10) {
            this.f1350u.setVisibility(i10);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        u0.s0(this, this.f1354y);
        TextView textView = (TextView) findViewById(h.f.M);
        this.f1348s = textView;
        int i10 = this.f1355z;
        if (i10 != -1) {
            textView.setTextAppearance(this.A, i10);
        }
        this.f1350u = (TextView) findViewById(h.f.F);
        ImageView imageView = (ImageView) findViewById(h.f.I);
        this.f1351v = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.C);
        }
        this.f1352w = (ImageView) findViewById(h.f.f11163r);
        this.f1353x = (LinearLayout) findViewById(h.f.f11157l);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f1346q != null && this.B) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1346q.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f1347r == null && this.f1349t == null) {
            return;
        }
        if (this.f1345p.m()) {
            if (this.f1347r == null) {
                g();
            }
            compoundButton = this.f1347r;
            view = this.f1349t;
        } else {
            if (this.f1349t == null) {
                e();
            }
            compoundButton = this.f1349t;
            view = this.f1347r;
        }
        if (z10) {
            compoundButton.setChecked(this.f1345p.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f1349t;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f1347r;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f1345p.m()) {
            if (this.f1347r == null) {
                g();
            }
            compoundButton = this.f1347r;
        } else {
            if (this.f1349t == null) {
                e();
            }
            compoundButton = this.f1349t;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.F = z10;
        this.B = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f1352w;
        if (imageView != null) {
            imageView.setVisibility((this.D || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f1345p.z() || this.F;
        if (z10 || this.B) {
            ImageView imageView = this.f1346q;
            if (imageView == null && drawable == null && !this.B) {
                return;
            }
            if (imageView == null) {
                f();
            }
            if (drawable == null && !this.B) {
                this.f1346q.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1346q;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1346q.getVisibility() != 0) {
                this.f1346q.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1348s.getVisibility() != 8) {
                this.f1348s.setVisibility(8);
            }
        } else {
            this.f1348s.setText(charSequence);
            if (this.f1348s.getVisibility() != 0) {
                this.f1348s.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        e1 e1VarV = e1.v(getContext(), attributeSet, h.j.T1, i10, 0);
        this.f1354y = e1VarV.g(h.j.V1);
        this.f1355z = e1VarV.n(h.j.U1, -1);
        this.B = e1VarV.a(h.j.W1, false);
        this.A = context;
        this.C = e1VarV.g(h.j.X1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, h.a.f11095x, 0);
        this.D = typedArrayObtainStyledAttributes.hasValue(0);
        e1VarV.w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
