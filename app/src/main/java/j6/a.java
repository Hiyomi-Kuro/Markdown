package j6;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f12852c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12854b;

    /* JADX INFO: renamed from: j6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0239a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Set f12855a = new HashSet(Arrays.asList(x.c().a()));
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b extends a {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 23;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c extends a {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d extends a {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e extends a {
        e(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class f extends a {
        f(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class g extends a {
        g(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class h extends a {
        h(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class i extends a {
        i(String str, String str2) {
            super(str, str2);
        }

        @Override // j6.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    a(String str, String str2) {
        this.f12853a = str;
        this.f12854b = str2;
        f12852c.add(this);
    }

    public static Set e() {
        return Collections.unmodifiableSet(f12852c);
    }

    @Override // j6.p
    public String a() {
        return this.f12853a;
    }

    @Override // j6.p
    public boolean b() {
        return c() || d();
    }

    public abstract boolean c();

    public boolean d() {
        return zd.a.b(C0239a.f12855a, this.f12854b);
    }
}
