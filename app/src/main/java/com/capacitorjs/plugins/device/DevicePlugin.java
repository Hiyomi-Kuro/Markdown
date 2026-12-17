package com.capacitorjs.plugins.device;

import android.os.Build;
import com.getcapacitor.a1;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import d7.b;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@b(name = "Device")
public class DevicePlugin extends u0 {
    private a implementation;

    @a1
    public void getBatteryInfo(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("batteryLevel", this.implementation.a());
        j0Var.put("isCharging", this.implementation.l());
        v0Var.x(j0Var);
    }

    @a1
    public void getId(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.j("identifier", this.implementation.i());
        v0Var.x(j0Var);
    }

    @a1
    public void getInfo(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("memUsed", this.implementation.d());
        j0Var.put("diskFree", this.implementation.b());
        j0Var.put("diskTotal", this.implementation.c());
        j0Var.put("realDiskFree", this.implementation.g());
        j0Var.put("realDiskTotal", this.implementation.h());
        j0Var.j("model", Build.MODEL);
        j0Var.j("operatingSystem", "android");
        j0Var.j("osVersion", Build.VERSION.RELEASE);
        j0Var.put("androidSDKVersion", Build.VERSION.SDK_INT);
        j0Var.j("platform", this.implementation.f());
        j0Var.j("manufacturer", Build.MANUFACTURER);
        j0Var.put("isVirtual", this.implementation.m());
        j0Var.j("name", this.implementation.e());
        j0Var.j("webViewVersion", this.implementation.j());
        v0Var.x(j0Var);
    }

    @a1
    public void getLanguageCode(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.j("value", Locale.getDefault().getLanguage());
        v0Var.x(j0Var);
    }

    @a1
    public void getLanguageTag(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.j("value", Locale.getDefault().toLanguageTag());
        v0Var.x(j0Var);
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.implementation = new a(getContext());
    }
}
