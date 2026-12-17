package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.n0;
import f4.y;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Class[] f1292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Class[] f1293f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f1294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object[] f1295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f1296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f1297d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class[] f1298c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f1299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f1300b;

        public a(Object obj, String str) {
            this.f1299a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f1300b = cls.getMethod(str, f1298c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f1300b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f1300b.invoke(this.f1299a, menuItem)).booleanValue();
                }
                this.f1300b.invoke(this.f1299a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b {
        f4.b A;
        private CharSequence B;
        private CharSequence C;
        private ColorStateList D = null;
        private PorterDuff.Mode E = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Menu f1301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1304d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1305e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f1306f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f1307g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f1308h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1309i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f1310j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private CharSequence f1311k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private CharSequence f1312l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1313m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private char f1314n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f1315o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private char f1316p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f1317q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f1318r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1319s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f1320t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private boolean f1321u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f1322v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private int f1323w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private String f1324x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private String f1325y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private String f1326z;

        public b(Menu menu) {
            this.f1301a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f1296c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        private void i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f1319s).setVisible(this.f1320t).setEnabled(this.f1321u).setCheckable(this.f1318r >= 1).setTitleCondensed(this.f1312l).setIcon(this.f1313m);
            int i10 = this.f1322v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f1326z != null) {
                if (g.this.f1296c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f1326z));
            }
            if (this.f1318r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.i) {
                    ((androidx.appcompat.view.menu.i) menuItem).t(true);
                } else if (menuItem instanceof j) {
                    ((j) menuItem).h(true);
                }
            }
            String str = this.f1324x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f1292e, g.this.f1294a));
                z10 = true;
            }
            int i11 = this.f1323w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            f4.b bVar = this.A;
            if (bVar != null) {
                y.a(menuItem, bVar);
            }
            y.c(menuItem, this.B);
            y.g(menuItem, this.C);
            y.b(menuItem, this.f1314n, this.f1315o);
            y.f(menuItem, this.f1316p, this.f1317q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                y.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f1308h = true;
            i(this.f1301a.add(this.f1302b, this.f1309i, this.f1310j, this.f1311k));
        }

        public SubMenu b() {
            this.f1308h = true;
            SubMenu subMenuAddSubMenu = this.f1301a.addSubMenu(this.f1302b, this.f1309i, this.f1310j, this.f1311k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f1308h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f1296c.obtainStyledAttributes(attributeSet, h.j.f11280o1);
            this.f1302b = typedArrayObtainStyledAttributes.getResourceId(h.j.f11290q1, 0);
            this.f1303c = typedArrayObtainStyledAttributes.getInt(h.j.f11300s1, 0);
            this.f1304d = typedArrayObtainStyledAttributes.getInt(h.j.f11305t1, 0);
            this.f1305e = typedArrayObtainStyledAttributes.getInt(h.j.f11310u1, 0);
            this.f1306f = typedArrayObtainStyledAttributes.getBoolean(h.j.f11295r1, true);
            this.f1307g = typedArrayObtainStyledAttributes.getBoolean(h.j.f11285p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            e1 e1VarU = e1.u(g.this.f1296c, attributeSet, h.j.f11315v1);
            this.f1309i = e1VarU.n(h.j.f11330y1, 0);
            this.f1310j = (e1VarU.k(h.j.B1, this.f1303c) & (-65536)) | (e1VarU.k(h.j.C1, this.f1304d) & 65535);
            this.f1311k = e1VarU.p(h.j.D1);
            this.f1312l = e1VarU.p(h.j.E1);
            this.f1313m = e1VarU.n(h.j.f11320w1, 0);
            this.f1314n = c(e1VarU.o(h.j.F1));
            this.f1315o = e1VarU.k(h.j.M1, 4096);
            this.f1316p = c(e1VarU.o(h.j.G1));
            this.f1317q = e1VarU.k(h.j.Q1, 4096);
            if (e1VarU.s(h.j.H1)) {
                this.f1318r = e1VarU.a(h.j.H1, false) ? 1 : 0;
            } else {
                this.f1318r = this.f1305e;
            }
            this.f1319s = e1VarU.a(h.j.f11335z1, false);
            this.f1320t = e1VarU.a(h.j.A1, this.f1306f);
            this.f1321u = e1VarU.a(h.j.f11325x1, this.f1307g);
            this.f1322v = e1VarU.k(h.j.R1, -1);
            this.f1326z = e1VarU.o(h.j.I1);
            this.f1323w = e1VarU.n(h.j.J1, 0);
            this.f1324x = e1VarU.o(h.j.L1);
            String strO = e1VarU.o(h.j.K1);
            this.f1325y = strO;
            boolean z10 = strO != null;
            if (z10 && this.f1323w == 0 && this.f1324x == null) {
                this.A = (f4.b) e(strO, g.f1293f, g.this.f1295b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = e1VarU.p(h.j.N1);
            this.C = e1VarU.p(h.j.S1);
            if (e1VarU.s(h.j.P1)) {
                this.E = n0.d(e1VarU.k(h.j.P1, -1), this.E);
            } else {
                this.E = null;
            }
            if (e1VarU.s(h.j.O1)) {
                this.D = e1VarU.c(h.j.O1);
            } else {
                this.D = null;
            }
            e1VarU.w();
            this.f1308h = false;
        }

        public void h() {
            this.f1302b = 0;
            this.f1303c = 0;
            this.f1304d = 0;
            this.f1305e = 0;
            this.f1306f = true;
            this.f1307g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f1292e = clsArr;
        f1293f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f1296c = context;
        Object[] objArr = {context};
        this.f1294a = objArr;
        this.f1295b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        String str = null;
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        str = null;
                        z11 = false;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            f4.b bVar2 = bVar.A;
                            if (bVar2 == null || !bVar2.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f1297d == null) {
            this.f1297d = a(this.f1296c);
        }
        return this.f1297d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof w3.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f1296c.getResources().getLayout(i10);
                    c(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e10) {
                    throw new InflateException("Error inflating menu XML", e10);
                }
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
