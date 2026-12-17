package i6;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d[] f11932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f11934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11935d;

    public c(String str, d[] dVarArr) {
        this.f11933b = str;
        this.f11934c = null;
        this.f11932a = dVarArr;
        this.f11935d = 0;
    }

    public String a() {
        return this.f11933b;
    }

    public c(byte[] bArr, d[] dVarArr) {
        Objects.requireNonNull(bArr);
        this.f11934c = bArr;
        this.f11933b = null;
        this.f11932a = dVarArr;
        this.f11935d = 1;
    }
}
