package f4;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f10050a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f10051a;

        public a(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f10051a = new b(clipData, i10);
            } else {
                this.f10051a = new C0173d(clipData, i10);
            }
        }

        public d a() {
            return this.f10051a.build();
        }

        public a b(Bundle bundle) {
            this.f10051a.setExtras(bundle);
            return this;
        }

        public a c(int i10) {
            this.f10051a.b(i10);
            return this;
        }

        public a d(Uri uri) {
            this.f10051a.a(uri);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f10052a;

        b(ClipData clipData, int i10) {
            this.f10052a = i.a(clipData, i10);
        }

        @Override // f4.d.c
        public void a(Uri uri) {
            this.f10052a.setLinkUri(uri);
        }

        @Override // f4.d.c
        public void b(int i10) {
            this.f10052a.setFlags(i10);
        }

        @Override // f4.d.c
        public d build() {
            return new d(new e(this.f10052a.build()));
        }

        @Override // f4.d.c
        public void setExtras(Bundle bundle) {
            this.f10052a.setExtras(bundle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface c {
        void a(Uri uri);

        void b(int i10);

        d build();

        void setExtras(Bundle bundle);
    }

    /* JADX INFO: renamed from: f4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0173d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f10053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f10055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f10056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f10057e;

        C0173d(ClipData clipData, int i10) {
            this.f10053a = clipData;
            this.f10054b = i10;
        }

        @Override // f4.d.c
        public void a(Uri uri) {
            this.f10056d = uri;
        }

        @Override // f4.d.c
        public void b(int i10) {
            this.f10055c = i10;
        }

        @Override // f4.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // f4.d.c
        public void setExtras(Bundle bundle) {
            this.f10057e = bundle;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class e implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f10058a;

        e(ContentInfo contentInfo) {
            this.f10058a = f4.c.a(e4.h.g(contentInfo));
        }

        @Override // f4.d.f
        public ClipData a() {
            return this.f10058a.getClip();
        }

        @Override // f4.d.f
        public int b() {
            return this.f10058a.getFlags();
        }

        @Override // f4.d.f
        public ContentInfo c() {
            return this.f10058a;
        }

        @Override // f4.d.f
        public int n() {
            return this.f10058a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f10058a + "}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface f {
        ClipData a();

        int b();

        ContentInfo c();

        int n();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class g implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f10059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f10062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f10063e;

        g(C0173d c0173d) {
            this.f10059a = (ClipData) e4.h.g(c0173d.f10053a);
            this.f10060b = e4.h.c(c0173d.f10054b, 0, 5, "source");
            this.f10061c = e4.h.f(c0173d.f10055c, 1);
            this.f10062d = c0173d.f10056d;
            this.f10063e = c0173d.f10057e;
        }

        @Override // f4.d.f
        public ClipData a() {
            return this.f10059a;
        }

        @Override // f4.d.f
        public int b() {
            return this.f10061c;
        }

        @Override // f4.d.f
        public ContentInfo c() {
            return null;
        }

        @Override // f4.d.f
        public int n() {
            return this.f10060b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ContentInfoCompat{clip=");
            sb2.append(this.f10059a.getDescription());
            sb2.append(", source=");
            sb2.append(d.e(this.f10060b));
            sb2.append(", flags=");
            sb2.append(d.a(this.f10061c));
            if (this.f10062d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f10062d.toString().length() + ")";
            }
            sb2.append(str);
            sb2.append(this.f10063e != null ? ", hasExtras" : "");
            sb2.append("}");
            return sb2.toString();
        }
    }

    d(f fVar) {
        this.f10050a = fVar;
    }

    static String a(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static String e(int i10) {
        if (i10 == 0) {
            return "SOURCE_APP";
        }
        if (i10 == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i10 == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i10 == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i10 != 4) {
            return i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.f10050a.a();
    }

    public int c() {
        return this.f10050a.b();
    }

    public int d() {
        return this.f10050a.n();
    }

    public ContentInfo f() {
        ContentInfo contentInfoC = this.f10050a.c();
        Objects.requireNonNull(contentInfoC);
        return f4.c.a(contentInfoC);
    }

    public String toString() {
        return this.f10050a.toString();
    }
}
