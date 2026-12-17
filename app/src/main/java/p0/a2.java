package p0;

import android.view.textclassifier.TextClassification;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f15472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextClassification f15474c;

    public /* synthetic */ a2(CharSequence charSequence, long j10, TextClassification textClassification, m9.k kVar) {
        this(charSequence, j10, textClassification);
    }

    public final long a() {
        return this.f15473b;
    }

    public final CharSequence b() {
        return this.f15472a;
    }

    public final TextClassification c() {
        return this.f15474c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a2)) {
            return false;
        }
        a2 a2Var = (a2) obj;
        return m9.t.a(this.f15472a, a2Var.f15472a) && t2.v2.g(this.f15473b, a2Var.f15473b) && m9.t.a(this.f15474c, a2Var.f15474c);
    }

    public int hashCode() {
        return (((this.f15472a.hashCode() * 31) + t2.v2.o(this.f15473b)) * 31) + this.f15474c.hashCode();
    }

    public String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f15472a) + ", selection=" + ((Object) t2.v2.q(this.f15473b)) + ", textClassification=" + this.f15474c + ')';
    }

    private a2(CharSequence charSequence, long j10, TextClassification textClassification) {
        this.f15472a = charSequence;
        this.f15473b = j10;
        this.f15474c = textClassification;
    }
}
