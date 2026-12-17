package k4;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, k4.b.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f13222p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected boolean f13223q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected Cursor f13224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Context f13225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f13226t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected C0244a f13227u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected DataSetObserver f13228v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected k4.b f13229w;

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class C0244a extends ContentObserver {
        C0244a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f13222p = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f13222p = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        e(context, cursor, z10 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorI = i(cursor);
        if (cursorI != null) {
            cursorI.close();
        }
    }

    @Override // k4.b.a
    public Cursor b() {
        return this.f13224r;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f13223q = true;
        } else {
            this.f13223q = false;
        }
        boolean z10 = cursor != null;
        this.f13224r = cursor;
        this.f13222p = z10;
        this.f13225s = context;
        this.f13226t = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f13227u = new C0244a();
            this.f13228v = new b();
        } else {
            this.f13227u = null;
            this.f13228v = null;
        }
        if (z10) {
            C0244a c0244a = this.f13227u;
            if (c0244a != null) {
                cursor.registerContentObserver(c0244a);
            }
            DataSetObserver dataSetObserver = this.f13228v;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f13222p || (cursor = this.f13224r) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f13222p) {
            return null;
        }
        this.f13224r.moveToPosition(i10);
        if (view == null) {
            view = f(this.f13225s, this.f13224r, viewGroup);
        }
        d(view, this.f13225s, this.f13224r);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f13229w == null) {
            this.f13229w = new k4.b(this);
        }
        return this.f13229w;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f13222p || (cursor = this.f13224r) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f13224r;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f13222p && (cursor = this.f13224r) != null && cursor.moveToPosition(i10)) {
            return this.f13224r.getLong(this.f13226t);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f13222p) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f13224r.moveToPosition(i10)) {
            if (view == null) {
                view = g(this.f13225s, this.f13224r, viewGroup);
            }
            d(view, this.f13225s, this.f13224r);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    protected void h() {
        Cursor cursor;
        if (!this.f13223q || (cursor = this.f13224r) == null || cursor.isClosed()) {
            return;
        }
        this.f13222p = this.f13224r.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f13224r;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0244a c0244a = this.f13227u;
            if (c0244a != null) {
                cursor2.unregisterContentObserver(c0244a);
            }
            DataSetObserver dataSetObserver = this.f13228v;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f13224r = cursor;
        if (cursor == null) {
            this.f13226t = -1;
            this.f13222p = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0244a c0244a2 = this.f13227u;
        if (c0244a2 != null) {
            cursor.registerContentObserver(c0244a2);
        }
        DataSetObserver dataSetObserver2 = this.f13228v;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f13226t = cursor.getColumnIndexOrThrow("_id");
        this.f13222p = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
