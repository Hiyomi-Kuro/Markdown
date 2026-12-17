package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class o extends RecyclerView.g<o.b> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.material.datepicker.a f8126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.m f8127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8128e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f8129p;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f8129p = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f8129p.getAdapter().p(i10)) {
                o.this.f8127d.a(this.f8129p.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final TextView f8131t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final MaterialCalendarGridView f8132u;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(p7.e.f16250u);
            this.f8131t = textView;
            u0.p0(textView, true);
            this.f8132u = (MaterialCalendarGridView) linearLayout.findViewById(p7.e.f16246q);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    o(Context context, d dVar, com.google.android.material.datepicker.a aVar, h hVar, j.m mVar) {
        m mVarL = aVar.l();
        m mVarG = aVar.g();
        m mVarK = aVar.k();
        if (mVarL.compareTo(mVarK) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (mVarK.compareTo(mVarG) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f8128e = (n.f8120t * j.P1(context)) + (k.Z1(context) ? j.P1(context) : 0);
        this.f8126c = aVar;
        this.f8127d = mVar;
        r(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f8126c.i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long d(int i10) {
        return this.f8126c.l().r(i10).q();
    }

    m u(int i10) {
        return this.f8126c.l().r(i10);
    }

    CharSequence v(int i10) {
        return u(i10).p();
    }

    int w(m mVar) {
        return this.f8126c.l().s(mVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void i(b bVar, int i10) {
        m mVarR = this.f8126c.l().r(i10);
        bVar.f8131t.setText(mVarR.p());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f8132u.findViewById(p7.e.f16246q);
        if (materialCalendarGridView.getAdapter() == null || !mVarR.equals(materialCalendarGridView.getAdapter().f8122p)) {
            n nVar = new n(mVarR, null, this.f8126c, null);
            materialCalendarGridView.setNumColumns(mVarR.f8116s);
            materialCalendarGridView.setAdapter((ListAdapter) nVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().o(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b k(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(p7.g.f16270n, viewGroup, false);
        if (!k.Z1(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f8128e));
        return new b(linearLayout, true);
    }
}
