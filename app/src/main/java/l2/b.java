package l2;

import android.R;
import android.os.Build;
import k1.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum b {
    Copy(0),
    Paste(1),
    Cut(2),
    SelectAll(3),
    Autofill(4);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ f9.a f13620x = f9.b.a(values());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f13621p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f13622q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13623a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Copy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Paste.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.Cut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.SelectAll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.Autofill.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13623a = iArr;
        }
    }

    b(int i10) {
        this.f13621p = i10;
        this.f13622q = i10;
    }

    public final int f() {
        return this.f13621p;
    }

    public final int g() {
        return this.f13622q;
    }

    public final int i() {
        int i10 = a.f13623a[ordinal()];
        if (i10 == 1) {
            return R.string.copy;
        }
        if (i10 == 2) {
            return R.string.paste;
        }
        if (i10 == 3) {
            return R.string.cut;
        }
        if (i10 == 4) {
            return R.string.selectAll;
        }
        if (i10 == 5) {
            return Build.VERSION.SDK_INT <= 26 ? t.f13181a : R.string.autofill;
        }
        throw new y8.t();
    }
}
