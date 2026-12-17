package j6;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f12860c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12862b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends s {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    s(String str, String str2) {
        this.f12861a = str;
        this.f12862b = str2;
        f12860c.add(this);
    }
}
