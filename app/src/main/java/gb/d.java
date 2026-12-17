package gb;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import lc.b0;
import lc.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10919e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f10920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f10921g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f10923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient d f10924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient f f10925d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final d a(f fVar) {
            t.e(fVar, "shortName");
            String strF = fVar.f();
            t.d(strF, "asString(...)");
            return new d(strF, c.f10916d.i(), fVar, null);
        }

        private a() {
        }
    }

    static {
        f fVarO = f.o("<root>");
        t.d(fVarO, "special(...)");
        f10920f = fVarO;
        Pattern patternCompile = Pattern.compile("\\.");
        t.d(patternCompile, "compile(...)");
        f10921g = patternCompile;
    }

    public /* synthetic */ d(String str, d dVar, f fVar, m9.k kVar) {
        this(str, dVar, fVar);
    }

    private final void c() {
        int iD = d(this.f10922a);
        if (iD < 0) {
            this.f10925d = f.j(this.f10922a);
            this.f10924c = c.f10916d.i();
            return;
        }
        String strSubstring = this.f10922a.substring(iD + 1);
        t.d(strSubstring, "substring(...)");
        this.f10925d = f.j(strSubstring);
        String strSubstring2 = this.f10922a.substring(0, iD);
        t.d(strSubstring2, "substring(...)");
        this.f10924c = new d(strSubstring2);
    }

    private final int d(String str) {
        int length = str.length() - 1;
        boolean z10 = false;
        while (length >= 0) {
            char cCharAt = str.charAt(length);
            if (cCharAt == '.' && !z10) {
                return length;
            }
            if (cCharAt == '`') {
                z10 = !z10;
            } else if (cCharAt == '\\') {
                length--;
            }
            length--;
        }
        return -1;
    }

    private static final List i(d dVar) {
        if (dVar.e()) {
            return new ArrayList();
        }
        List listI = i(dVar.g());
        listI.add(dVar.j());
        return listI;
    }

    public final String a() {
        return this.f10922a;
    }

    public final d b(f fVar) {
        String strF;
        t.e(fVar, "name");
        if (e()) {
            strF = fVar.f();
        } else {
            strF = this.f10922a + '.' + fVar.f();
        }
        t.b(strF);
        return new d(strF, this, fVar);
    }

    public final boolean e() {
        return this.f10922a.length() == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && t.a(this.f10922a, ((d) obj).f10922a);
    }

    public final boolean f() {
        return this.f10923b != null || p.d0(a(), Typography.less, 0, false, 6, null) < 0;
    }

    public final d g() {
        d dVar = this.f10924c;
        if (dVar != null) {
            return dVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        d dVar2 = this.f10924c;
        t.b(dVar2);
        return dVar2;
    }

    public final List h() {
        return i(this);
    }

    public int hashCode() {
        return this.f10922a.hashCode();
    }

    public final f j() {
        f fVar = this.f10925d;
        if (fVar != null) {
            return fVar;
        }
        if (e()) {
            throw new IllegalStateException("root");
        }
        c();
        f fVar2 = this.f10925d;
        t.b(fVar2);
        return fVar2;
    }

    public final f k() {
        return e() ? f10920f : j();
    }

    public final boolean l(f fVar) {
        t.e(fVar, "segment");
        if (e()) {
            return false;
        }
        int iD0 = p.d0(this.f10922a, '.', 0, false, 6, null);
        if (iD0 == -1) {
            iD0 = this.f10922a.length();
        }
        int i10 = iD0;
        String strF = fVar.f();
        t.d(strF, "asString(...)");
        return i10 == strF.length() && b0.C(this.f10922a, 0, strF, 0, i10, (16 & 16) != 0 ? false : false);
    }

    public final c m() {
        c cVar = this.f10923b;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f10923b = cVar2;
        return cVar2;
    }

    public String toString() {
        if (!e()) {
            return this.f10922a;
        }
        String strF = f10920f.f();
        t.d(strF, "asString(...)");
        return strF;
    }

    public d(String str, c cVar) {
        t.e(str, "fqName");
        t.e(cVar, "safe");
        this.f10922a = str;
        this.f10923b = cVar;
    }

    public d(String str) {
        t.e(str, "fqName");
        this.f10922a = str;
    }

    private d(String str, d dVar, f fVar) {
        this.f10922a = str;
        this.f10924c = dVar;
        this.f10925d = fVar;
    }
}
