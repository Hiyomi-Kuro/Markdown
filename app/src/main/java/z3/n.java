package z3;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f24294a;

    n(Object obj) {
        this.f24294a = m.a(obj);
    }

    @Override // z3.i
    public String a() {
        return this.f24294a.toLanguageTags();
    }

    @Override // z3.i
    public Object b() {
        return this.f24294a;
    }

    public boolean equals(Object obj) {
        return this.f24294a.equals(((i) obj).b());
    }

    @Override // z3.i
    public Locale get(int i10) {
        return this.f24294a.get(i10);
    }

    public int hashCode() {
        return this.f24294a.hashCode();
    }

    @Override // z3.i
    public boolean isEmpty() {
        return this.f24294a.isEmpty();
    }

    @Override // z3.i
    public int size() {
        return this.f24294a.size();
    }

    public String toString() {
        return this.f24294a.toString();
    }
}
