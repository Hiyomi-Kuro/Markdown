package g7;

import android.text.TextUtils;
import android.util.Base64;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.g0;
import com.getcapacitor.h;
import com.getcapacitor.j0;
import com.getcapacitor.k0;
import com.getcapacitor.v0;
import java.util.Spliterator;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f10872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f10873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f10874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public j0 f10875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f10876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public URL f10877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public g7.c f10878g;

        public g7.c a() {
            return this.f10878g;
        }

        public a b() throws IOException {
            g7.c cVar = new g7.c((HttpURLConnection) this.f10877f.openConnection());
            this.f10878g = cVar;
            cVar.j(false);
            this.f10878g.r(this.f10876e);
            Integer num = this.f10872a;
            if (num != null) {
                this.f10878g.k(num.intValue());
            }
            Integer num2 = this.f10873b;
            if (num2 != null) {
                this.f10878g.o(num2.intValue());
            }
            Boolean bool = this.f10874c;
            if (bool != null) {
                this.f10878g.m(bool.booleanValue());
            }
            this.f10878g.q(this.f10875d);
            return this;
        }

        public a c(Integer num) {
            this.f10872a = num;
            return this;
        }

        public a d(Boolean bool) {
            this.f10874c = bool;
            return this;
        }

        public a e(j0 j0Var) {
            this.f10875d = j0Var;
            return this;
        }

        public a f(String str) {
            this.f10876e = str;
            return this;
        }

        public a g(Integer num) {
            this.f10873b = num;
            return this;
        }

        public a h(URL url) {
            this.f10877f = url;
            return this;
        }

        public a i(j0 j0Var, boolean z10) throws IOException, URISyntaxException {
            String query = this.f10877f.getQuery();
            if (query == null) {
                query = "";
            }
            Iterator<String> itKeys = j0Var.keys();
            if (itKeys.hasNext()) {
                StringBuilder sb2 = new StringBuilder(query);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        StringBuilder sb3 = new StringBuilder();
                        JSONArray jSONArray = j0Var.getJSONArray(next);
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            sb3.append(next);
                            sb3.append("=");
                            sb3.append(jSONArray.getString(i10));
                            if (i10 != jSONArray.length() - 1) {
                                sb3.append("&");
                            }
                        }
                        if (sb2.length() > 0) {
                            sb2.append("&");
                        }
                        sb2.append((CharSequence) sb3);
                    } catch (JSONException unused) {
                        if (sb2.length() > 0) {
                            sb2.append("&");
                        }
                        sb2.append(next);
                        sb2.append("=");
                        sb2.append(j0Var.getString(next));
                    }
                }
                String string = sb2.toString();
                URI uri = this.f10877f.toURI();
                if (z10) {
                    this.f10877f = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), string, uri.getFragment()).toURL();
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(uri.getScheme());
                    sb4.append("://");
                    sb4.append(uri.getAuthority());
                    sb4.append(uri.getPath());
                    sb4.append(string.equals("") ? "" : "?" + string);
                    sb4.append(uri.getFragment() != null ? uri.getFragment() : "");
                    this.f10877f = new URL(sb4.toString());
                }
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        void a(Integer num, Integer num2);
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 g7.d$c, still in use, count: 1, list:
  (r0v4 g7.d$c) from 0x0042: SPUT (r0v4 g7.d$c) (LINE:67) g7.d.c.v g7.d$c
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c {
        ARRAY_BUFFER("arraybuffer"),
        BLOB("blob"),
        DOCUMENT("document"),
        JSON("json"),
        TEXT("text");


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final c f10884v = TEXT;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final String f10886p;

        static {
        }

        private c(String str) {
            this.f10886p = str;
        }

        public static c f(String str) {
            for (c cVar : values()) {
                if (cVar.f10886p.equalsIgnoreCase(str)) {
                    return cVar;
                }
            }
            return f10884v;
        }

    }

    public static j0 a(g7.c cVar, c cVar2) throws IOException {
        int iH = cVar.h();
        j0 j0Var = new j0();
        j0Var.put("status", iH);
        j0Var.put("headers", b(cVar));
        j0Var.put(BrowserActivity.EXTRA_URL, cVar.i());
        j0Var.put("data", f(cVar, cVar2));
        if (cVar.a() != null) {
            j0Var.put("error", true);
        }
        return j0Var;
    }

    public static j0 b(g7.c cVar) {
        j0 j0Var = new j0();
        for (Object entryObject : cVar.g().entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            j0Var.j((String) entry.getKey(), TextUtils.join(", ", (Iterable) entry.getValue()));
        }
        return j0Var;
    }

    private static Boolean c(h hVar, URL url) {
        try {
            Class<?> cls = Class.forName("io.ionic.sslpinning.SSLPinning");
            return (Boolean) cls.getDeclaredMethod("isDomainExcluded", h.class, URL.class).invoke(cls.newInstance(), hVar, url);
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public static boolean d(String str, f... fVarArr) {
        if (str != null) {
            for (f fVar : fVarArr) {
                if (str.contains(fVar.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Object e(String str) {
        new JSONObject();
        try {
            if ("null".equals(str.trim())) {
                return JSONObject.NULL;
            }
            if ("true".equals(str.trim())) {
                return Boolean.TRUE;
            }
            if ("false".equals(str.trim())) {
                return Boolean.FALSE;
            }
            if (str.trim().length() <= 0) {
                return "";
            }
            if (str.trim().matches("^\".*\"$")) {
                return str.trim().substring(1, str.trim().length() - 1);
            }
            if (str.trim().matches("^-?\\d+$")) {
                return Integer.valueOf(Integer.parseInt(str.trim()));
            }
            if (str.trim().matches("^-?\\d+(\\.\\d+)?$")) {
                return Double.valueOf(Double.parseDouble(str.trim()));
            }
            try {
                return new j0(str);
            } catch (JSONException unused) {
                return new g0(str);
            }
        } catch (JSONException unused2) {
            return str;
        }
    }

    public static Object f(e eVar, c cVar) throws IOException {
        InputStream inputStreamA = eVar.a();
        String strB = eVar.b("Content-Type");
        if (inputStreamA != null) {
            return d(strB, f.APPLICATION_JSON, f.APPLICATION_VND_API_JSON) ? e(h(inputStreamA)) : h(inputStreamA);
        }
        if (strB != null && strB.contains(f.APPLICATION_JSON.f())) {
            return e(h(eVar.c()));
        }
        InputStream inputStreamC = eVar.c();
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return g(inputStreamC);
        }
        return iOrdinal != 3 ? h(inputStreamC) : e(h(inputStreamC));
    }

    public static String g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[Spliterator.IMMUTABLE];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    String strEncodeToString = Base64.encodeToString(byteArray, 0, byteArray.length, 0);
                    byteArrayOutputStream.close();
                    return strEncodeToString;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String h(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        try {
            StringBuilder sb2 = new StringBuilder();
            String line = bufferedReader.readLine();
            while (line != null) {
                sb2.append(line);
                line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(System.getProperty("line.separator"));
                }
            }
            String string = sb2.toString();
            bufferedReader.close();
            return string;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static j0 i(v0 v0Var, String str, h hVar) throws IOException, URISyntaxException, JSONException {
        String strO = v0Var.o(BrowserActivity.EXTRA_URL, "");
        j0 j0VarL = v0Var.l("headers", new j0());
        j0 j0VarL2 = v0Var.l("params", new j0());
        Integer numH = v0Var.h("connectTimeout");
        Integer numH2 = v0Var.h("readTimeout");
        Boolean boolD = v0Var.d("disableRedirects");
        Boolean boolE = v0Var.e("shouldEncodeUrlParams", Boolean.TRUE);
        c cVarF = c.f(v0Var.n("responseType"));
        String strN = v0Var.n("dataType");
        if (str == null) {
            str = v0Var.o("method", "GET");
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        boolean z10 = upperCase.equals("DELETE") || upperCase.equals("PATCH") || upperCase.equals("POST") || upperCase.equals("PUT");
        URL url = new URL(strO);
        g7.c cVarA = new a().h(url).f(upperCase).e(j0VarL).i(j0VarL2, boolE.booleanValue()).c(numH).g(numH2).d(boolD).b().a();
        if (hVar != null && !c(hVar, url).booleanValue()) {
            cVarA.s(hVar);
        }
        if (z10) {
            k0 k0Var = new k0(v0Var, "data");
            if (k0Var.a() != null) {
                cVarA.n(true);
                cVarA.p(v0Var, k0Var, strN);
            }
        }
        v0Var.g().put("activeCapacitorHttpUrlConnection", cVarA);
        cVarA.e();
        j0 j0VarA = a(cVarA, cVarF);
        cVarA.f();
        v0Var.g().remove("activeCapacitorHttpUrlConnection");
        return j0VarA;
    }
}
