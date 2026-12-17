package r9;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends q9.a {
    @Override // q9.a
    public Random c() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        t.d(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
