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

public final class j$g extends f.e {
    final __NativeAlias_j_84a516 i;
        j$g(__NativeAlias_j_84a516 owner) {
            this.i = owner;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(j$g gVar, int i10, g.a.C0181a c0181a) {
            gVar.f(i10, c0181a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(j$g gVar, int i10, IntentSender.SendIntentException sendIntentException) {
            gVar.e(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // f.e
        public void i(final int i10, g.a aVar, Object obj, q3.c cVar) {
            Bundle bundleExtra;
            m9.t.e(aVar, "contract");
            __NativeAlias_j_84a516 jVar = this.i;
            final g.a.C0181a c0181aB = aVar.b(jVar, obj);
            if (c0181aB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        j$g.s(j$g.this, i10, c0181aB);
                    }
                });
                return;
            }
            Intent intentA = aVar.a(jVar, obj);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                m9.t.b(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(jVar.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if (m9.t.a("androidx.activity.result.contract.action.REQUEST_PERMISSIONS", intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                q3.b.m(jVar, stringArrayExtra, i10);
                return;
            }
            if (!m9.t.a("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST", intentA.getAction())) {
                q3.b.o(jVar, intentA, i10, bundle);
                return;
            }
            f.__NativeAlias_g_4a0a19 gVar = (f.__NativeAlias_g_4a0a19) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                m9.t.b(gVar);
                q3.b.p(jVar, gVar.d(), i10, gVar.a(), gVar.b(), gVar.c(), 0, bundle);
            } catch (final IntentSender.SendIntentException sendIntentException) {
                new Handler(Looper.getMainLooper()).post(new Runnable() {
                    @Override
                    public final void run() {
                        j$g.t(j$g.this, i10, sendIntentException);
                    }
                });
            }
        }
    }
