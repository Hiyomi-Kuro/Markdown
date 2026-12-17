package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseIntArray f5763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parcel f5764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f5767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5770k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new p.a(), new p.a(), new p.a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f5764e.writeInt(-1);
        } else {
            this.f5764e.writeInt(bArr.length);
            this.f5764e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f5764e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i10) {
        this.f5764e.writeInt(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f5764e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f5764e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i10 = this.f5768i;
        if (i10 >= 0) {
            int i11 = this.f5763d.get(i10);
            int iDataPosition = this.f5764e.dataPosition();
            this.f5764e.setDataPosition(i11);
            this.f5764e.writeInt(iDataPosition - i11);
            this.f5764e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f5764e;
        int iDataPosition = parcel.dataPosition();
        int i10 = this.f5769j;
        if (i10 == this.f5765f) {
            i10 = this.f5766g;
        }
        return new b(parcel, iDataPosition, i10, this.f5767h + "  ", this.f5760a, this.f5761b, this.f5762c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f5764e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int i10 = this.f5764e.readInt();
        if (i10 < 0) {
            return null;
        }
        byte[] bArr = new byte[i10];
        this.f5764e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f5764e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i10) {
        while (this.f5769j < this.f5766g) {
            int i11 = this.f5770k;
            if (i11 == i10) {
                return true;
            }
            if (String.valueOf(i11).compareTo(String.valueOf(i10)) > 0) {
                return false;
            }
            this.f5764e.setDataPosition(this.f5769j);
            int i12 = this.f5764e.readInt();
            this.f5770k = this.f5764e.readInt();
            this.f5769j += i12;
        }
        return this.f5770k == i10;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f5764e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f5764e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f5764e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i10) {
        a();
        this.f5768i = i10;
        this.f5763d.put(i10, this.f5764e.dataPosition());
        E(0);
        E(i10);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z10) {
        this.f5764e.writeInt(z10 ? 1 : 0);
    }

    private b(Parcel parcel, int i10, int i11, String str, p.a aVar, p.a aVar2, p.a aVar3) {
        super(aVar, aVar2, aVar3);
        this.f5763d = new SparseIntArray();
        this.f5768i = -1;
        this.f5770k = -1;
        this.f5764e = parcel;
        this.f5765f = i10;
        this.f5766g = i11;
        this.f5769j = i10;
        this.f5767h = str;
    }
}
