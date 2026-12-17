package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f8055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f8056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f8057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f8058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f8059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f8060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b f8061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f8062h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(c8.b.d(context, p7.a.f16181t, j.class.getCanonicalName()), p7.j.f16508y2);
        this.f8055a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.B2, 0));
        this.f8061g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.f16516z2, 0));
        this.f8056b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.A2, 0));
        this.f8057c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.C2, 0));
        ColorStateList colorStateListA = c8.c.a(context, typedArrayObtainStyledAttributes, p7.j.D2);
        this.f8058d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.F2, 0));
        this.f8059e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.E2, 0));
        this.f8060f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(p7.j.G2, 0));
        Paint paint = new Paint();
        this.f8062h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
