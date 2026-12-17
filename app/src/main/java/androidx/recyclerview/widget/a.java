package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e4.e f5367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f5368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f5369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0082a f5370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f5371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f5372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final h f5373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5374h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface InterfaceC0082a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(int i10, int i11, Object obj);

        void d(b bVar);

        RecyclerView.c0 e(int i10);

        void f(int i10, int i11);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f5377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5378d;

        b(int i10, int i11, int i12, Object obj) {
            this.f5375a = i10;
            this.f5376b = i11;
            this.f5378d = i12;
            this.f5377c = obj;
        }

        String a() {
            int i10 = this.f5375a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f5375a;
            if (i10 != bVar.f5375a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f5378d - this.f5376b) == 1 && this.f5378d == bVar.f5376b && this.f5376b == bVar.f5378d) {
                return true;
            }
            if (this.f5378d != bVar.f5378d || this.f5376b != bVar.f5376b) {
                return false;
            }
            Object obj2 = this.f5377c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f5377c)) {
                    return false;
                }
            } else if (bVar.f5377c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f5375a * 31) + this.f5376b) * 31) + this.f5378d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f5376b + "c:" + this.f5378d + ",p:" + this.f5377c + "]";
        }
    }

    a(InterfaceC0082a interfaceC0082a) {
        this(interfaceC0082a, false);
    }

    private void c(b bVar) {
        r(bVar);
    }

    private void d(b bVar) {
        r(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f5376b;
        int i11 = bVar.f5378d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f5370d.e(i12) != null || h(i12)) {
                if (b11 == 0) {
                    k(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    r(b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f5378d) {
            a(bVar);
            bVar = b(2, i10, i13, null);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f5376b;
        int i11 = bVar.f5378d + i10;
        int i12 = i10;
        byte b10 = -1;
        int i13 = 0;
        while (i10 < i11) {
            if (this.f5370d.e(i10) != null || h(i10)) {
                if (b10 == 0) {
                    k(b(4, i12, i13, bVar.f5377c));
                    i12 = i10;
                    i13 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    r(b(4, i12, i13, bVar.f5377c));
                    i12 = i10;
                    i13 = 0;
                }
                b10 = 0;
            }
            i13++;
            i10++;
        }
        if (i13 != bVar.f5378d) {
            Object obj = bVar.f5377c;
            a(bVar);
            bVar = b(4, i12, i13, obj);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            r(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f5369c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f5369c.get(i11);
            int i12 = bVar.f5375a;
            if (i12 == 8) {
                if (n(bVar.f5378d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f5376b;
                int i14 = bVar.f5378d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f5375a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iV = v(bVar.f5376b, i11);
        int i12 = bVar.f5376b;
        int i13 = bVar.f5375a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f5378d; i15++) {
            int iV2 = v(bVar.f5376b + (i10 * i15), bVar.f5375a);
            int i16 = bVar.f5375a;
            if (i16 == 2 ? iV2 != iV : !(i16 == 4 && iV2 == iV + 1)) {
                b bVarB = b(i16, iV, i14, bVar.f5377c);
                l(bVarB, i12);
                a(bVarB);
                if (bVar.f5375a == 4) {
                    i12 += i14;
                }
                iV = iV2;
                i14 = 1;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f5377c;
        a(bVar);
        if (i14 > 0) {
            b bVarB2 = b(bVar.f5375a, iV, i14, obj);
            l(bVarB2, i12);
            a(bVarB2);
        }
    }

    private void r(b bVar) {
        this.f5369c.add(bVar);
        int i10 = bVar.f5375a;
        if (i10 == 1) {
            this.f5370d.g(bVar.f5376b, bVar.f5378d);
            return;
        }
        if (i10 == 2) {
            this.f5370d.f(bVar.f5376b, bVar.f5378d);
            return;
        }
        if (i10 == 4) {
            this.f5370d.c(bVar.f5376b, bVar.f5378d, bVar.f5377c);
        } else {
            if (i10 == 8) {
                this.f5370d.a(bVar.f5376b, bVar.f5378d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int v(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f5369c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f5369c.get(size);
            int i14 = bVar.f5375a;
            if (i14 == 8) {
                int i15 = bVar.f5376b;
                int i16 = bVar.f5378d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f5376b = i15 + 1;
                            bVar.f5378d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f5376b = i15 - 1;
                            bVar.f5378d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f5378d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f5378d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f5376b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f5376b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f5376b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f5378d;
                    } else if (i14 == 2) {
                        i10 += bVar.f5378d;
                    }
                } else if (i11 == 1) {
                    bVar.f5376b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f5376b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f5369c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f5369c.get(size2);
            if (bVar2.f5375a == 8) {
                int i18 = bVar2.f5378d;
                if (i18 == bVar2.f5376b || i18 < 0) {
                    this.f5369c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f5378d <= 0) {
                this.f5369c.remove(size2);
                a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f5372f) {
            return;
        }
        bVar.f5377c = null;
        this.f5367a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f5367a.b();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f5375a = i10;
        bVar.f5376b = i11;
        bVar.f5378d = i12;
        bVar.f5377c = obj;
        return bVar;
    }

    public int e(int i10) {
        int size = this.f5368b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f5368b.get(i11);
            int i12 = bVar.f5375a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f5376b;
                    if (i13 <= i10) {
                        int i14 = bVar.f5378d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f5376b;
                    if (i15 == i10) {
                        i10 = bVar.f5378d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f5378d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f5376b <= i10) {
                i10 += bVar.f5378d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f5369c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f5370d.d((b) this.f5369c.get(i10));
        }
        t(this.f5369c);
        this.f5374h = 0;
    }

    void j() {
        i();
        int size = this.f5368b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f5368b.get(i10);
            int i11 = bVar.f5375a;
            if (i11 == 1) {
                this.f5370d.d(bVar);
                this.f5370d.g(bVar.f5376b, bVar.f5378d);
            } else if (i11 == 2) {
                this.f5370d.d(bVar);
                this.f5370d.h(bVar.f5376b, bVar.f5378d);
            } else if (i11 == 4) {
                this.f5370d.d(bVar);
                this.f5370d.c(bVar.f5376b, bVar.f5378d, bVar.f5377c);
            } else if (i11 == 8) {
                this.f5370d.d(bVar);
                this.f5370d.a(bVar.f5376b, bVar.f5378d);
            }
            Runnable runnable = this.f5371e;
            if (runnable != null) {
                runnable.run();
            }
        }
        t(this.f5368b);
        this.f5374h = 0;
    }

    void l(b bVar, int i10) {
        this.f5370d.b(bVar);
        int i11 = bVar.f5375a;
        if (i11 == 2) {
            this.f5370d.h(i10, bVar.f5378d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f5370d.c(i10, bVar.f5378d, bVar.f5377c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f5369c.size();
        while (i11 < size) {
            b bVar = (b) this.f5369c.get(i11);
            int i12 = bVar.f5375a;
            if (i12 == 8) {
                int i13 = bVar.f5376b;
                if (i13 == i10) {
                    i10 = bVar.f5378d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f5378d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f5376b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f5378d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f5378d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (i10 & this.f5374h) != 0;
    }

    boolean p() {
        return this.f5368b.size() > 0;
    }

    boolean q() {
        return (this.f5369c.isEmpty() || this.f5368b.isEmpty()) ? false : true;
    }

    void s() {
        this.f5373g.b(this.f5368b);
        int size = this.f5368b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f5368b.get(i10);
            int i11 = bVar.f5375a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f5371e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f5368b.clear();
    }

    void t(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((b) list.get(i10));
        }
        list.clear();
    }

    void u() {
        t(this.f5368b);
        t(this.f5369c);
        this.f5374h = 0;
    }

    a(InterfaceC0082a interfaceC0082a, boolean z10) {
        this.f5367a = new e4.f(30);
        this.f5368b = new ArrayList();
        this.f5369c = new ArrayList();
        this.f5374h = 0;
        this.f5370d = interfaceC0082a;
        this.f5372f = z10;
        this.f5373g = new h(this);
    }
}
