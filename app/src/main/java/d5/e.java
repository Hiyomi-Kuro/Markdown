package d5;

import androidx.glance.appwidget.protobuf.k0;
import androidx.glance.appwidget.protobuf.r0;
import androidx.glance.appwidget.protobuf.t;
import androidx.glance.appwidget.protobuf.u;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends t implements k0 {
    private static final e DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile r0 PARSER;
    private u.d layout_ = t.t();
    private int nextIndex_;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends t.a implements k0 {
        /* synthetic */ a(d5.a aVar) {
            this();
        }

        public a s(f.a aVar) {
            m();
            ((e) this.f4876q).T((f) aVar.j());
            return this;
        }

        public a t() {
            m();
            ((e) this.f4876q).U();
            return this;
        }

        public int u() {
            return ((e) this.f4876q).Y();
        }

        public a v(int i10) {
            m();
            ((e) this.f4876q).a0(i10);
            return this;
        }

        private a() {
            super(e.DEFAULT_INSTANCE);
        }
    }

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        t.L(e.class, eVar);
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(f fVar) {
        fVar.getClass();
        V();
        this.layout_.add(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        this.layout_ = t.t();
    }

    private void V() {
        u.d dVar = this.layout_;
        if (dVar.f()) {
            return;
        }
        this.layout_ = t.F(dVar);
    }

    public static e W() {
        return DEFAULT_INSTANCE;
    }

    public static e Z(InputStream inputStream) throws androidx.glance.appwidget.protobuf.v {
        return (e) t.J(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i10) {
        this.nextIndex_ = i10;
    }

    public List X() {
        return this.layout_;
    }

    public int Y() {
        return this.nextIndex_;
    }

    @Override // androidx.glance.appwidget.protobuf.t
    protected final Object s(t.d dVar, Object obj, Object obj2) {
        r0 bVar;
        d5.a aVar = null;
        switch (d5.a.f9227a[dVar.ordinal()]) {
            case 1:
                return new e();
            case 2:
                return new a(aVar);
            case 3:
                return t.H(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004", new Object[]{"layout_", f.class, "nextIndex_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                r0 r0Var = PARSER;
                if (r0Var != null) {
                    return r0Var;
                }
                synchronized (e.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new t.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                        return bVar;
                }
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
