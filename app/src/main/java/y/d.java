package y;

import android.os.Parcel;
import android.util.Base64;
import e3.k;
import e3.r;
import f3.x;
import f3.z;
import r1.o1;
import r1.t3;
import t2.i2;
import x2.q;
import x2.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Parcel f23310a = Parcel.obtain();

    public final void a(byte b10) {
        this.f23310a.writeByte(b10);
    }

    public final void b(float f10) {
        this.f23310a.writeFloat(f10);
    }

    public final void c(int i10) {
        this.f23310a.writeInt(i10);
    }

    public final void d(k kVar) {
        c(kVar.e());
    }

    public final void e(r rVar) {
        b(rVar.b());
        b(rVar.c());
    }

    public final void f(String str) {
        this.f23310a.writeString(str);
    }

    public final void g(t3 t3Var) {
        m(t3Var.c());
        b(Float.intBitsToFloat((int) (t3Var.d() >> 32)));
        b(Float.intBitsToFloat((int) (t3Var.d() & 4294967295L)));
        b(t3Var.b());
    }

    public final void h(i2 i2Var) {
        long jG = i2Var.g();
        o1.a aVar = o1.f17182b;
        if (!o1.m(jG, aVar.e())) {
            a((byte) 1);
            m(i2Var.g());
        }
        long jK = i2Var.k();
        x.a aVar2 = x.f10023b;
        if (!x.e(jK, aVar2.a())) {
            a((byte) 2);
            j(i2Var.k());
        }
        s sVarN = i2Var.n();
        if (sVarN != null) {
            a((byte) 3);
            i(sVarN);
        }
        q qVarL = i2Var.l();
        if (qVarL != null) {
            int i10 = qVarL.i();
            a((byte) 4);
            o(i10);
        }
        x2.r rVarM = i2Var.m();
        if (rVarM != null) {
            int iK = rVarM.k();
            a((byte) 5);
            l(iK);
        }
        String strJ = i2Var.j();
        if (strJ != null) {
            a((byte) 6);
            f(strJ);
        }
        if (!x.e(i2Var.o(), aVar2.a())) {
            a((byte) 7);
            j(i2Var.o());
        }
        e3.a aVarE = i2Var.e();
        if (aVarE != null) {
            float fH = aVarE.h();
            a((byte) 8);
            k(fH);
        }
        r rVarU = i2Var.u();
        if (rVarU != null) {
            a((byte) 9);
            e(rVarU);
        }
        if (!o1.m(i2Var.d(), aVar.e())) {
            a((byte) 10);
            m(i2Var.d());
        }
        k kVarS = i2Var.s();
        if (kVarS != null) {
            a((byte) 11);
            d(kVarS);
        }
        t3 t3VarR = i2Var.r();
        if (t3VarR != null) {
            a((byte) 12);
            g(t3VarR);
        }
    }

    public final void i(s sVar) {
        c(sVar.l());
    }

    public final void j(long j10) {
        long jG = x.g(j10);
        z.a aVar = z.f10027b;
        byte b10 = 0;
        if (!z.g(jG, aVar.c())) {
            if (z.g(jG, aVar.b())) {
                b10 = 1;
            } else if (z.g(jG, aVar.a())) {
                b10 = 2;
            }
        }
        a(b10);
        if (z.g(x.g(j10), aVar.c())) {
            return;
        }
        b(x.h(j10));
    }

    public final void k(float f10) {
        b(f10);
    }

    public final void l(int i10) {
        x2.r.a aVar = x2.r.f23070b;
        byte b10 = 0;
        if (!x2.r.h(i10, aVar.b())) {
            if (x2.r.h(i10, aVar.a())) {
                b10 = 1;
            } else if (x2.r.h(i10, aVar.d())) {
                b10 = 2;
            } else if (x2.r.h(i10, aVar.c())) {
                b10 = 3;
            }
        }
        a(b10);
    }

    public final void m(long j10) {
        n(j10);
    }

    public final void n(long j10) {
        this.f23310a.writeLong(j10);
    }

    public final void o(int i10) {
        q.a aVar = q.f23066b;
        byte b10 = 0;
        if (!q.f(i10, aVar.b()) && q.f(i10, aVar.a())) {
            b10 = 1;
        }
        a(b10);
    }

    public final String p() {
        return Base64.encodeToString(this.f23310a.marshall(), 0);
    }

    public final void q() {
        this.f23310a.recycle();
        this.f23310a = Parcel.obtain();
    }
}
