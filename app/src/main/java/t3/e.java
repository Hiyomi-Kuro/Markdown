package t3;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static int a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d[] f19318a;

        public c(d[] dVarArr) {
            this.f19318a = dVarArr;
        }

        public d[] a() {
            return this.f19318a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f19319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19320b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f19321c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f19322d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f19323e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f19324f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f19319a = str;
            this.f19320b = i10;
            this.f19321c = z10;
            this.f19322d = str2;
            this.f19323e = i11;
            this.f19324f = i12;
        }

        public String a() {
            return this.f19319a;
        }

        public int b() {
            return this.f19324f;
        }

        public int c() {
            return this.f19323e;
        }

        public String d() {
            return this.f19322d;
        }

        public int e() {
            return this.f19320b;
        }

        public boolean f() {
            return this.f19321c;
        }
    }

    /* JADX INFO: renamed from: t3.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0351e implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a4.i f19325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a4.i f19326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f19328d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f19329e;

        public C0351e(a4.i iVar, a4.i iVar2, int i10, int i11, String str) {
            this.f19325a = iVar;
            this.f19326b = iVar2;
            this.f19328d = i10;
            this.f19327c = i11;
            this.f19329e = str;
        }

        public a4.i a() {
            return this.f19326b;
        }

        public int b() {
            return this.f19328d;
        }

        public a4.i c() {
            return this.f19325a;
        }

        public String d() {
            return this.f19329e;
        }

        public int e() {
            return this.f19327c;
        }
    }

    private static int a(TypedArray typedArray, int i10) {
        return a.a(typedArray, i10);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p3.c.f15878h);
        String string = typedArrayObtainAttributes.getString(p3.c.f15879i);
        String string2 = typedArrayObtainAttributes.getString(p3.c.f15884n);
        String string3 = typedArrayObtainAttributes.getString(p3.c.f15885o);
        String string4 = typedArrayObtainAttributes.getString(p3.c.f15881k);
        int resourceId = typedArrayObtainAttributes.getResourceId(p3.c.f15880j, 0);
        int integer = typedArrayObtainAttributes.getInteger(p3.c.f15882l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(p3.c.f15883m, 500);
        String string5 = typedArrayObtainAttributes.getString(p3.c.f15886p);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            List listC = c(resources, resourceId);
            return new C0351e(new a4.i(string, string2, string3, listC), string4 != null ? new a4.i(string, string2, string4, listC) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((d[]) arrayList.toArray(new d[0]));
    }

    private static d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), p3.c.f15887q);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(p3.c.f15896z) ? p3.c.f15896z : p3.c.f15889s, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(p3.c.f15894x) ? p3.c.f15894x : p3.c.f15890t, 0);
        int i11 = typedArrayObtainAttributes.hasValue(p3.c.A) ? p3.c.A : p3.c.f15891u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(p3.c.f15895y) ? p3.c.f15895y : p3.c.f15892v);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(p3.c.f15893w) ? p3.c.f15893w : p3.c.f15888r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
