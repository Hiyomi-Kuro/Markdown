package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class f {
    static String a(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strD = d(j10);
        if (z10) {
            strD = String.format(context.getString(p7.h.f16291q), strD);
        }
        if (z11) {
            return String.format(context.getString(p7.h.f16290p), strD);
        }
        return z12 ? String.format(context.getString(p7.h.f16287m), strD) : strD;
    }

    static String b(long j10) {
        return c(j10, Locale.getDefault());
    }

    static String c(long j10, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? y.b(locale).format(new Date(j10)) : y.f(locale).format(new Date(j10));
    }

    static String d(long j10) {
        return i(j10) ? b(j10) : g(j10);
    }

    static String e(Context context, int i10) {
        return y.i().get(1) == i10 ? String.format(context.getString(p7.h.f16288n), Integer.valueOf(i10)) : String.format(context.getString(p7.h.f16289o), Integer.valueOf(i10));
    }

    static String f(long j10) {
        return Build.VERSION.SDK_INT >= 24 ? y.n(Locale.getDefault()).format(new Date(j10)) : DateUtils.formatDateTime(null, j10, 8228);
    }

    static String g(long j10) {
        return h(j10, Locale.getDefault());
    }

    static String h(long j10, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? y.m(locale).format(new Date(j10)) : y.f(locale).format(new Date(j10));
    }

    private static boolean i(long j10) {
        Calendar calendarI = y.i();
        Calendar calendarK = y.k();
        calendarK.setTimeInMillis(j10);
        return calendarI.get(1) == calendarK.get(1);
    }
}
