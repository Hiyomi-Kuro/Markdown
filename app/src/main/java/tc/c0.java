package tc;



import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oc.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 extends d implements f2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f19556d = AtomicIntegerFieldUpdater.newUpdater(c0.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19557c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public c0(long j10, c0 c0Var, int i10) {
        super(c0Var);
        this.f19557c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // tc.d
    public boolean k() {
        return f19556d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f19556d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i10, Throwable th, c9.i iVar);

    public final void t() {
        if (f19556d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f19556d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, Character.MIN_SUPPLEMENTARY_CODE_POINT + i10));
        return true;
    }
}
