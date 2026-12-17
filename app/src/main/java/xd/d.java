package xd;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.cordova.AllowListPlugin;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f23265i = "ConfigXmlParser";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f23267b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f23268c = new ArrayList(20);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f23269d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f23270e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f23271f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f23272g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f23273h = false;

    public ArrayList a() {
        return this.f23268c;
    }

    public l b() {
        return this.f23267b;
    }

    public void c(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getName().equals("feature")) {
            this.f23268c.add(new r(this.f23270e, this.f23271f, this.f23273h));
            this.f23270e = "";
            this.f23271f = "";
            this.f23269d = false;
            this.f23273h = false;
        }
    }

    public void d(XmlPullParser xmlPullParser) {
        String name = xmlPullParser.getName();
        if (name.equals("feature")) {
            this.f23269d = true;
            this.f23270e = xmlPullParser.getAttributeValue(null, "name");
            return;
        }
        if (this.f23269d && name.equals("param")) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "name");
            this.f23272g = attributeValue;
            if (attributeValue.equals("service")) {
                this.f23270e = xmlPullParser.getAttributeValue(null, "value");
                return;
            }
            if (this.f23272g.equals("package") || this.f23272g.equals("android-package")) {
                this.f23271f = xmlPullParser.getAttributeValue(null, "value");
                return;
            } else {
                if (this.f23272g.equals("onload")) {
                    this.f23273h = "true".equals(xmlPullParser.getAttributeValue(null, "value"));
                    return;
                }
                return;
            }
        }
        if (name.equals("preference")) {
            this.f23267b.d(xmlPullParser.getAttributeValue(null, "name").toLowerCase(Locale.ENGLISH), xmlPullParser.getAttributeValue(null, "value"));
        } else if (name.equals("content")) {
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "src");
            if (attributeValue2 != null) {
                this.f23266a = attributeValue2;
            } else {
                this.f23266a = "index.html";
            }
        }
    }

    public void e(Context context) {
        int identifier = context.getResources().getIdentifier("config", "xml", context.getClass().getPackage().getName());
        if (identifier == 0 && (identifier = context.getResources().getIdentifier("config", "xml", context.getPackageName())) == 0) {
            q.c(f23265i, "res/xml/config.xml is missing!");
        } else {
            this.f23268c.add(new r(AllowListPlugin.PLUGIN_NAME, "org.apache.cordova.AllowListPlugin", true));
            f(context.getResources().getXml(identifier));
        }
    }

    public void f(XmlPullParser xmlPullParser) {
        int next = -1;
        while (next != 1) {
            if (next == 2) {
                d(xmlPullParser);
            } else if (next == 3) {
                c(xmlPullParser);
            }
            try {
                next = xmlPullParser.next();
            } catch (IOException e10) {
                e10.printStackTrace();
            } catch (XmlPullParserException e11) {
                e11.printStackTrace();
            }
        }
    }
}
