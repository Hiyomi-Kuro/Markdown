package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();
    final ArrayList A;
    final ArrayList B;
    final boolean C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final int[] f4324p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final ArrayList f4325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final int[] f4326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int[] f4327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int f4328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f4329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final int f4330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final int f4331w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final CharSequence f4332x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final int f4333y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final CharSequence f4334z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    b(androidx.fragment.app.a aVar) {
        int size = aVar.f4585c.size();
        this.f4324p = new int[size * 6];
        if (!aVar.f4591i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f4325q = new ArrayList(size);
        this.f4326r = new int[size];
        this.f4327s = new int[size];
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            x.a aVar2 = (x.a) aVar.f4585c.get(i11);
            int i12 = i10 + 1;
            this.f4324p[i10] = aVar2.f4602a;
            ArrayList arrayList = this.f4325q;
            androidx.fragment.app.i iVar = aVar2.f4603b;
            arrayList.add(iVar != null ? iVar.f4440u : null);
            int[] iArr = this.f4324p;
            iArr[i12] = aVar2.f4604c ? 1 : 0;
            iArr[i10 + 2] = aVar2.f4605d;
            iArr[i10 + 3] = aVar2.f4606e;
            int i13 = i10 + 5;
            iArr[i10 + 4] = aVar2.f4607f;
            i10 += 6;
            iArr[i13] = aVar2.f4608g;
            this.f4326r[i11] = aVar2.f4609h.ordinal();
            this.f4327s[i11] = aVar2.f4610i.ordinal();
        }
        this.f4328t = aVar.f4590h;
        this.f4329u = aVar.f4593k;
        this.f4330v = aVar.f4316v;
        this.f4331w = aVar.f4594l;
        this.f4332x = aVar.f4595m;
        this.f4333y = aVar.f4596n;
        this.f4334z = aVar.f4597o;
        this.A = aVar.f4598p;
        this.B = aVar.f4599q;
        this.C = aVar.f4600r;
    }

    private void a(androidx.fragment.app.a aVar) {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= this.f4324p.length) {
                aVar.f4590h = this.f4328t;
                aVar.f4593k = this.f4329u;
                aVar.f4591i = true;
                aVar.f4594l = this.f4331w;
                aVar.f4595m = this.f4332x;
                aVar.f4596n = this.f4333y;
                aVar.f4597o = this.f4334z;
                aVar.f4598p = this.A;
                aVar.f4599q = this.B;
                aVar.f4600r = this.C;
                return;
            }
            x.a aVar2 = new x.a();
            int i12 = i10 + 1;
            aVar2.f4602a = this.f4324p[i10];
            if (androidx.fragment.app.q.F0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i11 + " base fragment #" + this.f4324p[i12]);
            }
            aVar2.f4609h = androidx.lifecycle.l.b.values()[this.f4326r[i11]];
            aVar2.f4610i = androidx.lifecycle.l.b.values()[this.f4327s[i11]];
            int[] iArr = this.f4324p;
            int i13 = i10 + 2;
            if (iArr[i12] == 0) {
                z10 = false;
            }
            aVar2.f4604c = z10;
            int i14 = iArr[i13];
            aVar2.f4605d = i14;
            int i15 = iArr[i10 + 3];
            aVar2.f4606e = i15;
            int i16 = i10 + 5;
            int i17 = iArr[i10 + 4];
            aVar2.f4607f = i17;
            i10 += 6;
            int i18 = iArr[i16];
            aVar2.f4608g = i18;
            aVar.f4586d = i14;
            aVar.f4587e = i15;
            aVar.f4588f = i17;
            aVar.f4589g = i18;
            aVar.d(aVar2);
            i11++;
        }
    }

    public androidx.fragment.app.a b(androidx.fragment.app.q qVar) {
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(qVar);
        a(aVar);
        aVar.f4316v = this.f4330v;
        for (int i10 = 0; i10 < this.f4325q.size(); i10++) {
            String str = (String) this.f4325q.get(i10);
            if (str != null) {
                ((x.a) aVar.f4585c.get(i10)).f4603b = qVar.c0(str);
            }
        }
        aVar.o(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeIntArray(this.f4324p);
        parcel.writeStringList(this.f4325q);
        parcel.writeIntArray(this.f4326r);
        parcel.writeIntArray(this.f4327s);
        parcel.writeInt(this.f4328t);
        parcel.writeString(this.f4329u);
        parcel.writeInt(this.f4330v);
        parcel.writeInt(this.f4331w);
        TextUtils.writeToParcel(this.f4332x, parcel, 0);
        parcel.writeInt(this.f4333y);
        TextUtils.writeToParcel(this.f4334z, parcel, 0);
        parcel.writeStringList(this.A);
        parcel.writeStringList(this.B);
        parcel.writeInt(this.C ? 1 : 0);
    }

    b(Parcel parcel) {
        this.f4324p = parcel.createIntArray();
        this.f4325q = parcel.createStringArrayList();
        this.f4326r = parcel.createIntArray();
        this.f4327s = parcel.createIntArray();
        this.f4328t = parcel.readInt();
        this.f4329u = parcel.readString();
        this.f4330v = parcel.readInt();
        this.f4331w = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f4332x = (CharSequence) creator.createFromParcel(parcel);
        this.f4333y = parcel.readInt();
        this.f4334z = (CharSequence) creator.createFromParcel(parcel);
        this.A = parcel.createStringArrayList();
        this.B = parcel.createStringArrayList();
        this.C = parcel.readInt() != 0;
    }
}
