package kc;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f13438a;

    public a(h hVar) {
        m9.t.e(hVar, "sequence");
        this.f13438a = new AtomicReference(hVar);
    }

    @Override // kc.h
    public Iterator iterator() {
        h hVar = (h) this.f13438a.getAndSet(null);
        if (hVar != null) {
            return hVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
