package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class n extends BaseAdapter {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f8120t = y.k().getMaximum(4);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f8121u = (y.k().getMaximum(5) + y.k().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final m f8122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Collection f8123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    c f8124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final a f8125s;

    n(m mVar, d dVar, a aVar, h hVar) {
        this.f8122p = mVar;
        this.f8125s = aVar;
        this.f8123q = dVar.m();
    }

    private String c(Context context, long j10) {
        return f.a(context, j10, j(j10), i(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f8124r == null) {
            this.f8124r = new c(context);
        }
    }

    private boolean h(long j10) {
        throw null;
    }

    private boolean j(long j10) {
        return y.i().getTimeInMillis() == j10;
    }

    private void m(TextView textView, long j10, int i10) {
        b bVar;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(c(textView.getContext(), j10));
        if (this.f8125s.f().j(j10)) {
            textView.setEnabled(true);
            boolean zH = h(j10);
            textView.setSelected(zH);
            if (zH) {
                bVar = this.f8124r.f8056b;
            } else {
                bVar = j(j10) ? this.f8124r.f8057c : this.f8124r.f8055a;
            }
        } else {
            textView.setEnabled(false);
            bVar = this.f8124r.f8061g;
        }
        bVar.b(textView);
    }

    private void n(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (m.g(j10).equals(this.f8122p)) {
            int iO = this.f8122p.o(j10);
            m((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iO) - materialCalendarGridView.getFirstVisiblePosition()), j10, iO);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f8122p.l(this.f8125s.h());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > k()) {
            return null;
        }
        return Long.valueOf(this.f8122p.n(l(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p7.g.f16267k, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            m mVar = this.f8122p;
            if (iB >= mVar.f8117t) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(mVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        m(textView, item.longValue(), i11);
        return textView;
    }

    boolean g(long j10) {
        throw null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f8121u;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f8122p.f8116s;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(long j10) {
        throw null;
    }

    int k() {
        return (b() + this.f8122p.f8117t) - 1;
    }

    int l(int i10) {
        return (i10 - b()) + 1;
    }

    public void o(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f8123q.iterator();
        while (it.hasNext()) {
            n(materialCalendarGridView, ((Long) it.next()).longValue());
        }
    }

    boolean p(int i10) {
        return i10 >= b() && i10 <= k();
    }
}
