package u2;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f20176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f20178d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f20179e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BoringLayout.Metrics f20180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f20182h;

    public q0(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f20175a = charSequence;
        this.f20176b = textPaint;
        this.f20177c = i10;
    }

    private final float b() {
        BoringLayout.Metrics metricsE = e();
        float fCeil = metricsE != null ? metricsE.width : -1;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(h(this, 0, 0, 3, null));
        }
        return r0.d(fCeil, this.f20175a, this.f20176b) ? fCeil + 0.5f : fCeil;
    }

    private final float c() {
        BreakIterator lineInstance = BreakIterator.getLineInstance(this.f20176b.getTextLocale());
        CharSequence charSequence = this.f20175a;
        lineInstance.setText(new k0(charSequence, 0, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new Comparator() { // from class: u2.p0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return q0.d((y8.v) obj, (y8.v) obj2);
            }
        });
        int next = lineInstance.next();
        int i10 = 0;
        while (next != -1) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new y8.v(Integer.valueOf(i10), Integer.valueOf(next)));
            } else {
                y8.v vVar = (y8.v) priorityQueue.peek();
                if (vVar != null && ((Number) vVar.d()).intValue() - ((Number) vVar.c()).intValue() < next - i10) {
                    priorityQueue.poll();
                    priorityQueue.add(new y8.v(Integer.valueOf(i10), Integer.valueOf(next)));
                }
            }
            int i11 = next;
            next = lineInstance.next();
            i10 = i11;
        }
        if (priorityQueue.isEmpty()) {
            return 0.0f;
        }
        Iterator it = priorityQueue.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        y8.v vVar2 = (y8.v) it.next();
        float fG = g(((Number) vVar2.a()).intValue(), ((Number) vVar2.b()).intValue());
        while (it.hasNext()) {
            y8.v vVar3 = (y8.v) it.next();
            fG = Math.max(fG, g(((Number) vVar3.a()).intValue(), ((Number) vVar3.b()).intValue()));
        }
        return fG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(y8.v vVar, y8.v vVar2) {
        return (((Number) vVar.d()).intValue() - ((Number) vVar.c()).intValue()) - (((Number) vVar2.d()).intValue() - ((Number) vVar2.c()).intValue());
    }

    private final CharSequence f() {
        CharSequence charSequence = this.f20182h;
        if (charSequence != null) {
            m9.t.b(charSequence);
            return charSequence;
        }
        if (!r0.a()) {
            return this.f20175a;
        }
        CharSequence charSequenceE = r0.e(this.f20175a);
        this.f20182h = charSequenceE;
        return charSequenceE;
    }

    private final float g(int i10, int i11) {
        return Layout.getDesiredWidth(f(), i10, i11, this.f20176b);
    }

    static /* synthetic */ float h(q0 q0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = q0Var.f().length();
        }
        return q0Var.g(i10, i11);
    }

    public final BoringLayout.Metrics e() {
        if (!this.f20181g) {
            this.f20180f = k.f20151a.c(this.f20175a, this.f20176b, d2.k(this.f20177c));
            this.f20181g = true;
        }
        return this.f20180f;
    }

    public final float i() {
        if (!Float.isNaN(this.f20178d)) {
            return this.f20178d;
        }
        float fB = b();
        this.f20178d = fB;
        return fB;
    }

    public final float j() {
        if (!Float.isNaN(this.f20179e)) {
            return this.f20179e;
        }
        float fC = c();
        this.f20179e = fC;
        return fC;
    }
}
