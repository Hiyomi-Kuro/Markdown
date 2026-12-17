package s9;

import java.util.NoSuchElementException;
import z8.o0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends o0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f18299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f18300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18302s;

    public e(int i10, int i11, int i12) {
        this.f18299p = i12;
        this.f18300q = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f18301r = z10;
        this.f18302s = z10 ? i10 : i11;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18301r;
    }

    @Override // z8.o0
    public int nextInt() {
        int i10 = this.f18302s;
        if (i10 != this.f18300q) {
            this.f18302s = this.f18299p + i10;
            return i10;
        }
        if (!this.f18301r) {
            throw new NoSuchElementException();
        }
        this.f18301r = false;
        return i10;
    }
}
