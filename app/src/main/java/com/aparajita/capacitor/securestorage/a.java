package com.aparajita.capacitor.securestorage;

import com.getcapacitor.v0;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends Throwable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final HashMap f7389r;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f7390p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f7391q = "";

    /* JADX INFO: renamed from: com.aparajita.capacitor.securestorage.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum EnumC0122a {
        missingKey,
        invalidData,
        osError,
        unknownError
    }

    static {
        HashMap map = new HashMap();
        f7389r = map;
        map.put(EnumC0122a.missingKey, "Empty key or missing key param");
        map.put(EnumC0122a.invalidData, "The data in the store is in an invalid format");
        map.put(EnumC0122a.osError, "An OS error occurred (%s)");
        map.put(EnumC0122a.unknownError, "An unknown error occurred: %s");
    }

    a(EnumC0122a enumC0122a) {
        a(enumC0122a, null);
    }

    public static void b(v0 v0Var, EnumC0122a enumC0122a) {
        c(v0Var, enumC0122a, null);
    }

    public static void c(v0 v0Var, EnumC0122a enumC0122a, Throwable th) {
        a aVar = new a(enumC0122a, th);
        v0Var.s(aVar.f7390p, aVar.f7391q);
    }

    void a(EnumC0122a enumC0122a, Throwable th) {
        String str = (String) f7389r.get(enumC0122a);
        if (str != null) {
            int iOrdinal = enumC0122a.ordinal();
            if (iOrdinal != 2 && iOrdinal != 3) {
                this.f7390p = str;
            } else if (th != null) {
                this.f7390p = String.format(str, th.getClass().getSimpleName());
            }
            this.f7391q = enumC0122a.toString();
        }
    }

    public void d(v0 v0Var) {
        v0Var.s(this.f7390p, this.f7391q);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f7390p;
    }

    a(EnumC0122a enumC0122a, Throwable th) {
        a(enumC0122a, th);
    }
}
