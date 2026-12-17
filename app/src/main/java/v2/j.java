package v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f20803b;

    public j(CharSequence charSequence, i iVar) {
        this.f20802a = charSequence;
        this.f20803b = iVar;
    }

    @Override // v2.f
    public int a(int i10) {
        do {
            i10 = this.f20803b.p(i10);
            if (i10 == -1 || i10 == this.f20802a.length()) {
                return -1;
            }
        } while (Character.isWhitespace(this.f20802a.charAt(i10)));
        return i10;
    }

    @Override // v2.f
    public int b(int i10) {
        do {
            i10 = this.f20803b.q(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(this.f20802a.charAt(i10 - 1)));
        return i10;
    }

    @Override // v2.f
    public int c(int i10) {
        do {
            i10 = this.f20803b.q(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.f20802a.charAt(i10)));
        return i10;
    }

    @Override // v2.f
    public int d(int i10) {
        do {
            i10 = this.f20803b.p(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.f20802a.charAt(i10 - 1)));
        return i10;
    }
}
