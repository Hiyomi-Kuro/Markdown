package i6;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11936a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f11938b = "appassets.androidplatform.net";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f11939c = new ArrayList();

        public a a(String str, b bVar) {
            this.f11939c.add(e4.d.a(str, bVar));
            return this;
        }

        public e b() {
            ArrayList arrayList = new ArrayList();
            for (e4.d dVar : (java.lang.Iterable<e4.d>) this.f11939c) {
                arrayList.add(new c(this.f11938b, (String) dVar.f9667a, this.f11937a, (b) dVar.f9668b));
            }
            return new e(arrayList);
        }

        public a c(String str) {
            this.f11938b = str;
            return this;
        }

        public a d(boolean z10) {
            this.f11937a = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        WebResourceResponse a(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f11940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f11941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f11942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final b f11943d;

        c(String str, String str2, boolean z10, b bVar) {
            if (str2.isEmpty() || str2.charAt(0) != '/') {
                throw new IllegalArgumentException("Path should start with a slash '/'.");
            }
            if (!str2.endsWith("/")) {
                throw new IllegalArgumentException("Path should end with a slash '/'");
            }
            this.f11941b = str;
            this.f11942c = str2;
            this.f11940a = z10;
            this.f11943d = bVar;
        }

        public String a(String str) {
            return str.replaceFirst(this.f11942c, "");
        }

        public b b(Uri uri) {
            if (uri.getScheme().equals("http") && !this.f11940a) {
                return null;
            }
            if ((uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getAuthority().equals(this.f11941b) && uri.getPath().startsWith(this.f11942c)) {
                return this.f11943d;
            }
            return null;
        }
    }

    e(List list) {
        this.f11936a = list;
    }

    public WebResourceResponse a(Uri uri) {
        WebResourceResponse webResourceResponseA;
        for (c cVar : (java.lang.Iterable<c>) this.f11936a) {
            b bVarB = cVar.b(uri);
            if (bVarB != null && (webResourceResponseA = bVarB.a(cVar.a(uri.getPath()))) != null) {
                return webResourceResponseA;
            }
        }
        return null;
    }
}
