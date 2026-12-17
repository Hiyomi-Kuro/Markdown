package g0;

import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f10627d;

    public d(Object obj, String str, int i10, l lVar) {
        super(obj);
        this.f10625b = str;
        this.f10626c = i10;
        this.f10627d = lVar;
    }

    public final String b() {
        return this.f10625b;
    }

    public final int c() {
        return this.f10626c;
    }

    public final l d() {
        return this.f10627d;
    }

    public String toString() {
        return "TextContextMenuItem(key=" + a() + ", label=\"" + this.f10625b + "\", leadingIcon=" + this.f10626c + ')';
    }
}
