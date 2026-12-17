package c3;

import android.text.style.TtsSpan;
import t2.__NativeAlias_b3_2a5bd0;
import t2.z2;
import y8.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final TtsSpan a(z2 z2Var) {
        if (z2Var instanceof __NativeAlias_b3_2a5bd0) {
            return b((__NativeAlias_b3_2a5bd0) z2Var);
        }
        throw new t();
    }

    public static final TtsSpan b(__NativeAlias_b3_2a5bd0 b3Var) {
        return new TtsSpan.VerbatimBuilder(b3Var.a()).build();
    }
}
