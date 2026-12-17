package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8223c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c8.d f8226f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f8221a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c8.f f8222b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8224d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference f8225e = new WeakReference(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends c8.f {
        a() {
        }

        @Override // c8.f
        public void a(int i10) {
            i.this.f8224d = true;
            b bVar = (b) i.this.f8225e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // c8.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            i.this.f8224d = true;
            b bVar = (b) i.this.f8225e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f8221a.measureText(charSequence, 0, charSequence.length());
    }

    public c8.d d() {
        return this.f8226f;
    }

    public TextPaint e() {
        return this.f8221a;
    }

    public float f(String str) {
        if (!this.f8224d) {
            return this.f8223c;
        }
        float fC = c(str);
        this.f8223c = fC;
        this.f8224d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f8225e = new WeakReference(bVar);
    }

    public void h(c8.d dVar, Context context) {
        if (this.f8226f != dVar) {
            this.f8226f = dVar;
            if (dVar != null) {
                dVar.o(context, this.f8221a, this.f8222b);
                b bVar = (b) this.f8225e.get();
                if (bVar != null) {
                    this.f8221a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f8221a, this.f8222b);
                this.f8224d = true;
            }
            b bVar2 = (b) this.f8225e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z10) {
        this.f8224d = z10;
    }

    public void j(Context context) {
        this.f8226f.n(context, this.f8221a, this.f8222b);
    }
}
