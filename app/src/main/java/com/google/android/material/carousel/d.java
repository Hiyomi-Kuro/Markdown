package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f7977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f7978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f7979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f7980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f7981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f7982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f7983g;

    private d(c cVar, List list, List list2) {
        this.f7977a = cVar;
        this.f7978b = Collections.unmodifiableList(list);
        this.f7979c = Collections.unmodifiableList(list2);
        float f10 = ((c) list.get(list.size() - 1)).c().f7973a - cVar.c().f7973a;
        this.f7982f = f10;
        float f11 = cVar.h().f7973a - ((c) list2.get(list2.size() - 1)).h().f7973a;
        this.f7983g = f11;
        this.f7980d = j(f10, list, true);
        this.f7981e = j(f11, list2, false);
    }

    private static int a(c cVar) {
        for (int i10 = 0; i10 < cVar.e().size(); i10++) {
            if (((c.C0129c) cVar.e().get(i10)).f7974b >= 0.0f) {
                return i10;
            }
        }
        return -1;
    }

    private static int b(c cVar, float f10) {
        for (int iG = cVar.g(); iG < cVar.e().size(); iG++) {
            if (f10 == ((c.C0129c) cVar.e().get(iG)).f7975c) {
                return iG;
            }
        }
        return cVar.e().size() - 1;
    }

    private static int c(a aVar, c cVar) {
        for (int size = cVar.e().size() - 1; size >= 0; size--) {
            if (((c.C0129c) cVar.e().get(size)).f7974b <= aVar.a()) {
                return size;
            }
        }
        return -1;
    }

    private static int d(c cVar, float f10) {
        for (int iB = cVar.b() - 1; iB >= 0; iB--) {
            if (f10 == ((c.C0129c) cVar.e().get(iB)).f7975c) {
                return iB;
            }
        }
        return 0;
    }

    static d e(a aVar, c cVar) {
        return new d(cVar, k(cVar), l(aVar, cVar));
    }

    private static float[] j(float f10, List list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            c cVar = (c) list.get(i11);
            c cVar2 = (c) list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? cVar2.c().f7973a - cVar.c().f7973a : cVar.h().f7973a - cVar2.h().f7973a) / f10);
            i10++;
        }
        return fArr;
    }

    private static List k(c cVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        int iA = a(cVar);
        if (!m(cVar) && iA != -1) {
            int iB = (cVar.b() - 1) - iA;
            float f10 = cVar.c().f7974b - (cVar.c().f7976d / 2.0f);
            for (int i10 = 0; i10 <= iB; i10++) {
                c cVar2 = (c) arrayList.get(arrayList.size() - 1);
                int size = cVar.e().size() - 1;
                int i11 = (iA + i10) - 1;
                if (i11 >= 0) {
                    size = b(cVar2, ((c.C0129c) cVar.e().get(i11)).f7975c) - 1;
                }
                arrayList.add(p(cVar2, iA, size, f10, (cVar.b() - i10) - 1, (cVar.g() - i10) - 1));
            }
        }
        return arrayList;
    }

    private static List l(a aVar, c cVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        int iC = c(aVar, cVar);
        if (!n(aVar, cVar) && iC != -1) {
            int iG = iC - cVar.g();
            float f10 = cVar.c().f7974b - (cVar.c().f7976d / 2.0f);
            for (int i10 = 0; i10 < iG; i10++) {
                c cVar2 = (c) arrayList.get(arrayList.size() - 1);
                int i11 = (iC - i10) + 1;
                arrayList.add(p(cVar2, iC, i11 < cVar.e().size() ? d(cVar2, ((c.C0129c) cVar.e().get(i11)).f7975c) + 1 : 0, f10, cVar.b() + i10 + 1, cVar.g() + i10 + 1));
            }
        }
        return arrayList;
    }

    private static boolean m(c cVar) {
        return cVar.a().f7974b - (cVar.a().f7976d / 2.0f) <= 0.0f || cVar.a() == cVar.c();
    }

    private static boolean n(a aVar, c cVar) {
        return cVar.f().f7974b + (cVar.f().f7976d / 2.0f) >= ((float) aVar.a()) || cVar.f() == cVar.h();
    }

    private static c o(List list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return c.i((c) list.get(i10 - 1), (c) list.get(i10), q7.a.b(0.0f, 1.0f, f11, f12, f10));
            }
            i10++;
            f11 = f12;
        }
        return (c) list.get(0);
    }

    private static c p(c cVar, int i10, int i11, float f10, int i12, int i13) {
        ArrayList arrayList = new ArrayList(cVar.e());
        arrayList.add(i11, (c.C0129c) arrayList.remove(i10));
        c.b bVar = new c.b(cVar.d());
        int i14 = 0;
        while (i14 < arrayList.size()) {
            c.C0129c c0129c = (c.C0129c) arrayList.get(i14);
            float f11 = c0129c.f7976d;
            bVar.b((f11 / 2.0f) + f10, c0129c.f7975c, f11, i14 >= i12 && i14 <= i13);
            f10 += c0129c.f7976d;
            i14++;
        }
        return bVar.e();
    }

    c f() {
        return this.f7977a;
    }

    c g() {
        List list = this.f7978b;
        return (c) list.get(list.size() - 1);
    }

    c h() {
        List list = this.f7979c;
        return (c) list.get(list.size() - 1);
    }

    public c i(float f10, float f11, float f12) {
        float f13 = this.f7982f + f11;
        float f14 = f12 - this.f7983g;
        if (f10 < f13) {
            return o(this.f7978b, q7.a.b(1.0f, 0.0f, f11, f13, f10), this.f7980d);
        }
        if (f10 <= f14) {
            return this.f7977a;
        }
        return o(this.f7979c, q7.a.b(0.0f, 1.0f, f14, f12, f10), this.f7981e);
    }
}
