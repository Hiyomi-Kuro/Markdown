package com.getcapacitor;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.MimeTypeMap;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.c f7558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.c f7559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f7560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f7561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f7562e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        void a(f.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface b {
        void a(Boolean bool);
    }

    public a0(h hVar) {
        this.f7562e = hVar;
        this.f7558a = hVar.l0(new g.b(), new m(this));
        this.f7559b = hVar.l0(new g.c(), new n(this));
    }

    private boolean A(final ValueCallback valueCallback) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(this.f7562e.l().getPackageManager()) == null) {
            return false;
        }
        try {
            final Uri uriR = r();
            intent.putExtra("output", uriR);
            this.f7561d = new a() { // from class: com.getcapacitor.p
                @Override // com.getcapacitor.a0.a
                public final void a(f.a aVar) {
                    valueCallback.onReceiveValue(aVar.b() == -1 ? new Uri[]{uriR} : null);
                }
            };
            this.f7559b.a(intent);
            return true;
        } catch (Exception e10) {
            l0.c("Unable to create temporary media capture file: " + e10.getMessage());
            return false;
        }
    }

    private void B(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams, boolean z10) {
        if ((z10 && (Build.VERSION.SDK_INT >= 24)) ? C(valueCallback) : A(valueCallback)) {
            return;
        }
        l0.o(l0.k("FileChooser"), "Media capture intent could not be launched. Falling back to default file picker.");
        z(valueCallback, fileChooserParams);
    }

    private boolean C(final ValueCallback valueCallback) {
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(this.f7562e.l().getPackageManager()) == null) {
            return false;
        }
        this.f7561d = new a() { // from class: com.getcapacitor.o
            @Override // com.getcapacitor.a0.a
            public final void a(f.a aVar) {
                valueCallback.onReceiveValue(aVar.b() == -1 ? new Uri[]{aVar.a().getData()} : null);
            }
        };
        this.f7559b.a(intent);
        return true;
    }

    public static /* synthetic */ void b(JsPromptResult jsPromptResult, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        jsPromptResult.cancel();
    }

    public static /* synthetic */ void c(JsResult jsResult, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        jsResult.confirm();
    }

    public static /* synthetic */ void d(PermissionRequest permissionRequest, Boolean bool) {
        if (bool.booleanValue()) {
            permissionRequest.grant(permissionRequest.getResources());
        } else {
            permissionRequest.deny();
        }
    }

    public static /* synthetic */ void e(JsPromptResult jsPromptResult, DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        jsPromptResult.cancel();
    }

    public static /* synthetic */ void f(JsResult jsResult, DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        jsResult.cancel();
    }

    public static /* synthetic */ void g(JsResult jsResult, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        jsResult.cancel();
    }

    public static /* synthetic */ void h(JsResult jsResult, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        jsResult.confirm();
    }

    public static /* synthetic */ void l(JsResult jsResult, DialogInterface dialogInterface) {
        dialogInterface.dismiss();
        jsResult.cancel();
    }

    public static /* synthetic */ void m(EditText editText, JsPromptResult jsPromptResult, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        jsPromptResult.confirm(editText.getText().toString().trim());
    }

    public static /* synthetic */ void o(ValueCallback valueCallback, f.a aVar) {
        Uri[] result;
        Intent intentA = aVar.a();
        if (aVar.b() != -1 || intentA.getClipData() == null) {
            result = WebChromeClient.FileChooserParams.parseResult(aVar.b(), intentA);
        } else {
            int itemCount = intentA.getClipData().getItemCount();
            result = new Uri[itemCount];
            for (int i10 = 0; i10 < itemCount; i10++) {
                result[i10] = intentA.getClipData().getItemAt(i10).getUri();
            }
        }
        valueCallback.onReceiveValue(result);
    }

    private File q(Activity activity) throws java.io.IOException {
        return File.createTempFile("JPEG_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + "_", ".jpg", activity.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
    }

    private Uri r() throws java.io.IOException {
        androidx.appcompat.app.c cVarL = this.f7562e.l();
        return FileProvider.h(cVarL, this.f7562e.q().getPackageName() + ".fileprovider", q(cVarL));
    }

    private String[] s(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        for (String str : strArr) {
            if (str.startsWith(".")) {
                String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(str.substring(1));
                if (mimeTypeFromExtension != null && !arrayList.contains(mimeTypeFromExtension)) {
                    arrayList.add(mimeTypeFromExtension);
                }
            } else if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        Object[] array = arrayList.toArray();
        return (String[]) Arrays.copyOf(array, array.length, String[].class);
    }

    private boolean t() {
        return h7.f.e(this.f7562e.q(), new String[]{"android.permission.CAMERA"}) || !h7.f.c(this.f7562e.q(), "android.permission.CAMERA");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Map map) {
        if (this.f7560c != null) {
            Iterator it = map.entrySet().iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    z10 = false;
                }
            }
            this.f7560c.a(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(f.a aVar) {
        a aVar2 = this.f7561d;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(GeolocationPermissions.Callback callback, String str, Boolean bool) {
        if (bool.booleanValue()) {
            callback.invoke(str, true, false);
            return;
        }
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION"};
        if (Build.VERSION.SDK_INT < 31 || !h7.f.e(this.f7562e.q(), strArr)) {
            callback.invoke(str, false, false);
        } else {
            callback.invoke(str, true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams, boolean z10, Boolean bool) {
        if (bool.booleanValue()) {
            B(valueCallback, fileChooserParams, z10);
        } else {
            l0.o(l0.k("FileChooser"), "Camera permission not granted");
            valueCallback.onReceiveValue(null);
        }
    }

    private void z(final ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intent intentCreateIntent = fileChooserParams.createIntent();
        if (fileChooserParams.getMode() == 1) {
            intentCreateIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        if (fileChooserParams.getAcceptTypes().length > 1 || intentCreateIntent.getType().startsWith(".")) {
            String[] strArrS = s(fileChooserParams.getAcceptTypes());
            intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", strArrS);
            if (intentCreateIntent.getType().startsWith(".")) {
                intentCreateIntent.setType(strArrS[0]);
            }
        }
        try {
            this.f7561d = new a() { // from class: com.getcapacitor.q
                @Override // com.getcapacitor.a0.a
                public final void a(f.a aVar) {
                    a0.o(valueCallback, aVar);
                }
            };
            this.f7559b.a(intentCreateIntent);
        } catch (ActivityNotFoundException unused) {
            valueCallback.onReceiveValue(null);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String strK = l0.k("Console");
        if (consoleMessage.message() != null && u(consoleMessage.message())) {
            String str = String.format("File: %s - Line %d - Msg: %s", consoleMessage.sourceId(), Integer.valueOf(consoleMessage.lineNumber()), consoleMessage.message());
            String strName = consoleMessage.messageLevel().name();
            if ("ERROR".equalsIgnoreCase(strName)) {
                l0.d(strK, str, null);
            } else if ("WARNING".equalsIgnoreCase(strName)) {
                l0.o(strK, str);
            } else if ("TIP".equalsIgnoreCase(strName)) {
                l0.b(strK, str);
            } else {
                l0.g(strK, str);
            }
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        l0.a("onGeolocationPermissionsShowPrompt: DOING IT HERE FOR ORIGIN: " + str);
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
        if (h7.f.e(this.f7562e.q(), strArr)) {
            callback.invoke(str, true, false);
            l0.a("onGeolocationPermissionsShowPrompt: has required permission");
        } else {
            this.f7560c = new l(this, callback, str);
            this.f7558a.a(strArr);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        super.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        if (this.f7562e.l().isFinishing()) {
            return true;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
        builder.setMessage(str2).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.getcapacitor.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a0.c(jsResult, dialogInterface, i10);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.getcapacitor.y
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                a0.l(jsResult, dialogInterface);
            }
        });
        builder.create().show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        if (this.f7562e.l().isFinishing()) {
            return true;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
        builder.setMessage(str2).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.getcapacitor.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a0.h(jsResult, dialogInterface, i10);
            }
        }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.getcapacitor.v
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a0.g(jsResult, dialogInterface, i10);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.getcapacitor.w
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                a0.f(jsResult, dialogInterface);
            }
        });
        builder.create().show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, final JsPromptResult jsPromptResult) {
        if (this.f7562e.l().isFinishing()) {
            return true;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webView.getContext());
        final EditText editText = new EditText(webView.getContext());
        builder.setMessage(str2).setView(editText).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.getcapacitor.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a0.m(editText, jsPromptResult, dialogInterface, i10);
            }
        }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.getcapacitor.r
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a0.b(jsPromptResult, dialogInterface, i10);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.getcapacitor.s
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                a0.e(jsPromptResult, dialogInterface);
            }
        });
        builder.create().show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest permissionRequest) {
        boolean z10 = Build.VERSION.SDK_INT >= 23;
        ArrayList arrayList = new ArrayList();
        if (Arrays.asList(permissionRequest.getResources()).contains("android.webkit.resource.VIDEO_CAPTURE")) {
            arrayList.add("android.permission.CAMERA");
        }
        if (Arrays.asList(permissionRequest.getResources()).contains("android.webkit.resource.AUDIO_CAPTURE")) {
            arrayList.add("android.permission.MODIFY_AUDIO_SETTINGS");
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        if (arrayList.isEmpty() || !z10) {
            permissionRequest.grant(permissionRequest.getResources());
            return;
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f7560c = new b() { // from class: com.getcapacitor.t
            @Override // com.getcapacitor.a0.b
            public final void a(Boolean bool) {
                a0.d(permissionRequest, bool);
            }
        };
        this.f7558a.a(strArr);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        customViewCallback.onCustomViewHidden();
        super.onShowCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, final ValueCallback valueCallback, final WebChromeClient.FileChooserParams fileChooserParams) {
        List listAsList = Arrays.asList(fileChooserParams.getAcceptTypes());
        boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
        boolean z10 = false;
        boolean z11 = zIsCaptureEnabled && listAsList.contains("image/*");
        if (zIsCaptureEnabled && listAsList.contains("video/*")) {
            z10 = true;
        }
        if (!z11 && !z10) {
            z(valueCallback, fileChooserParams);
        } else if (t()) {
            B(valueCallback, fileChooserParams, z10);
        } else {
            this.f7560c = new z(this, valueCallback, fileChooserParams, z10);
            this.f7558a.a(new String[]{"android.permission.CAMERA"});
        }
        return true;
    }

    public boolean u(String str) {
        return (str.contains("%cresult %c") || str.contains("%cnative %c") || str.equalsIgnoreCase("[object Object]") || str.equalsIgnoreCase("console.groupEnd")) ? false : true;
    }

    public static void a(a0 owner, java.util.Map values) { owner.v(values); }
    public static void i(a0 owner, android.webkit.ValueCallback callback, android.webkit.WebChromeClient.FileChooserParams params, boolean capture, Boolean result) { owner.y(callback, params, capture, result); }
    public static void k(a0 owner, android.webkit.GeolocationPermissions.Callback callback, String origin, Boolean allowed) { owner.x(callback, origin, allowed); }
    public static void p(a0 owner, f.a value) { owner.w(value); }
}
