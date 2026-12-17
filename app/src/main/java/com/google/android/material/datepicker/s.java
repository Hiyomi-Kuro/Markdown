package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f8135c = new s(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f8136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeZone f8137b;

    private s(Long l10, TimeZone timeZone) {
        this.f8136a = l10;
        this.f8137b = timeZone;
    }

    static s c() {
        return f8135c;
    }

    Calendar a() {
        return b(this.f8137b);
    }

    Calendar b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f8136a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
