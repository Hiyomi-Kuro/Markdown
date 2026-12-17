package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0131a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f8035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m f8036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c f8037r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private m f8038s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f8039t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f8040u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f8041v;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class C0131a implements Parcelable.Creator {
        C0131a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createFromParcel(Parcel parcel) {
            return new a((m) parcel.readParcelable(m.class.getClassLoader()), (m) parcel.readParcelable(m.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (m) parcel.readParcelable(m.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f8042f = y.a(m.f(1900, 0).f8118u);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final long f8043g = y.a(m.f(2100, 11).f8118u);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f8044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f8045b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f8046c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8047d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private c f8048e;

        b(a aVar) {
            this.f8044a = f8042f;
            this.f8045b = f8043g;
            this.f8048e = g.a(Long.MIN_VALUE);
            this.f8044a = aVar.f8035p.f8118u;
            this.f8045b = aVar.f8036q.f8118u;
            this.f8046c = Long.valueOf(aVar.f8038s.f8118u);
            this.f8047d = aVar.f8039t;
            this.f8048e = aVar.f8037r;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f8048e);
            m mVarG = m.g(this.f8044a);
            m mVarG2 = m.g(this.f8045b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l10 = this.f8046c;
            return new a(mVarG, mVarG2, cVar, l10 == null ? null : m.g(l10.longValue()), this.f8047d, null);
        }

        public b b(long j10) {
            this.f8046c = Long.valueOf(j10);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c extends Parcelable {
        boolean j(long j10);
    }

    /* synthetic */ a(m mVar, m mVar2, c cVar, m mVar3, int i10, C0131a c0131a) {
        this(mVar, mVar2, cVar, mVar3, i10);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8035p.equals(aVar.f8035p) && this.f8036q.equals(aVar.f8036q) && e4.c.a(this.f8038s, aVar.f8038s) && this.f8039t == aVar.f8039t && this.f8037r.equals(aVar.f8037r);
    }

    public c f() {
        return this.f8037r;
    }

    m g() {
        return this.f8036q;
    }

    int h() {
        return this.f8039t;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8035p, this.f8036q, this.f8038s, Integer.valueOf(this.f8039t), this.f8037r});
    }

    int i() {
        return this.f8041v;
    }

    m k() {
        return this.f8038s;
    }

    m l() {
        return this.f8035p;
    }

    int n() {
        return this.f8040u;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f8035p, 0);
        parcel.writeParcelable(this.f8036q, 0);
        parcel.writeParcelable(this.f8038s, 0);
        parcel.writeParcelable(this.f8037r, 0);
        parcel.writeInt(this.f8039t);
    }

    private a(m mVar, m mVar2, c cVar, m mVar3, int i10) {
        Objects.requireNonNull(mVar, "start cannot be null");
        Objects.requireNonNull(mVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f8035p = mVar;
        this.f8036q = mVar2;
        this.f8038s = mVar3;
        this.f8039t = i10;
        this.f8037r = cVar;
        if (mVar3 != null && mVar.compareTo(mVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (mVar3 != null && mVar3.compareTo(mVar2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > y.k().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f8041v = mVar.s(mVar2) + 1;
        this.f8040u = (mVar2.f8115r - mVar.f8115r) + 1;
    }
}
