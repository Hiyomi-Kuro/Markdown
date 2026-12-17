package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import java.util.ArrayList;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3909a = new h();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3910a = new a();

        private a() {
        }

        public static final void a(RemoteViews remoteViews, int i10, String str, BlendMode blendMode) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setBlendMode(i10, str, blendMode);
        }

        public static final void b(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setCharSequence(i10, str, i11);
        }

        public static final void c(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setCharSequenceAttr(i10, str, i11);
        }

        public static final void d(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColor(i10, str, i11);
        }

        public static final void e(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorAttr(i10, str, i11);
        }

        public static final void f(RemoteViews remoteViews, int i10, String str, int i11, int i12) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorInt(i10, str, i11, i12);
        }

        public static final void g(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorStateList(i10, str, i11);
        }

        public static final void h(RemoteViews remoteViews, int i10, String str, ColorStateList colorStateList) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorStateList(i10, str, colorStateList);
        }

        public static final void i(RemoteViews remoteViews, int i10, String str, ColorStateList colorStateList, ColorStateList colorStateList2) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorStateList(i10, str, colorStateList, colorStateList2);
        }

        public static final void j(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setColorStateListAttr(i10, str, i11);
        }

        public static final void k(RemoteViews remoteViews, int i10, String str, float f10, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setFloatDimen(i10, str, f10, i11);
        }

        public static final void l(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setFloatDimen(i10, str, i11);
        }

        public static final void m(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setFloatDimenAttr(i10, str, i11);
        }

        public static final void n(RemoteViews remoteViews, int i10, String str, Icon icon, Icon icon2) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setIcon(i10, str, icon, icon2);
        }

        public static final void o(RemoteViews remoteViews, int i10, String str, float f10, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setIntDimen(i10, str, f10, i11);
        }

        public static final void p(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setIntDimen(i10, str, i11);
        }

        public static final void q(RemoteViews remoteViews, int i10, String str, int i11) {
            t.e(remoteViews, "rv");
            t.e(str, "method");
            remoteViews.setIntDimenAttr(i10, str, i11);
        }
    }

    private h() {
    }

    private final void a(int i10, String str) {
        if (Build.VERSION.SDK_INT >= i10) {
            return;
        }
        throw new IllegalArgumentException((str + " is only available on SDK " + i10 + " and higher").toString());
    }

    public static final void b(RemoteViews remoteViews, int i10, boolean z10) {
        t.e(remoteViews, "<this>");
        remoteViews.setBoolean(i10, "setAdjustViewBounds", z10);
    }

    public static final void c(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setColorFilter", i11);
    }

    public static final void d(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        a.d(remoteViews, i10, "setColorFilter", i11);
    }

    public static final void e(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setImageAlpha", i11);
    }

    public static final void f(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setGravity", i11);
    }

    public static final void g(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setHeight", i11);
    }

    public static final void h(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setMaxLines", i11);
    }

    public static final void i(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        a.g(remoteViews, i10, "setTextColor", i11);
    }

    public static final void j(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setWidth", i11);
    }

    public static final void k(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        remoteViews.setInt(i10, "setBackgroundColor", i11);
    }

    public static final void l(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            a.d(remoteViews, i10, "setBackgroundColor", i11);
        } else {
            remoteViews.setInt(i10, "setBackgroundResource", i11);
        }
    }

    public static final void m(RemoteViews remoteViews, int i10, boolean z10) {
        t.e(remoteViews, "<this>");
        f3909a.a(31, "setClipToOutline");
        remoteViews.setBoolean(i10, "setClipToOutline", z10);
    }

    public static final void n(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        f3909a.a(16, "setInflatedId");
        remoteViews.setInt(i10, "setInflatedId", i11);
    }

    public static final void o(RemoteViews remoteViews, int i10, int i11) {
        t.e(remoteViews, "<this>");
        f3909a.a(16, "setLayoutResource");
        remoteViews.setInt(i10, "setLayoutResource", i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final a f3911e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long[] f3912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RemoteViews[] f3913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f3915d;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class a {
            public /* synthetic */ a(m9.k kVar) {
                this();
            }

            private a() {
            }
        }

        public b(long[] jArr, RemoteViews[] remoteViewsArr, boolean z10, int i10) {
            t.e(jArr, "ids");
            t.e(remoteViewsArr, "views");
            this.f3912a = jArr;
            this.f3913b = remoteViewsArr;
            this.f3914c = z10;
            this.f3915d = i10;
            if (jArr.length != remoteViewsArr.length) {
                throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
            }
            if (i10 < 1) {
                throw new IllegalArgumentException("View type count must be >= 1");
            }
            ArrayList arrayList = new ArrayList(remoteViewsArr.length);
            for (RemoteViews remoteViews : remoteViewsArr) {
                arrayList.add(Integer.valueOf(remoteViews.getLayoutId()));
            }
            int size = u.W(arrayList).size();
            if (size <= i10) {
                return;
            }
            throw new IllegalArgumentException(("View type count is set to " + i10 + ", but the collection contains " + size + " different layout ids").toString());
        }

        public final int a() {
            return this.f3912a.length;
        }

        public final long b(int i10) {
            return this.f3912a[i10];
        }

        public final RemoteViews c(int i10) {
            return this.f3913b[i10];
        }

        public final int d() {
            return this.f3915d;
        }

        public final boolean e() {
            return this.f3914c;
        }

        public b(Parcel parcel) {
            t.e(parcel, "parcel");
            int i10 = parcel.readInt();
            long[] jArr = new long[i10];
            this.f3912a = jArr;
            parcel.readLongArray(jArr);
            Parcelable.Creator creator = RemoteViews.CREATOR;
            t.d(creator, "CREATOR");
            RemoteViews[] remoteViewsArr = new RemoteViews[i10];
            parcel.readTypedArray(remoteViewsArr, creator);
            this.f3913b = (RemoteViews[]) z8.n.n0(remoteViewsArr);
            this.f3914c = parcel.readInt() == 1;
            this.f3915d = parcel.readInt();
        }
    }
}
