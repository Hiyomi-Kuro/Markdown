package f;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_g_4a0a19 implements Parcelable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final IntentSender f9922p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Intent f9923q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f9924r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f9925s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c f9921t = new c(null);
    public static final Parcelable.Creator<__NativeAlias_g_4a0a19> CREATOR = new b();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IntentSender f9926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Intent f9927b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9928c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9929d;

        public a(IntentSender intentSender) {
            t.e(intentSender, "intentSender");
            this.f9926a = intentSender;
        }

        public final __NativeAlias_g_4a0a19 a() {
            return new __NativeAlias_g_4a0a19(this.f9926a, this.f9927b, this.f9928c, this.f9929d);
        }

        public final a b(Intent intent) {
            this.f9927b = intent;
            return this;
        }

        public final a c(int i10, int i11) {
            this.f9929d = i10;
            this.f9928c = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public __NativeAlias_g_4a0a19 createFromParcel(Parcel parcel) {
            t.e(parcel, "inParcel");
            return new __NativeAlias_g_4a0a19(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public __NativeAlias_g_4a0a19[] newArray(int i10) {
            return new __NativeAlias_g_4a0a19[i10];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(k kVar) {
            this();
        }

        private c() {
        }
    }

    public __NativeAlias_g_4a0a19(IntentSender intentSender, Intent intent, int i10, int i11) {
        t.e(intentSender, "intentSender");
        this.f9922p = intentSender;
        this.f9923q = intent;
        this.f9924r = i10;
        this.f9925s = i11;
    }

    public final Intent a() {
        return this.f9923q;
    }

    public final int b() {
        return this.f9924r;
    }

    public final int c() {
        return this.f9925s;
    }

    public final IntentSender d() {
        return this.f9922p;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        t.e(parcel, "dest");
        parcel.writeParcelable(this.f9922p, i10);
        parcel.writeParcelable(this.f9923q, i10);
        parcel.writeInt(this.f9924r);
        parcel.writeInt(this.f9925s);
    }

    private static IntentSender checkedIntentSender(Parcel parcel) {
        t.e(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        t.b(parcelable);
        return (IntentSender) parcelable;
    }

    public __NativeAlias_g_4a0a19(Parcel parcel) {
        this(checkedIntentSender(parcel), (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
