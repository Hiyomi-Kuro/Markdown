package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.util.Collections;
import java.util.List;
import k6.k;
import s6.p;
import t6.o;
import t6.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d implements o6.c, l6.b, s.b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f5871y = k.f("DelayMetCommandHandler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f5872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f5873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f5874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final e f5875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final o6.d f5876t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private PowerManager.WakeLock f5879w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f5880x = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5878v = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f5877u = new Object();

    d(Context context, int i10, String str, e eVar) {
        this.f5872p = context;
        this.f5873q = i10;
        this.f5875s = eVar;
        this.f5874r = str;
        this.f5876t = new o6.d(context, eVar.f(), this);
    }

    private void d() {
        synchronized (this.f5877u) {
            try {
                this.f5876t.e();
                this.f5875s.h().c(this.f5874r);
                PowerManager.WakeLock wakeLock = this.f5879w;
                if (wakeLock != null && wakeLock.isHeld()) {
                    k.c().a(f5871y, String.format("Releasing wakelock %s for WorkSpec %s", this.f5879w, this.f5874r), new Throwable[0]);
                    this.f5879w.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void g() {
        synchronized (this.f5877u) {
            try {
                if (this.f5878v < 2) {
                    this.f5878v = 2;
                    k kVarC = k.c();
                    String str = f5871y;
                    kVarC.a(str, String.format("Stopping work for WorkSpec %s", this.f5874r), new Throwable[0]);
                    Intent intentG = b.g(this.f5872p, this.f5874r);
                    e eVar = this.f5875s;
                    eVar.k(new e.b(eVar, intentG, this.f5873q));
                    if (this.f5875s.e().g(this.f5874r)) {
                        k.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f5874r), new Throwable[0]);
                        Intent intentF = b.f(this.f5872p, this.f5874r);
                        e eVar2 = this.f5875s;
                        eVar2.k(new e.b(eVar2, intentF, this.f5873q));
                    } else {
                        k.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f5874r), new Throwable[0]);
                    }
                } else {
                    k.c().a(f5871y, String.format("Already stopped work for %s", this.f5874r), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // t6.s.b
    public void a(String str) {
        k.c().a(f5871y, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // o6.c
    public void b(List list) {
        g();
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        k.c().a(f5871y, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        d();
        if (z10) {
            Intent intentF = b.f(this.f5872p, this.f5874r);
            e eVar = this.f5875s;
            eVar.k(new e.b(eVar, intentF, this.f5873q));
        }
        if (this.f5880x) {
            Intent intentA = b.a(this.f5872p);
            e eVar2 = this.f5875s;
            eVar2.k(new e.b(eVar2, intentA, this.f5873q));
        }
    }

    @Override // o6.c
    public void e(List list) {
        if (list.contains(this.f5874r)) {
            synchronized (this.f5877u) {
                try {
                    if (this.f5878v == 0) {
                        this.f5878v = 1;
                        k.c().a(f5871y, String.format("onAllConstraintsMet for %s", this.f5874r), new Throwable[0]);
                        if (this.f5875s.e().j(this.f5874r)) {
                            this.f5875s.h().b(this.f5874r, 600000L, this);
                        } else {
                            d();
                        }
                    } else {
                        k.c().a(f5871y, String.format("Already started work for %s", this.f5874r), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void f() {
        this.f5879w = o.b(this.f5872p, String.format("%s (%s)", this.f5874r, Integer.valueOf(this.f5873q)));
        k kVarC = k.c();
        String str = f5871y;
        kVarC.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f5879w, this.f5874r), new Throwable[0]);
        this.f5879w.acquire();
        p pVarN = this.f5875s.g().q().B().n(this.f5874r);
        if (pVarN == null) {
            g();
            return;
        }
        boolean zB = pVarN.b();
        this.f5880x = zB;
        if (zB) {
            this.f5876t.d(Collections.singletonList(pVarN));
        } else {
            k.c().a(str, String.format("No constraints for %s", this.f5874r), new Throwable[0]);
            e(Collections.singletonList(this.f5874r));
        }
    }
}
