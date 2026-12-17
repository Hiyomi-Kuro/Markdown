package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m implements Comparable, Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Calendar f8113p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final int f8114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f8115r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f8116s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int f8117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final long f8118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f8119v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m createFromParcel(Parcel parcel) {
            return m.f(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m[] newArray(int i10) {
            return new m[i10];
        }
    }

    private m(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = y.d(calendar);
        this.f8113p = calendarD;
        this.f8114q = calendarD.get(2);
        this.f8115r = calendarD.get(1);
        this.f8116s = calendarD.getMaximum(7);
        this.f8117t = calendarD.getActualMaximum(5);
        this.f8118u = calendarD.getTimeInMillis();
    }

    static m f(int i10, int i11) {
        Calendar calendarK = y.k();
        calendarK.set(1, i10);
        calendarK.set(2, i11);
        return new m(calendarK);
    }

    static m g(long j10) {
        Calendar calendarK = y.k();
        calendarK.setTimeInMillis(j10);
        return new m(calendarK);
    }

    static m i() {
        return new m(y.i());
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(m mVar) {
        return this.f8113p.compareTo(mVar.f8113p);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((m) obj);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f8114q == mVar.f8114q && this.f8115r == mVar.f8115r;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8114q), Integer.valueOf(this.f8115r)});
    }

    int l(int i10) {
        int i11 = this.f8113p.get(7);
        if (i10 <= 0) {
            i10 = this.f8113p.getFirstDayOfWeek();
        }
        int i12 = i11 - i10;
        return i12 < 0 ? i12 + this.f8116s : i12;
    }

    long n(int i10) {
        Calendar calendarD = y.d(this.f8113p);
        calendarD.set(5, i10);
        return calendarD.getTimeInMillis();
    }

    int o(long j10) {
        Calendar calendarD = y.d(this.f8113p);
        calendarD.setTimeInMillis(j10);
        return calendarD.get(5);
    }

    String p() {
        if (this.f8119v == null) {
            this.f8119v = f.d(this.f8113p.getTimeInMillis());
        }
        return this.f8119v;
    }

    long q() {
        return this.f8113p.getTimeInMillis();
    }

    m r(int i10) {
        Calendar calendarD = y.d(this.f8113p);
        calendarD.add(2, i10);
        return new m(calendarD);
    }

    int s(m mVar) {
        if (this.f8113p instanceof GregorianCalendar) {
            return ((mVar.f8115r - this.f8115r) * 12) + (mVar.f8114q - this.f8114q);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f8115r);
        parcel.writeInt(this.f8114q);
    }
}
