package org.apache.cordova;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileNotFoundException;
import org.json.JSONArray;
import xd.h;
import xd.k;
import xd.l;
import xd.m;
import xd.n;
import xd.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected l f15162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15163b;
    public h cordova;
    public m webView;

    public boolean execute(String str, String str2, a aVar) throws org.json.JSONException {
        return execute(str, new JSONArray(str2), aVar);
    }

    public k getPathHandler() {
        return null;
    }

    public String getServiceName() {
        return this.f15163b;
    }

    public c.a handleOpenForRead(Uri uri) throws FileNotFoundException {
        throw new FileNotFoundException("Plugin can't handle uri: " + uri);
    }

    public boolean hasPermisssion() {
        return true;
    }

    public void initialize(h hVar, m mVar) {
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDestroy() {
    }

    public Object onMessage(String str, Object obj) {
        return null;
    }

    public void onNewIntent(Intent intent) {
    }

    public boolean onOverrideUrlLoading(String str) {
        return false;
    }

    public void onPause(boolean z10) {
    }

    public boolean onReceivedClientCertRequest(m mVar, n nVar) {
        return false;
    }

    public boolean onReceivedHttpAuthRequest(m mVar, p pVar, String str, String str2) {
        return false;
    }

    @Deprecated
    public void onRequestPermissionResult(int i10, String[] strArr, int[] iArr) {
    }

    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }

    public void onReset() {
    }

    public void onRestoreStateForActivityResult(Bundle bundle, a aVar) {
    }

    public void onResume(boolean z10) {
    }

    public Bundle onSaveInstanceState() {
        return null;
    }

    public void onStart() {
    }

    public void onStop() {
    }

    protected void pluginInitialize() {
    }

    public final void privateInitialize(String str, h hVar, m mVar, l lVar) {
        this.f15163b = str;
        this.cordova = hVar;
        this.webView = mVar;
        this.f15162a = lVar;
        initialize(hVar, mVar);
        pluginInitialize();
    }

    public Uri remapUri(Uri uri) {
        return null;
    }

    public void requestPermissions(int i10) {
    }

    public Boolean shouldAllowBridgeAccess(String str) {
        return shouldAllowNavigation(str);
    }

    public Boolean shouldAllowNavigation(String str) {
        return null;
    }

    public Boolean shouldAllowRequest(String str) {
        return null;
    }

    public Boolean shouldOpenExternalUrl(String str) {
        return null;
    }

    public boolean execute(String str, JSONArray jSONArray, a aVar) {
        return execute(str, new xd.e(jSONArray), aVar);
    }

    public boolean execute(String str, xd.e eVar, a aVar) {
        return false;
    }
}
