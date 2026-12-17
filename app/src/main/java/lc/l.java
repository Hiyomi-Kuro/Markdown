package lc;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f14200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f14201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f14202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f14203d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends z8.d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l f14204e;
        a(l lVar) {
            this.f14204e = lVar;
        }

        @Override // z8.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return m((String) obj);
            }
            return false;
        }

        @Override // z8.b
        public int h() {
            return this.f14204e.e().groupCount() + 1;
        }

        @Override // z8.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return r((String) obj);
            }
            return -1;
        }

        @Override // z8.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return s((String) obj);
            }
            return -1;
        }

        public /* bridge */ boolean m(String str) {
            return super.contains(str);
        }

        @Override // z8.d, java.util.List
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String get(int i10) {
            String strGroup = this.f14204e.e().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int r(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int s(String str) {
            return super.lastIndexOf(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends z8.b implements j {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l f14205f;
        b(l lVar) {
            this.f14205f = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final i s(b bVar, int i10) {
            return bVar.r(i10);
        }

        @Override // z8.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof i) {
                return p((i) obj);
            }
            return false;
        }

        @Override // z8.b
        public int h() {
            return this.f14205f.e().groupCount() + 1;
        }

        @Override // z8.b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return kc.k.H(z8.u.U(z8.u.m(this)), new l9.l() { // from class: lc.m
                @Override // l9.l
                public final Object m(Object obj) {
                    return l.b.s(b.this, ((Integer) obj).intValue());
                }
            }).iterator();
        }

        public /* bridge */ boolean p(i iVar) {
            return super.contains(iVar);
        }

        public i r(int i10) {
            s9.f fVarH = o.h(this.f14205f.e(), i10);
            if (fVarH.u().intValue() < 0) {
                return null;
            }
            String strGroup = this.f14205f.e().group(i10);
            m9.t.d(strGroup, "group(...)");
            return new i(strGroup, fVarH);
        }
    }

    public l(Matcher matcher, CharSequence charSequence) {
        m9.t.e(matcher, "matcher");
        m9.t.e(charSequence, "input");
        this.f14200a = matcher;
        this.f14201b = charSequence;
        this.f14202c = new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult e() {
        return this.f14200a;
    }

    @Override // lc.k
    public /* bridge */ k.b a() {
        return k.a.a(this);
    }

    @Override // lc.k
    public List b() {
        if (this.f14203d == null) {
            this.f14203d = new a(this);
        }
        List list = this.f14203d;
        m9.t.b(list);
        return list;
    }

    @Override // lc.k
    public s9.f c() {
        return o.g(e());
    }

    @Override // lc.k
    public k next() {
        int iEnd = e().end() + (e().end() == e().start() ? 1 : 0);
        if (iEnd > this.f14201b.length()) {
            return null;
        }
        Matcher matcher = this.f14200a.pattern().matcher(this.f14201b);
        m9.t.d(matcher, "matcher(...)");
        return o.e(matcher, iEnd, this.f14201b);
    }
}
