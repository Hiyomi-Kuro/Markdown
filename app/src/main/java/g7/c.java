package g7;

import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.getcapacitor.g0;
import com.getcapacitor.h;
import com.getcapacitor.j0;
import com.getcapacitor.k0;
import com.getcapacitor.v0;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f10871a;

    public c(HttpURLConnection httpURLConnection) {
        this.f10871a = httpURLConnection;
        l();
    }

    private String d() {
        Locale locale = Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault();
        String language = locale.getLanguage();
        String country = locale.getCountry();
        if (TextUtils.isEmpty(language)) {
            return "";
        }
        return !TextUtils.isEmpty(country) ? String.format("%s-%s,%s;q=0.5", language, country, language) : String.format("%s;q=0.5", language);
    }

    private void l() {
        String strD = d();
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        this.f10871a.setRequestProperty("Accept-Language", strD);
    }

    private void t(String str, g0 g0Var) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(this.f10871a.getOutputStream());
        try {
            String str2 = str.split(";")[1].split("=")[1];
            for (Object obj : g0Var.a()) {
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    String string = jSONObject.getString("type");
                    String string2 = jSONObject.getString("key");
                    String string3 = jSONObject.getString("value");
                    if (string.equals("string")) {
                        dataOutputStream.writeBytes("--" + str2 + "\r\n");
                        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + string2 + "\"\r\n\r\n");
                        dataOutputStream.writeBytes(string3);
                        dataOutputStream.writeBytes("\r\n");
                    } else if (string.equals("base64File")) {
                        String string4 = jSONObject.getString("fileName");
                        String string5 = jSONObject.getString("contentType");
                        dataOutputStream.writeBytes("--" + str2 + "\r\n");
                        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + string2 + "\"; filename=\"" + string4 + "\"\r\n");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Content-Type: ");
                        sb2.append(string5);
                        sb2.append("\r\n");
                        dataOutputStream.writeBytes(sb2.toString());
                        dataOutputStream.writeBytes("Content-Transfer-Encoding: binary\r\n");
                        dataOutputStream.writeBytes("\r\n");
                        if (Build.VERSION.SDK_INT >= 26) {
                            dataOutputStream.write(Base64.getDecoder().decode(string3));
                        }
                        dataOutputStream.writeBytes("\r\n");
                    }
                }
            }
            dataOutputStream.writeBytes("--" + str2 + "--\r\n");
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw __r977Rethrow(th);
        }
    }

    private void u(j0 j0Var) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(this.f10871a.getOutputStream());
        try {
            Iterator<String> itKeys = j0Var.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = j0Var.get(next);
                dataOutputStream.writeBytes(next);
                dataOutputStream.writeBytes("=");
                dataOutputStream.writeBytes(URLEncoder.encode(obj.toString(), "UTF-8"));
                if (itKeys.hasNext()) {
                    dataOutputStream.writeBytes("&");
                }
            }
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw __r977Rethrow(th);
        }
    }

    private void v(String str) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(this.f10871a.getOutputStream());
        try {
            dataOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // g7.e
    public InputStream a() {
        return this.f10871a.getErrorStream();
    }

    @Override // g7.e
    public String b(String str) {
        return this.f10871a.getHeaderField(str);
    }

    @Override // g7.e
    public InputStream c() throws IOException {
        return this.f10871a.getInputStream();
    }

    public void e() throws IOException {
        this.f10871a.connect();
    }

    public void f() {
        this.f10871a.disconnect();
    }

    public Map g() {
        return this.f10871a.getHeaderFields();
    }

    public int h() throws IOException {
        return this.f10871a.getResponseCode();
    }

    public URL i() {
        return this.f10871a.getURL();
    }

    public void j(boolean z10) {
        this.f10871a.setAllowUserInteraction(z10);
    }

    public void k(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("timeout can not be negative");
        }
        this.f10871a.setConnectTimeout(i10);
    }

    public void m(boolean z10) {
        this.f10871a.setInstanceFollowRedirects(!z10);
    }

    public void n(boolean z10) {
        this.f10871a.setDoOutput(z10);
    }

    public void o(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("timeout can not be negative");
        }
        this.f10871a.setReadTimeout(i10);
    }

    public void p(v0 v0Var, k0 k0Var, String str) throws IOException, org.json.JSONException {
        String strN;
        String requestProperty = this.f10871a.getRequestProperty("Content-Type");
        if (requestProperty == null || requestProperty.isEmpty()) {
            return;
        }
        if (requestProperty.contains("application/json")) {
            g0 g0VarC = null;
            if (k0Var != null) {
                strN = k0Var.toString();
            } else {
                g0VarC = v0Var.c("data", null);
                strN = "";
            }
            if (g0VarC != null) {
                strN = g0VarC.toString();
            } else if (k0Var == null) {
                strN = v0Var.n("data");
            }
            v(strN != null ? strN : "");
            return;
        }
        if (str == null || !str.equals("file")) {
            if (requestProperty.contains("application/x-www-form-urlencoded")) {
                try {
                    u(k0Var.c());
                    return;
                } catch (Exception unused) {
                    v(k0Var.toString());
                    return;
                }
            } else if (str == null || !str.equals("formData")) {
                v(k0Var.toString());
                return;
            } else {
                t(requestProperty, k0Var.b());
                return;
            }
        }
        DataOutputStream dataOutputStream = new DataOutputStream(this.f10871a.getOutputStream());
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                dataOutputStream.write(Base64.getDecoder().decode(k0Var.toString()));
            }
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void q(j0 j0Var) {
        Iterator<String> itKeys = j0Var.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f10871a.setRequestProperty(next, j0Var.getString(next));
        }
    }

    public void r(String str) throws ProtocolException {
        this.f10871a.setRequestMethod(str);
    }

    public void s(h hVar) {
        try {
            Class<?> cls = Class.forName("io.ionic.sslpinning.SSLPinning");
            SSLSocketFactory sSLSocketFactory = (SSLSocketFactory) cls.getDeclaredMethod("getSSLSocketFactory", h.class).invoke(cls.newInstance(), hVar);
            if (sSLSocketFactory != null) {
                ((HttpsURLConnection) this.f10871a).setSSLSocketFactory(sSLSocketFactory);
            }
        } catch (Exception unused) {
        }
    }
}
