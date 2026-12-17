package y;

import android.os.Parcel;
import android.util.Base64;
import e3.k;
import e3.r;
import f3.x;
import f3.y;
import f3.z;
import r1.h0;
import r1.o1;
import r1.t3;
import t2.i2;
import x2.q;
import x2.s;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Parcel f23309a;

    public c(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.f23309a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    private final int a() {
        return this.f23309a.dataAvail();
    }

    private final float b() {
        return e3.a.c(e());
    }

    private final byte c() {
        return this.f23309a.readByte();
    }

    private final float e() {
        return this.f23309a.readFloat();
    }

    private final int i() {
        return this.f23309a.readInt();
    }

    private final t3 j() {
        long jD = d();
        float fE = e();
        return new t3(jD, q1.e.e((((long) Float.floatToRawIntBits(e())) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32)), e(), null);
    }

    private final String l() {
        return this.f23309a.readString();
    }

    private final k m() {
        int i10 = i();
        k.a aVar = k.f9625b;
        boolean z10 = (aVar.b().e() & i10) != 0;
        boolean z11 = (i10 & aVar.d().e()) != 0;
        if (z10 && z11) {
            return aVar.a(u.o(aVar.b(), aVar.d()));
        }
        if (z10) {
            return aVar.b();
        }
        return z11 ? aVar.d() : aVar.c();
    }

    private final r n() {
        return new r(e(), e());
    }

    public final long d() {
        return h0.a(o1.f17182b, this.f23309a.readLong());
    }

    public final int f() {
        byte bC = c();
        if (bC == 0) {
            return q.f23066b.b();
        }
        return bC == 1 ? q.f23066b.a() : q.f23066b.b();
    }

    public final int g() {
        byte bC = c();
        if (bC == 0) {
            return x2.r.f23070b.b();
        }
        if (bC == 1) {
            return x2.r.f23070b.a();
        }
        if (bC == 3) {
            return x2.r.f23070b.c();
        }
        return bC == 2 ? x2.r.f23070b.d() : x2.r.f23070b.b();
    }

    public final s h() {
        return new s(i());
    }

    public final i2 k() {
        f fVar = new f(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.f23309a.dataAvail() > 1) {
            byte bC = c();
            if (bC != 1) {
                if (bC != 2) {
                    if (bC != 3) {
                        if (bC != 4) {
                            if (bC != 5) {
                                if (bC != 6) {
                                    if (bC != 7) {
                                        if (bC != 8) {
                                            if (bC != 9) {
                                                if (bC != 10) {
                                                    if (bC != 11) {
                                                        if (bC == 12) {
                                                            if (a() < 20) {
                                                                break;
                                                            }
                                                            fVar.j(j());
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        if (a() < 4) {
                                                            break;
                                                        }
                                                        fVar.k(m());
                                                    }
                                                } else {
                                                    if (a() < 8) {
                                                        break;
                                                    }
                                                    fVar.a(d());
                                                }
                                            } else {
                                                if (a() < 8) {
                                                    break;
                                                }
                                                fVar.l(n());
                                            }
                                        } else {
                                            if (a() < 4) {
                                                break;
                                            }
                                            fVar.b(e3.a.b(b()));
                                        }
                                    } else {
                                        if (a() < 5) {
                                            break;
                                        }
                                        fVar.i(o());
                                    }
                                } else {
                                    fVar.d(l());
                                }
                            } else {
                                if (a() < 1) {
                                    break;
                                }
                                fVar.g(x2.r.e(g()));
                            }
                        } else {
                            if (a() < 1) {
                                break;
                            }
                            fVar.f(q.c(f()));
                        }
                    } else {
                        if (a() < 4) {
                            break;
                        }
                        fVar.h(h());
                    }
                } else {
                    if (a() < 5) {
                        break;
                    }
                    fVar.e(o());
                }
            } else {
                if (a() < 8) {
                    break;
                }
                fVar.c(d());
            }
        }
        return fVar.m();
    }

    public final long o() {
        long jA;
        byte bC = c();
        if (bC == 1) {
            jA = z.f10027b.b();
        } else {
            jA = bC == 2 ? z.f10027b.a() : z.f10027b.c();
        }
        return z.g(jA, z.f10027b.c()) ? x.f10023b.a() : y.a(e(), jA);
    }
}
