package c2;

import j2.k;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import l9.l;
import m9.o0;
import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f7004q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o0 o0Var) {
            super(1);
            this.f7004q = o0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean a(__NativeAlias_n2_bf2635 n2Var) {
            boolean z10;
            if (n2Var.B().I1()) {
                this.f7004q.f14422p = n2Var;
                z10 = false;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }

        @Override // l9.l
        public Object m(Object obj) {
            return a((__NativeAlias_n2_bf2635) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_n2_bf2635 b(__NativeAlias_n2_bf2635 n2Var) {
        o0 o0Var = new o0();
        o2.d(n2Var, new a(o0Var));
        return (__NativeAlias_n2_bf2635) o0Var.f14422p;
    }

    public static final k c(b bVar, c cVar) {
        return new d(bVar, cVar);
    }
}
