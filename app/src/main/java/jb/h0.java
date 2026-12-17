package jb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum h0 {
    PLAIN { // from class: jb.h0.b
        @Override // jb.h0
        public String f(String str) {
            m9.t.e(str, "string");
            return str;
        }
    },
    HTML { // from class: jb.h0.a
        @Override // jb.h0
        public String f(String str) {
            m9.t.e(str, "string");
            return lc.p.I(lc.p.I(str, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };


    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ f9.a f12980s = f9.b.a(values());

    private h0() {
    }

    /* synthetic */ h0(m9.k kVar) {
        this();
    }

    public abstract String f(String str);
}
