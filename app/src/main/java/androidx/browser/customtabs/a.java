package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f1999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f2000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f2001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f2002d;

    /* JADX INFO: renamed from: androidx.browser.customtabs.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0024a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f2003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f2004b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f2005c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f2006d;

        public a a() {
            return new a(this.f2003a, this.f2004b, this.f2005c, this.f2006d);
        }

        public C0024a b(int i10) {
            this.f2003a = Integer.valueOf(i10 | (-16777216));
            return this;
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f1999a = num;
        this.f2000b = num2;
        this.f2001c = num3;
        this.f2002d = num4;
    }

    Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f1999a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f2000b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f2001c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f2002d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
