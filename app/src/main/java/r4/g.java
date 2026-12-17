package r4;

import androidx.datastore.preferences.protobuf.l0;
import androidx.datastore.preferences.protobuf.s0;
import androidx.datastore.preferences.protobuf.t;
import androidx.datastore.preferences.protobuf.u;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends t implements l0 {
    private static final g DEFAULT_INSTANCE;
    private static volatile s0 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private u.b strings_ = t.t();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends t.a implements l0 {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a r(Iterable iterable) {
            m();
            ((g) this.f4160q).Q(iterable);
            return this;
        }

        private a() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        t.L(g.class, gVar);
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(Iterable iterable) {
        R();
        androidx.datastore.preferences.protobuf.a.f(iterable, this.strings_);
    }

    private void R() {
        u.b bVar = this.strings_;
        if (bVar.f()) {
            return;
        }
        this.strings_ = t.F(bVar);
    }

    public static g S() {
        return DEFAULT_INSTANCE;
    }

    public static a U() {
        return (a) DEFAULT_INSTANCE.p();
    }

    public List T() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.t
    protected final Object s(t.d dVar, Object obj, Object obj2) {
        s0 bVar;
        e eVar = null;
        switch (e.f17282a[dVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new a(eVar);
            case 3:
                return t.H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                s0 s0Var = PARSER;
                if (s0Var != null) {
                    return s0Var;
                }
                synchronized (g.class) {
                    bVar = PARSER;
                    if (bVar == null) { bVar = new t.b(DEFAULT_INSTANCE); PARSER = bVar; }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
