package b7;

import android.view.View;
import android.view.Window;
import f4.g1;
import f4.u0;
import f4.u1;
import java.util.Spliterator;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.app.c f6261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6262c;

    public a(androidx.appcompat.app.c cVar) {
        this.f6261b = cVar;
        this.f6260a = cVar.getWindow().getStatusBarColor();
        this.f6262c = c();
    }

    private boolean b() {
        return (this.f6261b.getWindow().getDecorView().getSystemUiVisibility() & Spliterator.IMMUTABLE) == 1024;
    }

    private String c() {
        return g1.a(this.f6261b.getWindow(), this.f6261b.getWindow().getDecorView()).b() ? "LIGHT" : "DARK";
    }

    public b a() {
        Window window = this.f6261b.getWindow();
        u1 u1VarJ = u0.J(window.getDecorView());
        boolean z10 = u1VarJ != null && u1VarJ.q(u1.m.g());
        b bVar = new b();
        bVar.g(c());
        bVar.f(b());
        bVar.h(z10);
        bVar.e(String.format("#%06X", Integer.valueOf(window.getStatusBarColor() & 16777215)));
        return bVar;
    }

    public void d() {
        g1.a(this.f6261b.getWindow(), this.f6261b.getWindow().getDecorView()).a(u1.m.g());
    }

    public void e(int i10) {
        Window window = this.f6261b.getWindow();
        window.clearFlags(67108864);
        window.addFlags(IntCompanionObject.MIN_VALUE);
        window.setStatusBarColor(i10);
        window.setNavigationBarColor(i10);
        this.f6260a = i10;
    }

    public void f(Boolean bool) {
        View decorView = this.f6261b.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (!bool.booleanValue()) {
            decorView.setSystemUiVisibility(systemUiVisibility & (-1281));
            this.f6261b.getWindow().setStatusBarColor(this.f6260a);
        } else {
            decorView.setSystemUiVisibility(systemUiVisibility | 1280);
            this.f6260a = this.f6261b.getWindow().getStatusBarColor();
            this.f6261b.getWindow().setStatusBarColor(0);
        }
    }

    public void g(String str) {
        Window window = this.f6261b.getWindow();
        View decorView = window.getDecorView();
        if (str.equals("DEFAULT")) {
            str = this.f6262c;
        }
        g1.a(window, decorView).d(!str.equals("DARK"));
    }

    public void h() {
        g1.a(this.f6261b.getWindow(), this.f6261b.getWindow().getDecorView()).e(u1.m.g());
    }
}
