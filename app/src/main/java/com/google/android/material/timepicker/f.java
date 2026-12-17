package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c f8499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f8500q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int f8501r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f8502s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f8503t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f8504u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f8505v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    public f(int i10, int i11, int i12, int i13) {
        this.f8502s = i10;
        this.f8503t = i11;
        this.f8504u = i12;
        this.f8501r = i13;
        this.f8505v = c(i10);
        this.f8499p = new c(59);
        this.f8500q = new c(i13 == 1 ? 23 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return b(resources, charSequence, "%02d");
    }

    public static String b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int c(int i10) {
        return i10 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f8502s == fVar.f8502s && this.f8503t == fVar.f8503t && this.f8501r == fVar.f8501r && this.f8504u == fVar.f8504u;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8501r), Integer.valueOf(this.f8502s), Integer.valueOf(this.f8503t), Integer.valueOf(this.f8504u)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f8502s);
        parcel.writeInt(this.f8503t);
        parcel.writeInt(this.f8504u);
        parcel.writeInt(this.f8501r);
    }

    protected f(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
