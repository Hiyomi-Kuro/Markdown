package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class z extends RecyclerView.g<z.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f8139c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final TextView f8140t;

        a(TextView textView) {
            super(textView);
            this.f8140t = textView;
        }
    }

    z(j jVar) {
        this.f8139c = jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f8139c.L1().n();
    }

    int t(int i10) {
        return i10 - this.f8139c.L1().l().f8115r;
    }

    int u(int i10) {
        return this.f8139c.L1().l().f8115r + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void i(a aVar, int i10) {
        int iU = u(i10);
        aVar.f8140t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iU)));
        TextView textView = aVar.f8140t;
        textView.setContentDescription(f.e(textView.getContext(), iU));
        c cVarM1 = this.f8139c.M1();
        if (y.i().get(1) == iU) {
            b bVar = cVarM1.f8060f;
        } else {
            b bVar2 = cVarM1.f8058d;
        }
        this.f8139c.O1();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public a k(ViewGroup viewGroup, int i10) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p7.g.f16272p, viewGroup, false));
    }
}
