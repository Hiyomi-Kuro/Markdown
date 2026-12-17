package p;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f15388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15389b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {
        final t0 owner;

        a(t0 owner) {
            super(1);
            this.owner = owner;
        }

        @Override // l9.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence m(Object obj) {
            return obj == this.owner ? "(this)" : String.valueOf(obj);
        }
    }

    public /* synthetic */ t0(int i10, m9.k kVar) {
        this(i10);
    }

    public static /* synthetic */ String j(t0 t0Var, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l9.l lVar2 = lVar;
        return t0Var.i(charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public final boolean a(Object obj) {
        return f(obj) >= 0;
    }

    public final boolean b(Iterable iterable) {
        m9.t.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (!a(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object c() {
        if (g()) {
            q.d.d("ObjectList is empty.");
        }
        return this.f15388a[0];
    }

    public final Object d(int i10) {
        if (i10 < 0 || i10 >= this.f15389b) {
            l(i10);
        }
        return this.f15388a[i10];
    }

    public final int e() {
        return this.f15389b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            int i10 = t0Var.f15389b;
            int i11 = this.f15389b;
            if (i10 == i11) {
                Object[] objArr = this.f15388a;
                Object[] objArr2 = t0Var.f15388a;
                s9.f fVarP = s9.g.p(0, i11);
                int iH = fVarP.h();
                int iJ = fVarP.j();
                if (iH > iJ) {
                    return true;
                }
                while (m9.t.a(objArr[iH], objArr2[iH])) {
                    if (iH == iJ) {
                        return true;
                    }
                    iH++;
                }
                return false;
            }
        }
        return false;
    }

    public final int f(Object obj) {
        int i10 = 0;
        if (obj == null) {
            Object[] objArr = this.f15388a;
            int i11 = this.f15389b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f15388a;
        int i12 = this.f15389b;
        while (i10 < i12) {
            if (obj.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final boolean g() {
        return this.f15389b == 0;
    }

    public final boolean h() {
        return this.f15389b != 0;
    }

    public int hashCode() {
        Object[] objArr = this.f15388a;
        int i10 = this.f15389b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String i(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence2);
        Object[] objArr = this.f15388a;
        int i11 = this.f15389b;
        for (int i12 = 0; i12 < i11; i12++) {
            Object obj = objArr[i12];
            if (i12 == i10) {
                sb2.append(charSequence4);
                String string = sb2.toString();
                m9.t.d(string, "toString(...)");
                return string;
            }
            if (i12 != 0) {
                sb2.append(charSequence);
            }
            if (lVar == null) {
                sb2.append(obj);
            } else {
                sb2.append((CharSequence) lVar.m(obj));
            }
        }
        sb2.append(charSequence3);
        String string2 = sb2.toString();
        m9.t.d(string2, "toString(...)");
        return string2;
    }

    public final int k(Object obj) {
        if (obj == null) {
            Object[] objArr = this.f15388a;
            for (int i10 = this.f15389b - 1; -1 < i10; i10--) {
                if (objArr[i10] == null) {
                    return i10;
                }
            }
        } else {
            Object[] objArr2 = this.f15388a;
            for (int i11 = this.f15389b - 1; -1 < i11; i11--) {
                if (obj.equals(objArr2[i11])) {
                    return i11;
                }
            }
        }
        return -1;
    }

    public final void l(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Index ");
        sb2.append(i10);
        sb2.append(" must be in 0..");
        sb2.append(this.f15389b - 1);
        q.d.c(sb2.toString());
    }

    public String toString() {
        return j(this, null, "[", "]", 0, null, new a(this), 25, null);
    }

    private t0(int i10) {
        this.f15388a = i10 == 0 ? u0.c() : new Object[i10];
    }
}
