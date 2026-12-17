package ib;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface p { // ABI lowering: restore ib/q on the emitted p interface.

    // Keep q's d() source contract available while q inheritance is lowered.
    boolean d();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    // ABI lowering: restore ib/q on p$a after source compilation; do not ship raw.
    public interface a extends Cloneable {
        p build();

        a h(e eVar, g gVar) throws IOException;
    }

    int b();

    a c();

    a f();

    void g(f fVar) throws IOException;
}
