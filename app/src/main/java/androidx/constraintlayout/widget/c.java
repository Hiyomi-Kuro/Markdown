package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f3428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3429b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3430c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f3431d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SparseArray f3432e = new SparseArray();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList f3434b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f3435c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f3436d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f3435c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.f3604f7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.f3613g7) {
                    this.f3433a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3433a);
                } else if (index == h.f3622h7) {
                    this.f3435c = typedArrayObtainStyledAttributes.getResourceId(index, this.f3435c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3435c);
                    context.getResources().getResourceName(this.f3435c);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f3436d = dVar;
                        dVar.e(context, this.f3435c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.f3434b.add(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f3437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f3438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f3439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f3440d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f3441e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f3442f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f3437a = Float.NaN;
            this.f3438b = Float.NaN;
            this.f3439c = Float.NaN;
            this.f3440d = Float.NaN;
            this.f3441e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.D7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.E7) {
                    this.f3441e = typedArrayObtainStyledAttributes.getResourceId(index, this.f3441e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3441e);
                    context.getResources().getResourceName(this.f3441e);
                    if ("layout".equals(resourceTypeName)) {
                        d dVar = new d();
                        this.f3442f = dVar;
                        dVar.e(context, this.f3441e);
                    }
                } else if (index == h.F7) {
                    this.f3440d = typedArrayObtainStyledAttributes.getDimension(index, this.f3440d);
                } else if (index == h.G7) {
                    this.f3438b = typedArrayObtainStyledAttributes.getDimension(index, this.f3438b);
                } else if (index == h.H7) {
                    this.f3439c = typedArrayObtainStyledAttributes.getDimension(index, this.f3439c);
                } else if (index == h.I7) {
                    this.f3437a = typedArrayObtainStyledAttributes.getDimension(index, this.f3437a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    c(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f3428a = constraintLayout;
        a(context, i10);
    }

    private void a(Context context, int i10) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xml);
                                this.f3431d.put(aVar.f3433a, aVar);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        d dVar = new d();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.l(context, xmlPullParser);
                this.f3432e.put(identifier, dVar);
                return;
            }
        }
    }

    public void c(e eVar) {
    }
}
