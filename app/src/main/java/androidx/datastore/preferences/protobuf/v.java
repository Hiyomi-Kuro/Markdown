package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class v extends IOException {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private k0 f4180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f4181q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends v {
        public a(String str) {
            super(str);
        }
    }

    public v(String str) {
        super(str);
        this.f4180p = null;
    }

    static v b() {
        return new v("Protocol message end-group tag did not match expected tag.");
    }

    static v c() {
        return new v("Protocol message contained an invalid tag (zero).");
    }

    static v d() {
        return new v("Protocol message had invalid UTF-8.");
    }

    static a e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    static v f() {
        return new v("CodedInputStream encountered a malformed varint.");
    }

    static v g() {
        return new v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static v h() {
        return new v("Failed to parse the message.");
    }

    static v i() {
        return new v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    static v l() {
        return new v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static v m() {
        return new v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f4181q;
    }

    void j() {
        this.f4181q = true;
    }

    public v k(k0 k0Var) {
        this.f4180p = k0Var;
        return this;
    }

    public v(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f4180p = null;
    }
}
