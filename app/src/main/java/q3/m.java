package q3;

import android.app.Person;

import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f16800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f16801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f16802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f16803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f16804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f16805f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static m a(PersistableBundle persistableBundle) {
            return new c().e(persistableBundle.getString("name")).f(persistableBundle.getString("uri")).d(persistableBundle.getString("key")).b(persistableBundle.getBoolean("isBot")).c(persistableBundle.getBoolean("isImportant")).a();
        }

        static PersistableBundle b(m mVar) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = mVar.f16800a;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", mVar.f16802c);
            persistableBundle.putString("key", mVar.f16803d);
            persistableBundle.putBoolean("isBot", mVar.f16804e);
            persistableBundle.putBoolean("isImportant", mVar.f16805f);
            return persistableBundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {
        static Person a(m mVar) {
            return new Person.Builder().setName(mVar.d()).setIcon(mVar.b() != null ? mVar.b().l() : null).setUri(mVar.e()).setKey(mVar.c()).setBot(mVar.f()).setImportant(mVar.g()).build();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f16806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f16807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f16808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f16809d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f16810e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f16811f;

        public m a() {
            return new m(this);
        }

        public c b(boolean z10) {
            this.f16810e = z10;
            return this;
        }

        public c c(boolean z10) {
            this.f16811f = z10;
            return this;
        }

        public c d(String str) {
            this.f16809d = str;
            return this;
        }

        public c e(CharSequence charSequence) {
            this.f16806a = charSequence;
            return this;
        }

        public c f(String str) {
            this.f16808c = str;
            return this;
        }
    }

    m(c cVar) {
        this.f16800a = cVar.f16806a;
        this.f16801b = cVar.f16807b;
        this.f16802c = cVar.f16808c;
        this.f16803d = cVar.f16809d;
        this.f16804e = cVar.f16810e;
        this.f16805f = cVar.f16811f;
    }

    public static m a(PersistableBundle persistableBundle) {
        return a.a(persistableBundle);
    }

    public IconCompat b() {
        return this.f16801b;
    }

    public String c() {
        return this.f16803d;
    }

    public CharSequence d() {
        return this.f16800a;
    }

    public String e() {
        return this.f16802c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        String strC = c();
        String strC2 = mVar.c();
        if (strC == null && strC2 == null) {
            return Objects.equals(Objects.toString(d()), Objects.toString(mVar.d())) && Objects.equals(e(), mVar.e()) && Boolean.valueOf(f()).equals(Boolean.valueOf(mVar.f())) && Boolean.valueOf(g()).equals(Boolean.valueOf(mVar.g()));
        }
        return Objects.equals(strC, strC2);
    }

    public boolean f() {
        return this.f16804e;
    }

    public boolean g() {
        return this.f16805f;
    }

    public Person h() {
        return b.a(this);
    }

    public int hashCode() {
        String strC = c();
        return strC != null ? strC.hashCode() : Objects.hash(d(), e(), Boolean.valueOf(f()), Boolean.valueOf(g()));
    }

    public PersistableBundle i() {
        return a.b(this);
    }
}
