package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class i extends BaseAdapter {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f8064s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Calendar f8065p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f8066q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f8067r;

    static {
        f8064s = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public i() {
        Calendar calendarK = y.k();
        this.f8065p = calendarK;
        this.f8066q = calendarK.getMaximum(7);
        this.f8067r = calendarK.getFirstDayOfWeek();
    }

    private int b(int i10) {
        int i11 = i10 + this.f8067r;
        int i12 = this.f8066q;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f8066q) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f8066q;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p7.g.f16268l, viewGroup, false);
        }
        this.f8065p.set(7, b(i10));
        textView.setText(this.f8065p.getDisplayName(7, f8064s, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(p7.h.f16286l), this.f8065p.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public i(int i10) {
        Calendar calendarK = y.k();
        this.f8065p = calendarK;
        this.f8066q = calendarK.getMaximum(7);
        this.f8067r = i10;
    }
}
