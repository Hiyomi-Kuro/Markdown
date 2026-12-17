package t2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static final int b(List list, int i10) {
        int i11;
        byte b10;
        int iB = ((x) z8.u.m0(list)).b();
        boolean z10 = false;
        if (!(i10 <= ((x) z8.u.m0(list)).b())) {
            __nativeprobe.T2ErrorBridge.illegalArgument("Index " + i10 + " should be less or equal than last line's end " + iB);
        }
        int size = list.size() - 1;
        int i12 = 0;
        while (true) {
            if (i12 > size) {
                i11 = -(i12 + 1);
                break;
            }
            i11 = (i12 + size) >>> 1;
            x xVar = (x) list.get(i11);
            if (xVar.f() > i10) {
                b10 = 1;
            } else {
                b10 = xVar.b() <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 >= 0) {
                if (b10 <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i12 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            z10 = true;
        }
        if (!z10) {
            __nativeprobe.T2ErrorBridge.illegalArgument("Found paragraph index " + i11 + " should be in range [0, " + list.size() + ").\nDebug info: index=" + i10 + ", paragraphs=[" + h3.a.d(list, null, null, null, 0, null, new l9.l() { // from class: t2.s
                @Override // l9.l
                public final Object m(Object obj) {
                    return t.c((x) obj);
                }
            }, 31, null) + ']');
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(x xVar) {
        return '[' + xVar.f() + ", " + xVar.b() + ')';
    }

    public static final int d(List list, int i10) {
        byte b10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            x xVar = (x) list.get(i12);
            if (xVar.g() > i10) {
                b10 = 1;
            } else {
                b10 = xVar.c() <= i10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int e(List list, float f10) {
        byte b10;
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((x) z8.u.m0(list)).a()) {
            return z8.u.n(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            x xVar = (x) list.get(i11);
            if (xVar.h() > f10) {
                b10 = 1;
            } else {
                b10 = xVar.a() <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final void f(List list, long j10, l9.l lVar) {
        int size = list.size();
        for (int iB = b(list, t2.v2.l(j10)); iB < size; iB++) {
            x xVar = (x) list.get(iB);
            if (xVar.f() >= t2.v2.k(j10)) {
                return;
            }
            if (xVar.f() != xVar.b()) {
                lVar.m(xVar);
            }
        }
    }
}
