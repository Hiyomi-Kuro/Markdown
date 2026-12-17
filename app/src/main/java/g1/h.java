package g1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p.o0;
import p.z0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f10655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0 f10656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o0 f10657c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f10658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l9.a f10660c;

        a(o0 o0Var, String str, l9.a aVar) {
            this.f10658a = o0Var;
            this.f10659b = str;
            this.f10660c = aVar;
        }

        @Override // g1.g.a
        public void a() {
            List list = (List) this.f10658a.u(this.f10659b);
            if (list != null) {
                list.remove(this.f10660c);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f10658a.x(this.f10659b, list);
        }
    }

    public h(Map map, l9.l lVar) {
        this.f10655a = lVar;
        this.f10656b = (map == null || map.isEmpty()) ? null : j.h(map);
    }

    @Override // g1.g
    public boolean a(Object obj) {
        return ((Boolean) this.f10655a.m(obj)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    @Override // g1.g
    public Map b() {
        long j10;
        long j11;
        long j12;
        char c10;
        long[] jArr;
        long[] jArr2;
        char c11;
        o0 o0Var = this.f10656b;
        if (o0Var == null && this.f10657c == null) {
            return p0.i();
        }
        int i10 = 0;
        int iG = o0Var != null ? o0Var.g() : 0;
        o0 o0Var2 = this.f10657c;
        HashMap map = new HashMap(iG + (o0Var2 != null ? o0Var2.g() : 0));
        o0 o0Var3 = this.f10656b;
        char c12 = 7;
        long j13 = -9187201950435737472L;
        if (o0Var3 != null) {
            Object[] objArr = o0Var3.f15416b;
            Object[] objArr2 = o0Var3.f15417c;
            long[] jArr3 = o0Var3.f15415a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i11 = 0;
                j11 = 128;
                while (true) {
                    long j14 = jArr3[i11];
                    j12 = 255;
                    if ((((~j14) << c12) & j14 & j13) != j13) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j14 & 255) < 128) {
                                int i14 = (i11 << 3) + i13;
                                map.put((String) objArr[i14], (List) objArr2[i14]);
                            }
                            j14 >>= 8;
                            i13++;
                            j13 = j13;
                        }
                        j10 = j13;
                        c10 = 7;
                        if (i12 != 8) {
                            break;
                        }
                    } else {
                        j10 = j13;
                        c10 = 7;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    j13 = j10;
                    c12 = 7;
                }
            } else {
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
                c10 = 7;
            }
        } else {
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            c10 = 7;
        }
        o0 o0Var4 = this.f10657c;
        if (o0Var4 != null) {
            Object[] objArr3 = o0Var4.f15416b;
            Object[] objArr4 = o0Var4.f15417c;
            long[] jArr4 = o0Var4.f15415a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i15 = 0;
                while (true) {
                    long j15 = jArr4[i15];
                    if ((((~j15) << c10) & j15 & j10) != j10) {
                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j15 & j12) < j11) {
                                int i18 = (i15 << 3) + i17;
                                Object obj = objArr3[i18];
                                List list = (List) objArr4[i18];
                                String str = (String) obj;
                                c11 = '\b';
                                if (list.size() == 1) {
                                    Object objB = ((l9.a) list.get(i10)).b();
                                    if (objB != null) {
                                        if (!a(objB)) {
                                            throw new IllegalStateException(d.c(objB).toString());
                                        }
                                        Object[] objArr5 = new Object[1];
                                        objArr5[i10] = objB;
                                        map.put(str, u.g(objArr5));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i10 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objB2 = ((l9.a) list.get(i10)).b();
                                        if (objB2 != null && !a(objB2)) {
                                            throw new IllegalStateException(d.c(objB2).toString());
                                        }
                                        arrayList.add(objB2);
                                        i10++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                c11 = '\b';
                            }
                            j15 >>= c11;
                            i17++;
                            jArr4 = jArr2;
                            i10 = 0;
                        }
                        jArr = jArr4;
                        if (i16 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                    }
                    if (i15 == length2) {
                        break;
                    }
                    i15++;
                    jArr4 = jArr;
                    i10 = 0;
                }
            }
        }
        return map;
    }

    @Override // g1.g
    public Object c(String str) {
        o0 o0Var;
        o0 o0Var2 = this.f10656b;
        List list = o0Var2 != null ? (List) o0Var2.u(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && (o0Var = this.f10656b) != null) {
        }
        return list.get(0);
    }

    @Override // g1.g
    public g.a d(String str, l9.a aVar) {
        if (j.f(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        o0 o0VarB = this.f10657c;
        if (o0VarB == null) {
            o0VarB = z0.b();
            this.f10657c = o0VarB;
        }
        Object objE = o0VarB.e(str);
        if (objE == null) {
            objE = new ArrayList();
            o0VarB.x(str, objE);
        }
        ((List) objE).add(aVar);
        return new a(o0VarB, str, aVar);
    }
}
