package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Context f1409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    LayoutInflater f1410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    g f1411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ExpandedMenuView f1412s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f1413t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f1414u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f1415v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private m.a f1416w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    a f1417x;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f1418p = -1;

        public a() {
            a();
        }

        void a() {
            i iVarV = e.this.f1411r.v();
            if (iVarV != null) {
                ArrayList arrayListZ = e.this.f1411r.z();
                int size = arrayListZ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((i) arrayListZ.get(i10)) == iVarV) {
                        this.f1418p = i10;
                        return;
                    }
                }
            }
            this.f1418p = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i10) {
            ArrayList arrayListZ = e.this.f1411r.z();
            int i11 = i10 + e.this.f1413t;
            int i12 = this.f1418p;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return (i) arrayListZ.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f1411r.z().size() - e.this.f1413t;
            return this.f1418p < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f1410q.inflate(eVar.f1415v, viewGroup, false);
            }
            ((n.a) view).d(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f1409p = context;
        this.f1410q = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f1417x == null) {
            this.f1417x = new a();
        }
        return this.f1417x;
    }

    public n b(ViewGroup viewGroup) {
        if (this.f1412s == null) {
            this.f1412s = (ExpandedMenuView) this.f1410q.inflate(h.g.f11178g, viewGroup, false);
            if (this.f1417x == null) {
                this.f1417x = new a();
            }
            this.f1412s.setAdapter((ListAdapter) this.f1417x);
            this.f1412s.setOnItemClickListener(this);
        }
        return this.f1412s;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        m.a aVar = this.f1416w;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z10) {
        a aVar = this.f1417x;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.f1416w = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(Context context, g gVar) {
        if (this.f1414u != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1414u);
            this.f1409p = contextThemeWrapper;
            this.f1410q = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1409p != null) {
            this.f1409p = context;
            if (this.f1410q == null) {
                this.f1410q = LayoutInflater.from(context);
            }
        }
        this.f1411r = gVar;
        a aVar = this.f1417x;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new __NativeAlias_h_9e8cfb(rVar).b(null);
        m.a aVar = this.f1416w;
        if (aVar == null) {
            return true;
        }
        aVar.d(rVar);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f1411r.M(this.f1417x.getItem(i10), this, 0);
    }

    public e(int i10, int i11) {
        this.f1415v = i10;
        this.f1414u = i11;
    }
}
