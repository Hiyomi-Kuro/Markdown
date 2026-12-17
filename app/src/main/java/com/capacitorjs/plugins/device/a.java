package com.capacitorjs.plugins.device;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7437a;

    a(Context context) {
        this.f7437a = context;
    }

    private PackageInfo k() throws PackageManager.NameNotFoundException {
        return this.f7437a.getPackageManager().getPackageInfo(Build.VERSION.SDK_INT >= 24 ? "com.android.chrome" : "com.google.android.webview", 0);
    }

    public float a() {
        int intExtra;
        Intent intentRegisterReceiver = this.f7437a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int i10 = -1;
        if (intentRegisterReceiver != null) {
            int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
            intExtra = intentRegisterReceiver.getIntExtra("scale", -1);
            i10 = intExtra2;
        } else {
            intExtra = -1;
        }
        return i10 / intExtra;
    }

    public long b() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public long c() {
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    public long d() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    public String e() {
        if (Build.VERSION.SDK_INT >= 25) {
            return Settings.Global.getString(this.f7437a.getContentResolver(), "device_name");
        }
        return null;
    }

    public String f() {
        return "android";
    }

    public long g() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public long h() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    public String i() {
        return Settings.Secure.getString(this.f7437a.getContentResolver(), "android_id");
    }

    public String j() {
        PackageInfo packageInfoK;
        if (Build.VERSION.SDK_INT >= 26) {
            packageInfoK = WebView.getCurrentWebViewPackage();
        } else {
            try {
                packageInfoK = k();
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
                packageInfoK = null;
            }
        }
        return packageInfoK != null ? packageInfoK.versionName : Build.VERSION.RELEASE;
    }

    public boolean l() {
        Intent intentRegisterReceiver = this.f7437a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public boolean m() {
        return Build.FINGERPRINT.contains("generic") || Build.PRODUCT.contains("sdk");
    }
}
