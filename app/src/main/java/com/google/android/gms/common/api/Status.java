package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import j7.b;
import m7.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends m7.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final int f7755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f7756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f7757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final PendingIntent f7758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final i7.a f7759t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Status f7749u = new Status(-1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Status f7750v = new Status(0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Status f7751w = new Status(14);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Status f7752x = new Status(8);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Status f7753y = new Status(15);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Status f7754z = new Status(16);
    public static final Status B = new Status(17);
    public static final Status A = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new a();

    Status(int i10, int i11, String str, PendingIntent pendingIntent, i7.a aVar) {
        this.f7755p = i10;
        this.f7756q = i11;
        this.f7757r = str;
        this.f7758s = pendingIntent;
        this.f7759t = aVar;
    }

    public i7.a a() {
        return this.f7759t;
    }

    public int b() {
        return this.f7756q;
    }

    public String c() {
        return this.f7757r;
    }

    public final String d() {
        String str = this.f7757r;
        return str != null ? str : b.a(this.f7756q);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f7755p == status.f7755p && this.f7756q == status.f7756q && l7.a.a(this.f7757r, status.f7757r) && l7.a.a(this.f7758s, status.f7758s) && l7.a.a(this.f7759t, status.f7759t);
    }

    public int hashCode() {
        return l7.a.b(Integer.valueOf(this.f7755p), Integer.valueOf(this.f7756q), this.f7757r, this.f7758s, this.f7759t);
    }

    public String toString() {
        l7.a.C0259a c0259aC = l7.a.c(this);
        c0259aC.a("statusCode", d());
        c0259aC.a("resolution", this.f7758s);
        return c0259aC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.c(parcel, 1, b());
        c.e(parcel, 2, c(), false);
        c.d(parcel, 3, this.f7758s, i10, false);
        c.d(parcel, 4, a(), i10, false);
        c.c(parcel, 1000, this.f7755p);
        c.b(parcel, iA);
    }

    public Status(int i10) {
        this(i10, null);
    }

    public Status(int i10, String str) {
        this(1, i10, str, null, null);
    }
}
