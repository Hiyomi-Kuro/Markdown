package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new a();
    final String A;
    final int B;
    final boolean C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final String f4560p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final String f4561q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final boolean f4562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final int f4563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final int f4564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final String f4565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final boolean f4566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final boolean f4567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final boolean f4568x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final boolean f4569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f4570z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u createFromParcel(Parcel parcel) {
            return new u(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u[] newArray(int i10) {
            return new u[i10];
        }
    }

    u(androidx.fragment.app.i iVar) {
        this.f4560p = iVar.getClass().getName();
        this.f4561q = iVar.f4440u;
        this.f4562r = iVar.D;
        this.f4563s = iVar.M;
        this.f4564t = iVar.N;
        this.f4565u = iVar.O;
        this.f4566v = iVar.R;
        this.f4567w = iVar.B;
        this.f4568x = iVar.Q;
        this.f4569y = iVar.P;
        this.f4570z = iVar.f4425h0.ordinal();
        this.A = iVar.f4443x;
        this.B = iVar.f4444y;
        this.C = iVar.Z;
    }

    androidx.fragment.app.i a(m mVar, ClassLoader classLoader) {
        androidx.fragment.app.i iVarA = mVar.a(classLoader, this.f4560p);
        iVarA.f4440u = this.f4561q;
        iVarA.D = this.f4562r;
        iVarA.F = true;
        iVarA.M = this.f4563s;
        iVarA.N = this.f4564t;
        iVarA.O = this.f4565u;
        iVarA.R = this.f4566v;
        iVarA.B = this.f4567w;
        iVarA.Q = this.f4568x;
        iVarA.P = this.f4569y;
        iVarA.f4425h0 = androidx.lifecycle.l.b.values()[this.f4570z];
        iVarA.f4443x = this.A;
        iVarA.f4444y = this.B;
        iVarA.Z = this.C;
        return iVarA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Uuid.SIZE_BITS);
        sb2.append("FragmentState{");
        sb2.append(this.f4560p);
        sb2.append(" (");
        sb2.append(this.f4561q);
        sb2.append(")}:");
        if (this.f4562r) {
            sb2.append(" fromLayout");
        }
        if (this.f4564t != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f4564t));
        }
        String str = this.f4565u;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(this.f4565u);
        }
        if (this.f4566v) {
            sb2.append(" retainInstance");
        }
        if (this.f4567w) {
            sb2.append(" removing");
        }
        if (this.f4568x) {
            sb2.append(" detached");
        }
        if (this.f4569y) {
            sb2.append(" hidden");
        }
        if (this.A != null) {
            sb2.append(" targetWho=");
            sb2.append(this.A);
            sb2.append(" targetRequestCode=");
            sb2.append(this.B);
        }
        if (this.C) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f4560p);
        parcel.writeString(this.f4561q);
        parcel.writeInt(this.f4562r ? 1 : 0);
        parcel.writeInt(this.f4563s);
        parcel.writeInt(this.f4564t);
        parcel.writeString(this.f4565u);
        parcel.writeInt(this.f4566v ? 1 : 0);
        parcel.writeInt(this.f4567w ? 1 : 0);
        parcel.writeInt(this.f4568x ? 1 : 0);
        parcel.writeInt(this.f4569y ? 1 : 0);
        parcel.writeInt(this.f4570z);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C ? 1 : 0);
    }

    u(Parcel parcel) {
        this.f4560p = parcel.readString();
        this.f4561q = parcel.readString();
        this.f4562r = parcel.readInt() != 0;
        this.f4563s = parcel.readInt();
        this.f4564t = parcel.readInt();
        this.f4565u = parcel.readString();
        this.f4566v = parcel.readInt() != 0;
        this.f4567w = parcel.readInt() != 0;
        this.f4568x = parcel.readInt() != 0;
        this.f4569y = parcel.readInt() != 0;
        this.f4570z = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readInt();
        this.C = parcel.readInt() != 0;
    }
}
