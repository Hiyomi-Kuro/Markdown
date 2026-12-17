package xd;

import android.net.Uri;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f23258a = new ArrayList();

    /* JADX INFO: renamed from: xd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0400a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Pattern f23259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Pattern f23260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f23261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Pattern f23262d;

        public C0400a(String str, String str2, String str3, String str4) throws MalformedURLException {
            if (str != null) {
                try {
                    if ("*".equals(str)) {
                        this.f23259a = null;
                    } else {
                        this.f23259a = Pattern.compile(b(str, false), 2);
                    }
                } catch (NumberFormatException unused) {
                    throw new MalformedURLException("Port must be a number");
                }
            } else {
                this.f23259a = null;
            }
            if ("*".equals(str2)) {
                this.f23260b = null;
            } else if (str2.startsWith("*.")) {
                this.f23260b = Pattern.compile("([a-z0-9.-]*\\.)?" + b(str2.substring(2), false), 2);
            } else {
                this.f23260b = Pattern.compile(b(str2, false), 2);
            }
            if (str3 == null || "*".equals(str3)) {
                this.f23261c = null;
            } else {
                this.f23261c = Integer.valueOf(Integer.parseInt(str3, 10));
            }
            if (str4 != null && !"/*".equals(str4)) {
                this.f23262d = Pattern.compile(b(str4, true));
                return;
            }
            this.f23262d = null;
        }

        private String b(String str, boolean z10) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt == '*' && z10) {
                    sb2.append(".");
                } else if ("\\.[]{}()^$?+|".indexOf(cCharAt) > -1) {
                    sb2.append('\\');
                }
                sb2.append(cCharAt);
            }
            return sb2.toString();
        }

        public boolean a(Uri uri) {
            Integer num;
            Pattern pattern;
            try {
                Pattern pattern2 = this.f23259a;
                if (pattern2 == null || pattern2.matcher(uri.getScheme()).matches()) {
                    Pattern pattern3 = this.f23260b;
                    if ((pattern3 == null || pattern3.matcher(uri.getHost()).matches()) && (((num = this.f23261c) == null || num.equals(Integer.valueOf(uri.getPort()))) && ((pattern = this.f23262d) == null || pattern.matcher(uri.getPath()).matches()))) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e10) {
                q.a("CordovaAllowList", e10.toString());
                return false;
            }
        }
    }

    public void a(String str, boolean z10) {
        String str2 = "*";
        if (this.f23258a != null) {
            try {
                if (str.compareTo("*") == 0) {
                    q.a("CordovaAllowList", "Unlimited access to network resources");
                    this.f23258a = null;
                    return;
                }
                Matcher matcher = Pattern.compile("^((\\*|[A-Za-z-]+):(//)?)?(\\*|((\\*\\.)?[^*/:]+))?(:(\\d+))?(/.*)?").matcher(str);
                if (matcher.matches()) {
                    String strGroup = matcher.group(2);
                    String strGroup2 = matcher.group(4);
                    if ((!"file".equals(strGroup) && !"content".equals(strGroup)) || strGroup2 != null) {
                        str2 = strGroup2;
                    }
                    String strGroup3 = matcher.group(8);
                    String strGroup4 = matcher.group(9);
                    if (strGroup != null) {
                        this.f23258a.add(new C0400a(strGroup, str2, strGroup3, strGroup4));
                    } else {
                        this.f23258a.add(new C0400a("http", str2, strGroup3, strGroup4));
                        this.f23258a.add(new C0400a("https", str2, strGroup3, strGroup4));
                    }
                }
            } catch (Exception unused) {
                q.b("CordovaAllowList", "Failed to add origin %s", str);
            }
        }
    }

    public boolean b(String str) {
        if (this.f23258a == null) {
            return true;
        }
        Uri uri = Uri.parse(str);
        Iterator it = this.f23258a.iterator();
        while (it.hasNext()) {
            if (((C0400a) it.next()).a(uri)) {
                return true;
            }
        }
        return false;
    }
}
