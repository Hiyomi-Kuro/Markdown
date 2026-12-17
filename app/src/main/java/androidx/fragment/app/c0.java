package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c0 extends Writer {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f4343p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private StringBuilder f4344q = new StringBuilder(Uuid.SIZE_BITS);

    c0(String str) {
        this.f4343p = str;
    }

    private void a() {
        if (this.f4344q.length() > 0) {
            Log.d(this.f4343p, this.f4344q.toString());
            StringBuilder sb2 = this.f4344q;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f4344q.append(c10);
            }
        }
    }
}
