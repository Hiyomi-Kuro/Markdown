package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f3402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f3405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f3407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3408h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class C0052a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3409a;

        static {
            int[] iArr = new int[b.values().length];
            f3409a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3409a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3409a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3409a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3409a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3409a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3409a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3409a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public a(String str, b bVar, Object obj, boolean z10) {
        this.f3402b = str;
        this.f3403c = bVar;
        this.f3401a = z10;
        d(obj);
    }

    public static HashMap a(HashMap map, View view) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : (java.util.Set<String>) map.keySet()) {
            a aVar = (a) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
        return map2;
    }

    public static void b(Context context, XmlPullParser xmlPullParser, HashMap map) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), h.L4);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        b bVar2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == h.M4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == h.W4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == h.N4) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                bVar2 = b.BOOLEAN_TYPE;
            } else if (index == h.P4) {
                bVar2 = b.COLOR_TYPE;
                objValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
            } else if (index == h.O4) {
                bVar2 = b.COLOR_DRAWABLE_TYPE;
                objValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
            } else if (index == h.T4) {
                bVar2 = b.DIMENSION_TYPE;
                objValueOf2 = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
            } else if (index == h.Q4) {
                bVar2 = b.DIMENSION_TYPE;
                objValueOf2 = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            } else if (index == h.R4) {
                bVar2 = b.FLOAT_TYPE;
                objValueOf2 = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
            } else if (index == h.S4) {
                bVar2 = b.INT_TYPE;
                objValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
            } else if (index == h.V4) {
                bVar2 = b.STRING_TYPE;
                objValueOf2 = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == h.U4) {
                bVar2 = b.REFERENCE_TYPE;
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                if (resourceId == -1) {
                    resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
                objValueOf2 = Integer.valueOf(resourceId);
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new a(string, bVar2, objValueOf2, z10));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void c(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : (java.util.Set<String>) map.keySet()) {
            a aVar = (a) map.get(str);
            String str2 = aVar.f3401a ? str : "set" + str;
            try {
                int i10 = C0052a.f3409a[aVar.f3403c.ordinal()];
                Class<?> cls2 = Float.TYPE;
                Class<?> cls3 = Integer.TYPE;
                switch (i10) {
                    case 1:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(aVar.f3404d));
                        break;
                    case 2:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.f3407g));
                        break;
                    case 3:
                        cls.getMethod(str2, CharSequence.class).invoke(view, aVar.f3406f);
                        break;
                    case 4:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(aVar.f3408h));
                        break;
                    case 5:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(aVar.f3408h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(aVar.f3404d));
                        break;
                    case 7:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(aVar.f3405e));
                        break;
                    case 8:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(aVar.f3405e));
                        break;
                }
            } catch (IllegalAccessException e10) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e10.printStackTrace();
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", e11.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(cls.getName());
                sb2.append(" must have a method ");
                sb2.append(str2);
                Log.e("TransitionLayout", sb2.toString());
            } catch (InvocationTargetException e12) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e12.printStackTrace();
            }
        }
    }

    public void d(Object obj) {
        switch (C0052a.f3409a[this.f3403c.ordinal()]) {
            case 1:
            case 6:
                this.f3404d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f3407g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f3406f = (String) obj;
                break;
            case 4:
            case 5:
                this.f3408h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f3405e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f3405e = ((Float) obj).floatValue();
                break;
        }
    }

    public a(a aVar, Object obj) {
        this.f3401a = false;
        this.f3402b = aVar.f3402b;
        this.f3403c = aVar.f3403c;
        d(obj);
    }
}
