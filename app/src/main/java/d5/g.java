package d5;

import androidx.glance.appwidget.protobuf.k0;
import androidx.glance.appwidget.protobuf.r0;
import androidx.glance.appwidget.protobuf.t;
import androidx.glance.appwidget.protobuf.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends t implements k0 {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final g DEFAULT_INSTANCE;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile r0 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private u.d children_ = t.t();
    private boolean hasAction_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends t.a implements k0 {
        /* synthetic */ a(d5.a aVar) {
            this();
        }

        public a A(h hVar) {
            m();
            ((g) this.f4876q).m0(hVar);
            return this;
        }

        public a B(j jVar) {
            m();
            ((g) this.f4876q).n0(jVar);
            return this;
        }

        public a C(d5.c cVar) {
            m();
            ((g) this.f4876q).o0(cVar);
            return this;
        }

        public a s(Iterable iterable) {
            m();
            ((g) this.f4876q).b0(iterable);
            return this;
        }

        public a t(boolean z10) {
            m();
            ((g) this.f4876q).f0(z10);
            return this;
        }

        public a u(boolean z10) {
            m();
            ((g) this.f4876q).g0(z10);
            return this;
        }

        public a v(boolean z10) {
            m();
            ((g) this.f4876q).h0(z10);
            return this;
        }

        public a w(d5.c cVar) {
            m();
            ((g) this.f4876q).i0(cVar);
            return this;
        }

        public a x(d5.d dVar) {
            m();
            ((g) this.f4876q).j0(dVar);
            return this;
        }

        public a y(i iVar) {
            m();
            ((g) this.f4876q).k0(iVar);
            return this;
        }

        public a z(d5.b bVar) {
            m();
            ((g) this.f4876q).l0(bVar);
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
    public void b0(Iterable iterable) {
        c0();
        androidx.glance.appwidget.protobuf.a.f(iterable, this.children_);
    }

    private void c0() {
        u.d dVar = this.children_;
        if (dVar.f()) {
            return;
        }
        this.children_ = t.F(dVar);
    }

    public static g d0() {
        return DEFAULT_INSTANCE;
    }

    public static a e0() {
        return (a) DEFAULT_INSTANCE.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(boolean z10) {
        this.hasAction_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(boolean z10) {
        this.hasImageColorFilter_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(boolean z10) {
        this.hasImageDescription_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(d5.c cVar) {
        this.height_ = cVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(d5.d dVar) {
        this.horizontalAlignment_ = dVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(i iVar) {
        this.identity_ = iVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(d5.b bVar) {
        this.imageScale_ = bVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(h hVar) {
        this.type_ = hVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(j jVar) {
        this.verticalAlignment_ = jVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(d5.c cVar) {
        this.width_ = cVar.b();
    }

    @Override // androidx.glance.appwidget.protobuf.t
    protected final Object s(t.d dVar, Object obj, Object obj2) {
        r0 bVar;
        d5.a aVar = null;
        switch (d5.a.f9227a[dVar.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new a(aVar);
            case 3:
                return t.H(DEFAULT_INSTANCE, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001b\b\f\t\u0007\n\u0007\u000b\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", g.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                r0 r0Var = PARSER;
                if (r0Var != null) {
                    return r0Var;
                }
                synchronized (g.class) {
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
