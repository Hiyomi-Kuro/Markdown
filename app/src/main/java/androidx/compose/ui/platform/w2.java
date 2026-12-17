package androidx.compose.ui.platform;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import y2.a0;
import y2.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j3 f3155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f3156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f3157c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z0.c f3158d = new z0.c(new j2.__NativeAlias_q2_bf2635[16], 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3159e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {
        final /* synthetic */ w2 q;

        a(w2 w2Var) {
            super(1);
            this.q = w2Var;
        }

        public final void a(a0 a0Var) {
            a0Var.a();
            z0.c cVar = this.q.f3158d;
            Object[] objArr = cVar.f24249p;
            int iN = cVar.n();
            int i10 = 0;
            while (true) {
                if (i10 >= iN) {
                    i10 = -1;
                    break;
                } else if (m9.t.a((j2.__NativeAlias_q2_bf2635) objArr[i10], a0Var)) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                this.q.f3158d.t(i10);
            }
            if (this.q.f3158d.n() == 0) {
                this.q.f3156b.b();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((a0) obj);
            return y8.n0.f23721a;
        }
    }

    public w2(j3 j3Var, l9.a aVar) {
        this.f3155a = j3Var;
        this.f3156b = aVar;
    }

    public final InputConnection c(EditorInfo editorInfo) {
        synchronized (this.f3157c) {
            if (this.f3159e) {
                return null;
            }
            a0 a0VarA = l0.a(this.f3155a.a(editorInfo), new a(this));
            this.f3158d.b(new j2.__NativeAlias_q2_bf2635(a0VarA));
            return a0VarA;
        }
    }

    public final void d() {
        synchronized (this.f3157c) {
            try {
                this.f3159e = true;
                z0.c cVar = this.f3158d;
                Object[] objArr = cVar.f24249p;
                int iN = cVar.n();
                for (int i10 = 0; i10 < iN; i10++) {
                    a0 a0Var = (a0) ((j2.__NativeAlias_q2_bf2635) objArr[i10]).get();
                    if (a0Var != null) {
                        a0Var.a();
                    }
                }
                this.f3158d.k();
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        return !this.f3159e;
    }
}
