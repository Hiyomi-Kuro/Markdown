package com.capacitor.rateApp;

import com.getcapacitor.a1;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import w6.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "RateApp")
public class CapacitorRateAppPlugin extends u0 {
    private a implementation = new a();

    @a1
    public void requestReview(v0 v0Var) {
        this.implementation.a(v0Var, getActivity());
        v0Var.w();
    }
}
