package n0;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {
    private static final boolean a(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void b(EditorInfo editorInfo, CharSequence charSequence, long j10, y2.t tVar, String[] strArr) {
        int iE = tVar.e();
        y2.s.a aVar = y2.s.f23512b;
        int i10 = 3;
        int i11 = 6;
        if (y2.s.m(iE, aVar.a())) {
            if (!tVar.h()) {
                i11 = 0;
            }
        } else if (y2.s.m(iE, aVar.e())) {
            i11 = 1;
        } else if (y2.s.m(iE, aVar.c())) {
            i11 = 2;
        } else if (y2.s.m(iE, aVar.d())) {
            i11 = 5;
        } else if (y2.s.m(iE, aVar.f())) {
            i11 = 7;
        } else if (y2.s.m(iE, aVar.g())) {
            i11 = 3;
        } else if (y2.s.m(iE, aVar.h())) {
            i11 = 4;
        } else if (!y2.s.m(iE, aVar.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i11;
        tVar.g();
        if (Build.VERSION.SDK_INT >= 24) {
            p2.f14653a.a(editorInfo, tVar.d());
        }
        int iF = tVar.f();
        y2.z.a aVar2 = y2.z.f23553b;
        if (y2.z.n(iF, aVar2.h())) {
            i10 = 1;
        } else if (y2.z.n(iF, aVar2.a())) {
            editorInfo.imeOptions |= IntCompanionObject.MIN_VALUE;
            i10 = 1;
        } else if (y2.z.n(iF, aVar2.d())) {
            i10 = 2;
        } else if (!y2.z.n(iF, aVar2.g())) {
            if (y2.z.n(iF, aVar2.j())) {
                i10 = 17;
            } else if (y2.z.n(iF, aVar2.c())) {
                i10 = 33;
            } else if (y2.z.n(iF, aVar2.f())) {
                i10 = 129;
            } else if (y2.z.n(iF, aVar2.e())) {
                i10 = 18;
            } else {
                if (!y2.z.n(iF, aVar2.b())) {
                    throw new IllegalStateException("Invalid Keyboard Type");
                }
                i10 = 8194;
            }
        }
        editorInfo.inputType = i10;
        if (!tVar.h() && a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (y2.s.m(tVar.e(), aVar.a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (a(editorInfo.inputType, 1)) {
            int iC = tVar.c();
            y2.y.a aVar3 = y2.y.f23544b;
            if (y2.y.i(iC, aVar3.a())) {
                editorInfo.inputType |= 4096;
            } else if (y2.y.i(iC, aVar3.e())) {
                editorInfo.inputType |= ConstantsKt.DEFAULT_BUFFER_SIZE;
            } else if (y2.y.i(iC, aVar3.c())) {
                editorInfo.inputType |= Spliterator.SUBSIZED;
            }
            if (tVar.b()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = v2.n(j10);
        editorInfo.initialSelEnd = v2.i(j10);
        i4.c.f(editorInfo, charSequence);
        if (strArr != null) {
            i4.c.d(editorInfo, strArr);
        }
        editorInfo.imeOptions |= 33554432;
        if (!__NativeAliasL0.a() || y2.z.n(tVar.f(), aVar2.f()) || y2.z.n(tVar.f(), aVar2.e())) {
            i4.c.g(editorInfo, false);
        } else {
            i4.c.g(editorInfo, true);
            __NativeAlias_p0_d8273e.f14652a.a(editorInfo);
        }
    }

    public static /* synthetic */ void c(EditorInfo editorInfo, CharSequence charSequence, long j10, y2.t tVar, String[] strArr, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            strArr = null;
        }
        b(editorInfo, charSequence, j10, tVar, strArr);
    }
}
