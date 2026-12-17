package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import com.google.android.material.textfield.TextInputLayout;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Chip f8464p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextInputLayout f8465q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final EditText f8466r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextWatcher f8467s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f8468t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends j {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f8464p.setText(ChipTextInputComboView.this.c("00"));
                return;
            }
            String strC = ChipTextInputComboView.this.c(editable);
            Chip chip = ChipTextInputComboView.this.f8464p;
            if (TextUtils.isEmpty(strC)) {
                strC = ChipTextInputComboView.this.c("00");
            }
            chip.setText(strC);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return f.a(getResources(), charSequence);
    }

    private void d() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f8466r.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f8464p.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f8464p.setChecked(z10);
        this.f8466r.setVisibility(z10 ? 0 : 4);
        this.f8464p.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            m.h(this.f8466r);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8464p.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f8464p.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f8464p.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(p7.g.f16263g, (ViewGroup) this, false);
        this.f8464p = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(p7.g.f16264h, (ViewGroup) this, false);
        this.f8465q = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f8466r = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f8467s = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f8468t = (TextView) findViewById(p7.e.f16243n);
        editText.setId(u0.m());
        u0.B0(this.f8468t, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
