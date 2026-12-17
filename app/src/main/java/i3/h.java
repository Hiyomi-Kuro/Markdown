package i3;

import java.util.Arrays;
import java.util.Comparator;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h extends i3.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i[] f11873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f11874i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11875j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b f11876k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c f11877l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Comparator {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(i iVar, i iVar2) {
            return iVar.f11884r - iVar2.f11884r;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((i) obj, (i) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f11879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f11880b;

        public b(h hVar) {
            this.f11880b = hVar;
        }

        public boolean a(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f11879a.f11882p) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f11890x[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f11879a.f11890x[i10] = f12;
                    } else {
                        this.f11879a.f11890x[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f11879a.f11890x;
                float f13 = fArr[i11] + (iVar.f11890x[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f11879a.f11890x[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.G(this.f11879a);
            }
            return false;
        }

        public void b(i iVar) {
            this.f11879a = iVar;
        }

        public final boolean c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f11879a.f11890x[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(i iVar) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = iVar.f11890x[i10];
                float f11 = this.f11879a.f11890x[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.f11879a.f11890x, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f11879a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f11879a.f11890x[i10] + " ";
                }
            }
            return str + "] " + this.f11879a;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f11872g = Uuid.SIZE_BITS;
        this.f11873h = new i[Uuid.SIZE_BITS];
        this.f11874i = new i[Uuid.SIZE_BITS];
        this.f11875j = 0;
        this.f11876k = new b(this);
        this.f11877l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f11875j + 1;
        i[] iVarArr = this.f11873h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f11873h = iVarArr2;
            this.f11874i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f11873h;
        int i12 = this.f11875j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f11875j = i13;
        if (i13 > 1 && iVarArr3[i12].f11884r > iVar.f11884r) {
            int i14 = 0;
            while (true) {
                i10 = this.f11875j;
                if (i14 >= i10) {
                    break;
                }
                this.f11874i[i14] = this.f11873h[i14];
                i14++;
            }
            Arrays.sort(this.f11874i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f11875j; i15++) {
                this.f11873h[i15] = this.f11874i[i15];
            }
        }
        iVar.f11882p = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f11875j) {
            if (this.f11873h[i10] == iVar) {
                while (true) {
                    int i11 = this.f11875j;
                    if (i10 >= i11 - 1) {
                        this.f11875j = i11 - 1;
                        iVar.f11882p = false;
                        return;
                    } else {
                        i[] iVarArr = this.f11873h;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // i3.b
    public void B(d dVar, i3.b bVar, boolean z10) {
        i iVar = bVar.f11834a;
        if (iVar == null) {
            return;
        }
        i3.b.a aVar = bVar.f11838e;
        int iB = aVar.b();
        for (int i10 = 0; i10 < iB; i10++) {
            i iVarD = aVar.d(i10);
            float fI = aVar.i(i10);
            this.f11876k.b(iVarD);
            if (this.f11876k.a(iVar, fI)) {
                F(iVarD);
            }
            this.f11835b += bVar.f11835b * fI;
        }
        G(iVar);
    }

    @Override // i3.b, i3.d.a
    public void a(i iVar) {
        this.f11876k.b(iVar);
        this.f11876k.e();
        iVar.f11890x[iVar.f11886t] = 1.0f;
        F(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // i3.b, i3.d.a
    public i c(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f11875j; i11++) {
            i iVar = this.f11873h[i11];
            if (!zArr[iVar.f11884r]) {
                this.f11876k.b(iVar);
                if (i10 == -1) {
                    if (this.f11876k.c()) {
                        i10 = i11;
                    }
                } else if (this.f11876k.d(this.f11873h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f11873h[i10];
    }

    @Override // i3.b, i3.d.a
    public void clear() {
        this.f11875j = 0;
        this.f11835b = 0.0f;
    }

    @Override // i3.b, i3.d.a
    public boolean isEmpty() {
        return this.f11875j == 0;
    }

    @Override // i3.b
    public String toString() {
        String str = " goal -> (" + this.f11835b + ") : ";
        for (int i10 = 0; i10 < this.f11875j; i10++) {
            this.f11876k.b(this.f11873h[i10]);
            str = str + this.f11876k + " ";
        }
        return str;
    }
}
