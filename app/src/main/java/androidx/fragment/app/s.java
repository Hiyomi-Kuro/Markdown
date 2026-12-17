package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f4544p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList f4545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    b[] f4546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f4547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    String f4548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ArrayList f4549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ArrayList f4550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ArrayList f4551w;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public s[] newArray(int i10) {
            return new s[i10];
        }
    }

    public s() {
        this.f4548t = null;
        this.f4549u = new ArrayList();
        this.f4550v = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f4544p);
        parcel.writeStringList(this.f4545q);
        parcel.writeTypedArray(this.f4546r, i10);
        parcel.writeInt(this.f4547s);
        parcel.writeString(this.f4548t);
        parcel.writeStringList(this.f4549u);
        parcel.writeTypedList(this.f4550v);
        parcel.writeTypedList(this.f4551w);
    }

    public s(Parcel parcel) {
        this.f4548t = null;
        this.f4549u = new ArrayList();
        this.f4550v = new ArrayList();
        this.f4544p = parcel.createStringArrayList();
        this.f4545q = parcel.createStringArrayList();
        this.f4546r = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f4547s = parcel.readInt();
        this.f4548t = parcel.readString();
        this.f4549u = parcel.createStringArrayList();
        this.f4550v = parcel.createTypedArrayList(androidx.fragment.app.c.CREATOR);
        this.f4551w = parcel.createTypedArrayList(androidx.fragment.app.q.k.CREATOR);
    }
}
