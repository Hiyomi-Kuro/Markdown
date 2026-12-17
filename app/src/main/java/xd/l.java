package xd;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f23299a = new HashMap(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f23300b;

    public boolean a(String str, boolean z10) {
        String str2 = (String) this.f23299a.get(str.toLowerCase(Locale.ENGLISH));
        return str2 != null ? Boolean.parseBoolean(str2) : z10;
    }

    public int b(String str, int i10) {
        String str2 = (String) this.f23299a.get(str.toLowerCase(Locale.ENGLISH));
        return str2 != null ? (int) Long.decode(str2).longValue() : i10;
    }

    public String c(String str, String str2) {
        String str3 = (String) this.f23299a.get(str.toLowerCase(Locale.ENGLISH));
        return str3 != null ? str3 : str2;
    }

    public void d(String str, String str2) {
        this.f23299a.put(str.toLowerCase(Locale.ENGLISH), str2);
    }

    public void e(Bundle bundle) {
        this.f23300b = bundle;
    }
}
