package a4;

import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f45c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f46d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f47e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f48f;

    public i(String str, String str2, String str3, List list) {
        this.f43a = (String) e4.h.g(str);
        this.f44b = (String) e4.h.g(str2);
        this.f45c = (String) e4.h.g(str3);
        this.f46d = (List) e4.h.g(list);
        this.f48f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f46d;
    }

    public int c() {
        return this.f47e;
    }

    String d() {
        return this.f48f;
    }

    public String e() {
        return this.f43a;
    }

    public String f() {
        return this.f44b;
    }

    public String g() {
        return this.f45c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f43a + ", mProviderPackage: " + this.f44b + ", mQuery: " + this.f45c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f46d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f46d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f47e);
        return sb2.toString();
    }
}
