package kc;

import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.p f13467a;

        public a(l9.p pVar) {
            this.f13467a = pVar;
        }

        @Override // kc.h
        public Iterator iterator() {
            return l.a(this.f13467a);
        }
    }

    public static Iterator a(l9.p pVar) {
        m9.t.e(pVar, "block");
        i iVar = new i();
        iVar.j(d9.b.a(pVar, iVar, iVar));
        return iVar;
    }

    public static h b(l9.p pVar) {
        m9.t.e(pVar, "block");
        return new a(pVar);
    }
}
