package fc;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10528r = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object[] f10529p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10530q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends z8.c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ d s;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f10531r = -1;

        b(d dVar) {
            this.s = dVar;
        }

        @Override // z8.c
        protected void c() {
            do {
                int i10 = this.f10531r + 1;
                this.f10531r = i10;
                if (i10 >= this.s.f10529p.length) {
                    break;
                }
            } while (this.s.f10529p[this.f10531r] == null);
            if (this.f10531r >= this.s.f10529p.length) {
                d();
                return;
            }
            Object obj = this.s.f10529p[this.f10531r];
            m9.t.c(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            e(obj);
        }
    }

    private d(Object[] objArr, int i10) {
        super(null);
        this.f10529p = objArr;
        this.f10530q = i10;
    }

    private final void m(int i10) {
        Object[] objArr = this.f10529p;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.f10529p, length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        this.f10529p = objArrCopyOf;
    }

    @Override // fc.c
    public int e() {
        return this.f10530q;
    }

    @Override // fc.c
    public Object get(int i10) {
        return z8.n.X(this.f10529p, i10);
    }

    @Override // fc.c
    public void h(int i10, Object obj) {
        m9.t.e(obj, "value");
        m(i10);
        if (this.f10529p[i10] == null) {
            this.f10530q = e() + 1;
        }
        this.f10529p[i10] = obj;
    }

    @Override // fc.c, java.lang.Iterable
    public Iterator iterator() {
        return new b(this);
    }

    public d() {
        this(new Object[20], 0);
    }
}
