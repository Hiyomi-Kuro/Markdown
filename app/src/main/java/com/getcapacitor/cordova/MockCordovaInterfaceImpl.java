package com.getcapacitor.cordova;

import android.util.Pair;
import androidx.appcompat.app.c;
import java.util.concurrent.Executors;
import org.apache.cordova.CordovaInterfaceImpl;
import org.apache.cordova.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class MockCordovaInterfaceImpl extends CordovaInterfaceImpl {
    public MockCordovaInterfaceImpl(c cVar) {
        super(cVar, Executors.newCachedThreadPool());
    }

    public b getActivityResultCallback() {
        return this.f15087f;
    }

    public boolean handlePermissionResult(int i10, String[] strArr, int[] iArr) throws org.json.JSONException {
        Pair pairA = this.f15086e.a(i10);
        if (pairA == null) {
            return false;
        }
        ((b) pairA.first).onRequestPermissionResult(((Integer) pairA.second).intValue(), strArr, iArr);
        return true;
    }
}
