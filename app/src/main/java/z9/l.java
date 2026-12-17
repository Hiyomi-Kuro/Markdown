package z9;

import java.util.Set;
import m9.t;
import z8.x0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 z9.l, still in use, count: 1, list:
  (r0v1 z9.l) from 0x0076: FILLED_NEW_ARRAY (r0v1 z9.l), (r1v2 z9.l), (r2v3 z9.l), (r5v2 z9.l), (r7v2 z9.l), (r9v2 z9.l), (r11v2 z9.l) A[WRAPPED] (LINE:119) elemType: z9.l
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum l {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    private static final /* synthetic */ f9.a E = f9.b.a(values());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f24383t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Set f24384u = x0.g(CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.f f24390p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final gb.f f24391q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final y8.o f24392r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final y8.o f24393s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
    }

    private l(String str) {
        gb.f fVarL = gb.f.l(str);
        t.d(fVarL, "identifier(...)");
        this.f24390p = fVarL;
        gb.f fVarL2 = gb.f.l(str + "Array");
        t.d(fVarL2, "identifier(...)");
        this.f24391q = fVarL2;
        y8.s sVar = y8.s.PUBLICATION;
        this.f24392r = y8.p.b(sVar, new j(this));
        this.f24393s = y8.p.b(sVar, new k(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gb.c i(l lVar) {
        return o.B.b(lVar.f24391q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gb.c o(l lVar) {
        return o.B.b(lVar.f24390p);
    }

    public final gb.c j() {
        return (gb.c) this.f24393s.getValue();
    }

    public final gb.f l() {
        return this.f24391q;
    }

    public final gb.c m() {
        return (gb.c) this.f24392r.getValue();
    }

    public final gb.f n() {
        return this.f24390p;
    }
}
