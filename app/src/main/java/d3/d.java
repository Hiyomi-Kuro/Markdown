package d3;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import b3.j;
import q1.k;
import r1.s3;
import x0.a5;
import x0.g2;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s3 f9185p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f9186q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g2 f9187r = x0.a5.f(k.c(k.f16627b.a()), x0.a5.n());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final n5 f9188s = a5.c(new l9.a() { // from class: d3.c
        @Override // l9.a
        public final Object b() {
            return d.d(d.this);
        }
    });

    public d(s3 s3Var, float f10) {
        this.f9185p = s3Var;
        this.f9186q = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shader d(d dVar) {
        if (dVar.b() == 9205357640488583168L || k.k(dVar.b())) {
            return null;
        }
        return dVar.f9185p.b(dVar.b());
    }

    public final long b() {
        return ((k) this.f9187r.getValue()).m();
    }

    public final void c(long j10) {
        this.f9187r.setValue(k.c(j10));
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        j.a(textPaint, this.f9186q);
        textPaint.setShader((Shader) this.f9188s.getValue());
    }
}
