package g6;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class __NativeAlias_p_f6f0e8 extends l {
    int Z;
    private ArrayList X = new ArrayList();
    private boolean Y = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    boolean f10853a0 = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f10854b0 = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f10855a;

        a(l lVar) {
            this.f10855a = lVar;
        }

        @Override // g6.l.f
        public void c(l lVar) {
            this.f10855a.V();
            lVar.R(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        __NativeAlias_p_f6f0e8 f10857a;

        b(__NativeAlias_p_f6f0e8 pVar) {
            this.f10857a = pVar;
        }

        @Override // g6.l.f
        public void c(l lVar) {
            __NativeAlias_p_f6f0e8 pVar = this.f10857a;
            int i10 = pVar.Z - 1;
            pVar.Z = i10;
            if (i10 == 0) {
                pVar.f10853a0 = false;
                pVar.r();
            }
            lVar.R(this);
        }

        @Override // g6.m, g6.l.f
        public void d(l lVar) {
            __NativeAlias_p_f6f0e8 pVar = this.f10857a;
            if (pVar.f10853a0) {
                return;
            }
            pVar.c0();
            this.f10857a.f10853a0 = true;
        }
    }

    private void h0(l lVar) {
        this.X.add(lVar);
        lVar.G = this;
    }

    private void q0() {
        b bVar = new b(this);
        Iterator it = this.X.iterator();
        while (it.hasNext()) {
            ((l) it.next()).a(bVar);
        }
        this.Z = this.X.size();
    }

    @Override // g6.l
    public void P(View view) {
        super.P(view);
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).P(view);
        }
    }

    @Override // g6.l
    public void T(View view) {
        super.T(view);
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).T(view);
        }
    }

    @Override // g6.l
    protected void V() {
        if (this.X.isEmpty()) {
            c0();
            r();
            return;
        }
        q0();
        if (this.Y) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                ((l) it.next()).V();
            }
            return;
        }
        for (int i10 = 1; i10 < this.X.size(); i10++) {
            ((l) this.X.get(i10 - 1)).a(new a((l) this.X.get(i10)));
        }
        l lVar = (l) this.X.get(0);
        if (lVar != null) {
            lVar.V();
        }
    }

    @Override // g6.l
    public void X(l.e eVar) {
        super.X(eVar);
        this.f10854b0 |= 8;
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).X(eVar);
        }
    }

    @Override // g6.l
    public void Z(g gVar) {
        super.Z(gVar);
        this.f10854b0 |= 4;
        if (this.X != null) {
            for (int i10 = 0; i10 < this.X.size(); i10++) {
                ((l) this.X.get(i10)).Z(gVar);
            }
        }
    }

    @Override // g6.l
    public void a0(o oVar) {
        super.a0(oVar);
        this.f10854b0 |= 2;
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).a0(oVar);
        }
    }

    @Override // g6.l
    String d0(String str) {
        String strD0 = super.d0(str);
        for (int i10 = 0; i10 < this.X.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strD0);
            sb2.append("\n");
            sb2.append(((l) this.X.get(i10)).d0(str + "  "));
            strD0 = sb2.toString();
        }
        return strD0;
    }

    @Override // g6.l
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 a(l.f fVar) {
        return (__NativeAlias_p_f6f0e8) super.a(fVar);
    }

    @Override // g6.l
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 b(View view) {
        for (int i10 = 0; i10 < this.X.size(); i10++) {
            ((l) this.X.get(i10)).b(view);
        }
        return (__NativeAlias_p_f6f0e8) super.b(view);
    }

    @Override // g6.l
    protected void g() {
        super.g();
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).g();
        }
    }

    public __NativeAlias_p_f6f0e8 g0(l lVar) {
        h0(lVar);
        long j10 = this.f10810r;
        if (j10 >= 0) {
            lVar.W(j10);
        }
        if ((this.f10854b0 & 1) != 0) {
            lVar.Y(u());
        }
        if ((this.f10854b0 & 2) != 0) {
            y();
            lVar.a0(null);
        }
        if ((this.f10854b0 & 4) != 0) {
            lVar.Z(x());
        }
        if ((this.f10854b0 & 8) != 0) {
            lVar.X(t());
        }
        return this;
    }

    @Override // g6.l
    public void i(s sVar) {
        if (I(sVar.f10862b)) {
            for (l lVar : (java.lang.Iterable<l>) this.X) {
                if (lVar.I(sVar.f10862b)) {
                    lVar.i(sVar);
                    sVar.f10863c.add(lVar);
                }
            }
        }
    }

    public l i0(int i10) {
        if (i10 < 0 || i10 >= this.X.size()) {
            return null;
        }
        return (l) this.X.get(i10);
    }

    public int j0() {
        return this.X.size();
    }

    @Override // g6.l
    void k(s sVar) {
        super.k(sVar);
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l) this.X.get(i10)).k(sVar);
        }
    }

    @Override // g6.l
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 R(l.f fVar) {
        return (__NativeAlias_p_f6f0e8) super.R(fVar);
    }

    @Override // g6.l
    public void l(s sVar) {
        if (I(sVar.f10862b)) {
            for (l lVar : (java.lang.Iterable<l>) this.X) {
                if (lVar.I(sVar.f10862b)) {
                    lVar.l(sVar);
                    sVar.f10863c.add(lVar);
                }
            }
        }
    }

    @Override // g6.l
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 S(View view) {
        for (int i10 = 0; i10 < this.X.size(); i10++) {
            ((l) this.X.get(i10)).S(view);
        }
        return (__NativeAlias_p_f6f0e8) super.S(view);
    }

    @Override // g6.l
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 W(long j10) {
        ArrayList arrayList;
        super.W(j10);
        if (this.f10810r >= 0 && (arrayList = this.X) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((l) this.X.get(i10)).W(j10);
            }
        }
        return this;
    }

    @Override // g6.l
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 Y(TimeInterpolator timeInterpolator) {
        this.f10854b0 |= 1;
        ArrayList arrayList = this.X;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((l) this.X.get(i10)).Y(timeInterpolator);
            }
        }
        return (__NativeAlias_p_f6f0e8) super.Y(timeInterpolator);
    }

    @Override // g6.l
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public l clone() {
        __NativeAlias_p_f6f0e8 pVar = (__NativeAlias_p_f6f0e8) super.clone();
        pVar.X = new ArrayList();
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            pVar.h0(((l) this.X.get(i10)).clone());
        }
        return pVar;
    }

    public __NativeAlias_p_f6f0e8 o0(int i10) {
        if (i10 == 0) {
            this.Y = true;
            return this;
        }
        if (i10 == 1) {
            this.Y = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // g6.l
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_p_f6f0e8 b0(long j10) {
        return (__NativeAlias_p_f6f0e8) super.b0(j10);
    }

    @Override // g6.l
    protected void q(ViewGroup viewGroup, t tVar, t tVar2, ArrayList arrayList, ArrayList arrayList2) {
        long jA = A();
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) this.X.get(i10);
            if (jA > 0 && (this.Y || i10 == 0)) {
                long jA2 = lVar.A();
                if (jA2 > 0) {
                    lVar.b0(jA2 + jA);
                } else {
                    lVar.b0(jA);
                }
            }
            lVar.q(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }
}
