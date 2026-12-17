package f8;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f8.c f10249m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f10250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f10251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f10252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f10253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    f8.c f10254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f8.c f10255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f8.c f10256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    f8.c f10257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f10258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f10259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f10260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f10261l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface c {
        f8.c a(f8.c cVar);
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i10, int i11) {
        return c(context, i10, i11, 0);
    }

    private static b c(Context context, int i10, int i11, int i12) {
        return d(context, i10, i11, new f8.a(i12));
    }

    private static b d(Context context, int i10, int i11, f8.c cVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(p7.j.f16350e4);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(p7.j.f16358f4, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(p7.j.f16382i4, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(p7.j.f16390j4, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(p7.j.f16374h4, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(p7.j.f16366g4, i12);
            f8.c cVarM = m(typedArrayObtainStyledAttributes, p7.j.f16398k4, cVar);
            f8.c cVarM2 = m(typedArrayObtainStyledAttributes, p7.j.f16422n4, cVarM);
            f8.c cVarM3 = m(typedArrayObtainStyledAttributes, p7.j.f16430o4, cVarM);
            f8.c cVarM4 = m(typedArrayObtainStyledAttributes, p7.j.f16414m4, cVarM);
            return new b().y(i13, cVarM2).C(i14, cVarM3).u(i15, cVarM4).q(i16, m(typedArrayObtainStyledAttributes, p7.j.f16406l4, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return f(context, attributeSet, i10, i11, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return g(context, attributeSet, i10, i11, new f8.a(i12));
    }

    public static b g(Context context, AttributeSet attributeSet, int i10, int i11, f8.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p7.j.f16389j3, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(p7.j.f16397k3, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(p7.j.f16405l3, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static f8.c m(TypedArray typedArray, int i10, f8.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new f8.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new i(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public f h() {
        return this.f10260k;
    }

    public d i() {
        return this.f10253d;
    }

    public f8.c j() {
        return this.f10257h;
    }

    public d k() {
        return this.f10252c;
    }

    public f8.c l() {
        return this.f10256g;
    }

    public f n() {
        return this.f10261l;
    }

    public f o() {
        return this.f10259j;
    }

    public f p() {
        return this.f10258i;
    }

    public d q() {
        return this.f10250a;
    }

    public f8.c r() {
        return this.f10254e;
    }

    public d s() {
        return this.f10251b;
    }

    public f8.c t() {
        return this.f10255f;
    }

    public boolean u(RectF rectF) {
        boolean z10 = this.f10261l.getClass().equals(f.class) && this.f10259j.getClass().equals(f.class) && this.f10258i.getClass().equals(f.class) && this.f10260k.getClass().equals(f.class);
        float fA = this.f10254e.a(rectF);
        return z10 && ((this.f10255f.a(rectF) > fA ? 1 : (this.f10255f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10257h.a(rectF) > fA ? 1 : (this.f10257h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10256g.a(rectF) > fA ? 1 : (this.f10256g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f10251b instanceof j) && (this.f10250a instanceof j) && (this.f10252c instanceof j) && (this.f10253d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f10) {
        return v().o(f10).m();
    }

    public k x(f8.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f10250a = bVar.f10262a;
        this.f10251b = bVar.f10263b;
        this.f10252c = bVar.f10264c;
        this.f10253d = bVar.f10265d;
        this.f10254e = bVar.f10266e;
        this.f10255f = bVar.f10267f;
        this.f10256g = bVar.f10268g;
        this.f10257h = bVar.f10269h;
        this.f10258i = bVar.f10270i;
        this.f10259j = bVar.f10271j;
        this.f10260k = bVar.f10272k;
        this.f10261l = bVar.f10273l;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f10262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f10263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f10264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f10265d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f8.c f10266e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private f8.c f10267f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private f8.c f10268g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private f8.c f10269h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f10270i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f10271j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f10272k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f10273l;

        public b() {
            this.f10262a = h.b();
            this.f10263b = h.b();
            this.f10264c = h.b();
            this.f10265d = h.b();
            this.f10266e = new f8.a(0.0f);
            this.f10267f = new f8.a(0.0f);
            this.f10268g = new f8.a(0.0f);
            this.f10269h = new f8.a(0.0f);
            this.f10270i = h.c();
            this.f10271j = h.c();
            this.f10272k = h.c();
            this.f10273l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f10248a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f10210a;
            }
            return -1.0f;
        }

        public b A(float f10) {
            this.f10266e = new f8.a(f10);
            return this;
        }

        public b B(f8.c cVar) {
            this.f10266e = cVar;
            return this;
        }

        public b C(int i10, f8.c cVar) {
            return D(h.a(i10)).F(cVar);
        }

        public b D(d dVar) {
            this.f10263b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f10) {
            this.f10267f = new f8.a(f10);
            return this;
        }

        public b F(f8.c cVar) {
            this.f10267f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f10) {
            return A(f10).E(f10).w(f10).s(f10);
        }

        public b p(f8.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i10, f8.c cVar) {
            return r(h.a(i10)).t(cVar);
        }

        public b r(d dVar) {
            this.f10265d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f10) {
            this.f10269h = new f8.a(f10);
            return this;
        }

        public b t(f8.c cVar) {
            this.f10269h = cVar;
            return this;
        }

        public b u(int i10, f8.c cVar) {
            return v(h.a(i10)).x(cVar);
        }

        public b v(d dVar) {
            this.f10264c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f10) {
            this.f10268g = new f8.a(f10);
            return this;
        }

        public b x(f8.c cVar) {
            this.f10268g = cVar;
            return this;
        }

        public b y(int i10, f8.c cVar) {
            return z(h.a(i10)).B(cVar);
        }

        public b z(d dVar) {
            this.f10262a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                A(fN);
            }
            return this;
        }

        public b(k kVar) {
            this.f10262a = h.b();
            this.f10263b = h.b();
            this.f10264c = h.b();
            this.f10265d = h.b();
            this.f10266e = new f8.a(0.0f);
            this.f10267f = new f8.a(0.0f);
            this.f10268g = new f8.a(0.0f);
            this.f10269h = new f8.a(0.0f);
            this.f10270i = h.c();
            this.f10271j = h.c();
            this.f10272k = h.c();
            this.f10273l = h.c();
            this.f10262a = kVar.f10250a;
            this.f10263b = kVar.f10251b;
            this.f10264c = kVar.f10252c;
            this.f10265d = kVar.f10253d;
            this.f10266e = kVar.f10254e;
            this.f10267f = kVar.f10255f;
            this.f10268g = kVar.f10256g;
            this.f10269h = kVar.f10257h;
            this.f10270i = kVar.f10258i;
            this.f10271j = kVar.f10259j;
            this.f10272k = kVar.f10260k;
            this.f10273l = kVar.f10261l;
        }
    }

    public k() {
        this.f10250a = h.b();
        this.f10251b = h.b();
        this.f10252c = h.b();
        this.f10253d = h.b();
        this.f10254e = new f8.a(0.0f);
        this.f10255f = new f8.a(0.0f);
        this.f10256g = new f8.a(0.0f);
        this.f10257h = new f8.a(0.0f);
        this.f10258i = h.c();
        this.f10259j = h.c();
        this.f10260k = h.c();
        this.f10261l = h.c();
    }
}
