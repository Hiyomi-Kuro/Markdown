package c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

final class j$f implements j$e, ViewTreeObserver.OnDrawListener, Runnable {
    final __NativeAlias_j_84a516 s;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long f6873p = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Runnable f6874q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f6875r;

        public j$f(__NativeAlias_j_84a516 owner) {
            this.s = owner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(j$f fVar) {
            Runnable runnable = fVar.f6874q;
            if (runnable != null) {
                m9.t.b(runnable);
                runnable.run();
                fVar.f6874q = null;
            }
        }

        @Override // c.j$e
        public void E(View view) {
            m9.t.e(view, "view");
            if (this.f6875r) {
                return;
            }
            this.f6875r = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            m9.t.e(runnable, "runnable");
            this.f6874q = runnable;
            View decorView = this.s.getWindow().getDecorView();
            m9.t.d(decorView, "window.decorView");
            if (!this.f6875r) {
                decorView.postOnAnimation(new Runnable() { // from class: c.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        j$f.b(j$f.this);
                    }
                });
            } else if (m9.t.a(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // c.j$e
        public void g() {
            this.s.getWindow().getDecorView().removeCallbacks(this);
            this.s.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f6874q;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f6873p) {
                    this.f6875r = false;
                    this.s.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f6874q = null;
            if (this.s.U().c()) {
                this.f6875r = false;
                this.s.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.s.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }
