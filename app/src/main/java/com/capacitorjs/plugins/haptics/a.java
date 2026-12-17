package com.capacitorjs.plugins.haptics;

import a7.d;
import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import z6.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7451a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Vibrator f7452b;

    a(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.f7452b = c.a(context.getSystemService("vibrator_manager")).getDefaultVibrator();
        } else {
            this.f7452b = a(context);
        }
    }

    private Vibrator a(Context context) {
        return (Vibrator) context.getSystemService("vibrator");
    }

    private void g(int i10) {
        this.f7452b.vibrate(i10);
    }

    private void h(long[] jArr, int i10) {
        this.f7452b.vibrate(jArr, i10);
    }

    public void b(d dVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29) {
            if (i10 >= 26) {
                this.f7452b.vibrate(VibrationEffect.createWaveform(dVar.a(), dVar.f(), -1));
                return;
            } else {
                h(dVar.g(), -1);
                return;
            }
        }
        if (dVar == a7.a.HEAVY) {
            this.f7452b.vibrate(VibrationEffect.createPredefined(5));
        } else if (dVar == a7.a.MEDIUM) {
            this.f7452b.vibrate(VibrationEffect.createPredefined(0));
        } else {
            this.f7452b.vibrate(VibrationEffect.createPredefined(2));
        }
    }

    public void c() {
        if (this.f7451a) {
            b(new a7.c());
        }
    }

    public void d() {
        this.f7451a = false;
    }

    public void e() {
        this.f7451a = true;
    }

    public void f(int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f7452b.vibrate(VibrationEffect.createOneShot(i10, -1));
        } else {
            g(i10);
        }
    }
}
