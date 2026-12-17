package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    g f1420p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1421q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1422r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f1423s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final LayoutInflater f1424t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f1425u;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f1423s = z10;
        this.f1424t = layoutInflater;
        this.f1420p = gVar;
        this.f1425u = i10;
        a();
    }

    void a() {
        i iVarV = this.f1420p.v();
        if (iVarV != null) {
            ArrayList arrayListZ = this.f1420p.z();
            int size = arrayListZ.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((i) arrayListZ.get(i10)) == iVarV) {
                    this.f1421q = i10;
                    return;
                }
            }
        }
        this.f1421q = -1;
    }

    public g b() {
        return this.f1420p;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i getItem(int i10) {
        ArrayList arrayListZ = this.f1423s ? this.f1420p.z() : this.f1420p.E();
        int i11 = this.f1421q;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (i) arrayListZ.get(i10);
    }

    public void d(boolean z10) {
        this.f1422r = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListZ = this.f1423s ? this.f1420p.z() : this.f1420p.E();
        return this.f1421q < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1424t.inflate(this.f1425u, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1420p.F() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f1422r) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
