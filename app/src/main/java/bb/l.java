package bb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum l implements ib.j.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static ib.j.b f6590u = new ib.j.b() { // from class: bb.l.a
        @Override // ib.j.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l a(int i10) {
            return l.a(i10);
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f6592p;

    l(int i10, int i11) {
        this.f6592p = i11;
    }

    public static l a(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // ib.j.a
    public final int b() {
        return this.f6592p;
    }
}
