package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.g0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l<S> extends q {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f8110t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private com.google.android.material.datepicker.a f8111u0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends p {
        a() {
        }
    }

    static com.google.android.material.datepicker.l E1(d dVar, int i10, com.google.android.material.datepicker.a aVar) {
        com.google.android.material.datepicker.l lVar = new com.google.android.material.datepicker.l();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        lVar.v1(bundle);
        return lVar;
    }

    @Override // androidx.fragment.app.i
    public void I0(Bundle bundle) {
        super.I0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f8110t0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f8111u0);
    }

    @Override // androidx.fragment.app.i
    public void m0(Bundle bundle) {
        super.m0(bundle);
        if (bundle == null) {
            bundle = p();
        }
        this.f8110t0 = bundle.getInt("THEME_RES_ID_KEY");
        g0.a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f8111u0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.i
    public View q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(s(), this.f8110t0));
        new a();
        throw null;
    }
}
