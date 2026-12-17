package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f8049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f8050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f8051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f8052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f8.k f8054f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, f8.k kVar, Rect rect) {
        e4.h.d(rect.left);
        e4.h.d(rect.top);
        e4.h.d(rect.right);
        e4.h.d(rect.bottom);
        this.f8049a = rect;
        this.f8050b = colorStateList2;
        this.f8051c = colorStateList;
        this.f8052d = colorStateList3;
        this.f8053e = i10;
        this.f8054f = kVar;
    }

    static b a(Context context, int i10) {
        e4.h.b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, p7.j.H2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(p7.j.I2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p7.j.K2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p7.j.J2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(p7.j.L2, 0));
        ColorStateList colorStateListA = c8.c.a(context, typedArrayObtainStyledAttributes, p7.j.M2);
        ColorStateList colorStateListA2 = c8.c.a(context, typedArrayObtainStyledAttributes, p7.j.R2);
        ColorStateList colorStateListA3 = c8.c.a(context, typedArrayObtainStyledAttributes, p7.j.P2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p7.j.Q2, 0);
        f8.k kVarM = f8.k.b(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.N2, 0), typedArrayObtainStyledAttributes.getResourceId(p7.j.O2, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    void b(TextView textView) {
        c(textView, null);
    }

    void c(TextView textView, ColorStateList colorStateList) {
        f8.g gVar = new f8.g();
        f8.g gVar2 = new f8.g();
        gVar.setShapeAppearanceModel(this.f8054f);
        gVar2.setShapeAppearanceModel(this.f8054f);
        if (colorStateList == null) {
            colorStateList = this.f8051c;
        }
        gVar.R(colorStateList);
        gVar.W(this.f8053e, this.f8052d);
        textView.setTextColor(this.f8050b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f8050b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f8049a;
        u0.s0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
