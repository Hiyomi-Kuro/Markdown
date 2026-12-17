package t4;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f19358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f19359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f19362e = d.a();

    protected int a(int i10) {
        return i10 + this.f19359b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f19361d) {
            return this.f19359b.getShort(this.f19360c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f19359b = byteBuffer;
        if (byteBuffer == null) {
            this.f19358a = 0;
            this.f19360c = 0;
            this.f19361d = 0;
        } else {
            this.f19358a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f19360c = i11;
            this.f19361d = this.f19359b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f19358a;
        return i11 + this.f19359b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f19358a;
        return this.f19359b.getInt(i11 + this.f19359b.getInt(i11));
    }
}
