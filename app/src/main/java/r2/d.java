package r2;

import androidx.appcompat.app.g0;
import f3.p;
import kotlin.jvm.internal.LongCompanionObject;
import p.f0;
import p.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f17263a = n.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17264b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f17265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f17267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f17268f;

    public d() {
        p.a aVar = p.f10005b;
        this.f17265c = aVar.b();
        this.f17266d = aVar.b();
    }

    public final void a(long j10) {
    }

    public final void b(long j10) {
        f0 f0Var = this.f17263a;
        Object[] objArr = f0Var.f15327c;
        long[] jArr = f0Var.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j11 = jArr[i10];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j11) < 128) {
                        g0.a(objArr[(i10 << 3) + i12]);
                    }
                    j11 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(int i10, long j10, long j11, long j12) {
        g0.a(this.f17263a.b(i10));
    }

    public final long d() {
        return this.f17264b;
    }

    public final f0 e() {
        return this.f17263a;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0049 A[LOOP:0: B:8:0x0014->B:18:0x0049, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x004c A[EDGE_INSN: B:25:0x004c->B:19:0x004c BREAK  A[LOOP:0: B:8:0x0014->B:18:0x0049], SYNTHETIC] */
    public final void f(long j10) {
        if (this.f17264b > j10) {
            return;
        }
        f0 f0Var = this.f17263a;
        Object[] objArr = f0Var.f15327c;
        long[] jArr = f0Var.f15325a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j11 = jArr[i10];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j11) < 128) {
                            g0.a(objArr[(i10 << 3) + i12]);
                        }
                        j11 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        long j12 = LongCompanionObject.MAX_VALUE;
        if (LongCompanionObject.MAX_VALUE == LongCompanionObject.MAX_VALUE) {
            j12 = -1;
        }
        this.f17264b = j12;
    }

    public final boolean g(long j10, long j11, float[] fArr, int i10, int i11) {
        boolean z10;
        if (p.f(j11, this.f17265c)) {
            z10 = false;
        } else {
            this.f17265c = j11;
            z10 = true;
        }
        if (!p.f(j10, this.f17266d)) {
            this.f17266d = j10;
            z10 = true;
        }
        if (fArr != null) {
            this.f17268f = fArr;
            z10 = true;
        }
        long j12 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        if (j12 == this.f17267e) {
            return z10;
        }
        this.f17267e = j12;
        return true;
    }
}
