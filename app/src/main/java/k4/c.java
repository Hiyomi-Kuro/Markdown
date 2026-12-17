package k4;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f13233x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f13234y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private LayoutInflater f13235z;

    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f13234y = i10;
        this.f13233x = i10;
        this.f13235z = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // k4.a
    public View f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f13235z.inflate(this.f13234y, viewGroup, false);
    }

    @Override // k4.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f13235z.inflate(this.f13233x, viewGroup, false);
    }
}
