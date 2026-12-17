package com.capacitorjs.plugins.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.fonts.SystemFonts;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.webkit.WebView;
import androidx.core.graphics.drawable.IconCompat;
import c.i0;
import com.android.markdown.browser.BrowserActivity;
import com.getcapacitor.a1;
import com.getcapacitor.c1;
import com.getcapacitor.g0;
import com.getcapacitor.j0;
import com.getcapacitor.l0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.util.Spliterator;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import org.json.JSONException;
import s3.s;
import s3.x0;
import u3.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "App")
public class AppPlugin extends u0 {
    private static final String EVENT_BACK_BUTTON = "backButton";
    private static final String EVENT_PAUSE = "pause";
    private static final String EVENT_QUICK_ACTION = "quickActionSelected";
    private static final String EVENT_RESTORED_RESULT = "appRestoredResult";
    private static final String EVENT_RESUME = "resume";
    private static final String EVENT_SCREENSHOT_SAVED = "screenshotSaved";
    private static final String EVENT_SHARE_INTENT = "appShareIntent";
    private static final String EVENT_STATE_CHANGE = "appStateChange";
    private static final String EVENT_URL_OPEN = "appUrlOpen";
    private static final String QUICK_ACTION_PREFIX = "app:";
    private boolean hasPausedEver = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends i0 {
        a(boolean z10) {
            super(z10);
        }

        @Override // c.i0
        public void d() {
            if (!AppPlugin.this.hasListeners(AppPlugin.EVENT_BACK_BUTTON)) {
                if (AppPlugin.this.bridge.I().canGoBack()) {
                    AppPlugin.this.bridge.I().goBack();
                }
            } else {
                j0 j0Var = new j0();
                j0Var.put("canGoBack", AppPlugin.this.bridge.I().canGoBack());
                AppPlugin.this.notifyListeners(AppPlugin.EVENT_BACK_BUTTON, j0Var, true);
                AppPlugin.this.bridge.D0("backbutton", "document");
            }
        }
    }

    private int getIconResourceId(Context context, String str) {
        String str2;
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier == 0) {
            str.getClass();
            switch (str) {
                case "square.and.pencil":
                case "pencil.circle":
                case "pencil":
                case "plus":
                    str2 = "edit_document";
                    break;
                case "calendar":
                case "calendar.circle":
                    str2 = "calendar_today";
                    break;
                case "arrow.up.arrow.down":
                    str2 = "swap_vert";
                    break;
                case "tray.full":
                    str2 = "tray_full";
                    break;
                default:
                    str2 = null;
                    break;
            }
            if (str2 != null) {
                return context.getResources().getIdentifier(str2, "drawable", context.getPackageName());
            }
        }
        return identifier;
    }

    private String getUriFileName(Uri uri) {
        try {
            Cursor cursorQuery = getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    return cursorQuery.getString(0);
                }
                return null;
            } finally {
                cursorQuery.close();
            }
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(Boolean bool) {
        l0.b(getLogTag(), "Firing change: " + bool);
        j0 j0Var = new j0();
        j0Var.put("isActive", bool);
        notifyListeners(EVENT_STATE_CHANGE, j0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$1(c1 c1Var) {
        l0.b(getLogTag(), "Firing restored result");
        notifyListeners(EVENT_RESTORED_RESULT, c1Var.a(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestUrl$3(v0 v0Var) {
        try {
            v0Var.x(requestUrlAndroid(v0Var.n(BrowserActivity.EXTRA_URL), v0Var.n("method"), v0Var.n("body"), v0Var.d("binary"), v0Var.n("contentType"), v0Var.k("headers")));
        } catch (Exception e10) {
            v0Var.q("Request Failed. " + e10.getClass().getSimpleName() + " " + e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$takeScreenshot$2() {
        WebView webViewI = getBridge().I();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(webViewI.getWidth(), webViewI.getHeight(), Bitmap.Config.ARGB_8888);
        webViewI.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private j0 requestUrlAndroid(String str, String str2, String str3, Boolean bool, String str4, j0 j0Var) throws JSONException, IOException {
        Object obj;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setInstanceFollowRedirects(true);
        if (str2 != null) {
            try {
                httpURLConnection.setRequestMethod(str2);
            } catch (ProtocolException e10) {
                try {
                    Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
                    declaredField.setAccessible(true);
                    obj = declaredField.get(httpURLConnection);
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                    obj = httpURLConnection;
                }
                if (obj instanceof HttpURLConnection) {
                    try {
                        Field declaredField2 = HttpURLConnection.class.getDeclaredField("method");
                        declaredField2.setAccessible(true);
                        declaredField2.set(obj, str2);
                    } catch (IllegalAccessException | NoSuchFieldException unused2) {
                        throw e10;
                    }
                }
            }
        }
        if (str4 != null) {
            httpURLConnection.setRequestProperty("Content-Type", str4);
        }
        if (j0Var != null) {
            Iterator<String> itKeys = j0Var.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj2 = j0Var.get(next);
                if (obj2 instanceof String) {
                    httpURLConnection.setRequestProperty(next, (String) obj2);
                }
            }
        }
        if (str3 != null) {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            if (bool == null || !bool.booleanValue()) {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                outputStreamWriter.write(str3);
                outputStreamWriter.flush();
            } else {
                outputStream.write(Base64.decode(str3, 0));
                outputStream.flush();
            }
        }
        int responseCode = httpURLConnection.getResponseCode();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Spliterator.IMMUTABLE];
        while (true) {
            int i10 = bufferedInputStream.read(bArr);
            if (i10 <= 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
        httpURLConnection.disconnect();
        j0 j0Var2 = new j0();
        j0Var2.put("status", responseCode);
        j0 j0Var3 = new j0();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            j0Var3.j(entry.getKey(), entry.getValue().get(0));
        }
        j0Var2.put("headers", j0Var3);
        j0Var2.j("body", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
        return j0Var2;
    }

    private void unsetAppListeners() {
        this.bridge.n().e(null);
        this.bridge.n().d(null);
    }

    @a1
    public void exitApp(v0 v0Var) {
        unsetAppListeners();
        v0Var.w();
        getBridge().l().finish();
    }

    @a1
    public void getFonts(v0 v0Var) {
        String strA;
        if (Build.VERSION.SDK_INT < 29) {
            v0Var.q("Not supported");
            return;
        }
        try {
            g0 g0Var = new g0();
            Set availableFonts = SystemFonts.getAvailableFonts();
            h hVar = new h();
            Iterator it = availableFonts.iterator();
            while (it.hasNext()) {
                File file = b.a(it.next()).getFile();
                if (file != null && (strA = hVar.a(file)) != null) {
                    g0Var.put(strA);
                }
            }
            j0 j0Var = new j0();
            j0Var.put("fonts", g0Var);
            v0Var.x(j0Var);
        } catch (Exception e10) {
            v0Var.q(e10.getMessage());
        }
    }

    @a1
    public void getInfo(v0 v0Var) {
        j0 j0Var = new j0();
        try {
            PackageInfo packageInfoA = h7.d.a(getContext().getPackageManager(), getContext().getPackageName());
            ApplicationInfo applicationInfo = getContext().getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            j0Var.j("name", i10 == 0 ? applicationInfo.nonLocalizedLabel.toString() : getContext().getString(i10));
            j0Var.j("id", packageInfoA.packageName);
            j0Var.j("build", Integer.toString((int) s3.a.a(packageInfoA)));
            j0Var.j("version", packageInfoA.versionName);
            v0Var.x(j0Var);
        } catch (Exception unused) {
            v0Var.q("Unable to get App Info");
        }
    }

    @a1
    public void getLaunchUrl(v0 v0Var) {
        Uri uriT = this.bridge.t();
        if (uriT == null) {
            v0Var.w();
            return;
        }
        j0 j0Var = new j0();
        j0Var.j(BrowserActivity.EXTRA_URL, uriT.toString());
        v0Var.x(j0Var);
    }

    @a1
    public void getState(v0 v0Var) {
        j0 j0Var = new j0();
        j0Var.put("isActive", this.bridge.n().c());
        v0Var.x(j0Var);
    }

    @Override // com.getcapacitor.u0
    protected void handleOnDestroy() {
        unsetAppListeners();
    }

    @Override // com.getcapacitor.u0
    protected void handleOnNewIntent(Intent intent) {
        String stringExtra;
        super.handleOnNewIntent(intent);
        String action = intent.getAction();
        Uri data = intent.getData();
        String stringExtra2 = intent.getStringExtra("shortcutId");
        if (stringExtra2 != null) {
            j0 j0Var = new j0();
            j0Var.j("id", stringExtra2);
            notifyListeners(EVENT_QUICK_ACTION, j0Var, true);
            return;
        }
        if ("android.intent.action.VIEW".equals(action) && data != null) {
            j0 j0Var2 = new j0();
            j0Var2.j(BrowserActivity.EXTRA_URL, data.toString());
            notifyListeners(EVENT_URL_OPEN, j0Var2, true);
        }
        if ("android.intent.action.SEND".equals(action)) {
            if ("text/plain".equals(intent.getType()) && (stringExtra = intent.getStringExtra("android.intent.extra.TEXT")) != null && !stringExtra.isEmpty()) {
                j0 j0Var3 = new j0();
                j0Var3.j("type", "text");
                j0Var3.j("text", stringExtra);
                notifyListeners(EVENT_SHARE_INTENT, j0Var3, true);
                return;
            }
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
            if (uri != null) {
                j0 j0Var4 = new j0();
                j0Var4.j("type", "files");
                g0 g0Var = new g0();
                g0Var.put(new j0().put("uri", uri).j("name", getUriFileName(uri)));
                j0Var4.put("files", g0Var);
                notifyListeners(EVENT_SHARE_INTENT, j0Var4, true);
            }
        }
        if ("android.intent.action.SEND_MULTIPLE".equals(action)) {
            ArrayList<Uri> parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
            j0 j0Var5 = new j0();
            j0Var5.j("type", "files");
            g0 g0Var2 = new g0();
            for (Uri uri2 : parcelableArrayListExtra) {
                g0Var2.put(new j0().put("uri", uri2).j("name", getUriFileName(uri2)));
            }
            j0Var5.put("files", g0Var2);
            notifyListeners(EVENT_SHARE_INTENT, j0Var5, true);
        }
    }

    @Override // com.getcapacitor.u0
    protected void handleOnPause() {
        super.handleOnPause();
        this.hasPausedEver = true;
        notifyListeners(EVENT_PAUSE, null);
    }

    @Override // com.getcapacitor.u0
    protected void handleOnResume() {
        super.handleOnResume();
        if (this.hasPausedEver) {
            notifyListeners(EVENT_RESUME, null);
        }
    }

    @a1
    public void isInstalledFromStore(v0 v0Var) {
        Context contextQ = getBridge().q();
        String installerPackageName = contextQ.getPackageManager().getInstallerPackageName(contextQ.getPackageName());
        j0 j0Var = new j0();
        j0Var.put("value", installerPackageName != null);
        v0Var.x(j0Var);
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.bridge.n().e(new com.getcapacitor.b.InterfaceC0126b() { // from class: com.capacitorjs.plugins.app.f
            @Override // com.getcapacitor.b.InterfaceC0126b
            public final void a(Boolean bool) {
                AppPlugin.this.lambda$load$0(bool);
            }
        });
        this.bridge.n().d(new com.getcapacitor.b.a() { // from class: com.capacitorjs.plugins.app.g
            @Override // com.getcapacitor.b.a
            public final void a(c1 c1Var) {
                AppPlugin.this.lambda$load$1(c1Var);
            }
        });
        getActivity().b().h(getActivity(), new a(true));
    }

    @a1
    public void minimizeApp(v0 v0Var) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        intent.setFlags(268435456);
        getActivity().startActivity(intent);
        v0Var.w();
    }

    @a1
    public void requestUrl(final v0 v0Var) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.capacitorjs.plugins.app.d
            @Override // java.lang.Runnable
            public final void run() {
                AppPlugin.this.lambda$requestUrl$3(v0Var);
            }
        });
    }

    @a1
    public void setQuickActions(v0 v0Var) {
        int iconResourceId;
        g0 g0VarB = v0Var.b("actions");
        if (g0VarB == null) {
            v0Var.q("Invalid actions format");
            return;
        }
        try {
            Context context = getContext();
            for (s sVar : (java.lang.Iterable<s>) x0.b(context)) {
                if (sVar.b().startsWith(QUICK_ACTION_PREFIX)) {
                    x0.h(context, k.a(new Object[]{sVar.b()}));
                }
            }
            for (int i10 = 0; i10 < g0VarB.length(); i10++) {
                j0 j0VarA = j0.a(g0VarB.getJSONObject(i10));
                String strE = j0VarA.e("id", UUID.randomUUID().toString());
                String strE2 = j0VarA.e("title", "");
                String string = j0VarA.getString("description");
                String strE3 = j0VarA.e("iconName", "");
                String str = QUICK_ACTION_PREFIX + strE;
                Intent intent = new Intent(context, getActivity().getClass());
                intent.setAction("android.intent.action.VIEW");
                intent.putExtra("shortcutId", strE);
                s.b bVarC = new s.b(context, str).f(strE2).c(intent);
                if (string != null) {
                    bVarC.e(string);
                }
                if (!strE3.isEmpty() && (iconResourceId = getIconResourceId(context, strE3)) != 0) {
                    bVarC.b(IconCompat.d(context, iconResourceId));
                }
                x0.g(context, bVarC.a());
            }
            v0Var.w();
        } catch (JSONException unused) {
            v0Var.q("Invalid actions format");
        }
    }

    @a1
    public void takeScreenshot(v0 v0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        String strN = v0Var.n("path");
        if (strN == null) {
            v0Var.q("path is required!");
            return;
        }
        FutureTask futureTask = new FutureTask(new Callable() { // from class: com.capacitorjs.plugins.app.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AppPlugin.this.lambda$takeScreenshot$2();
            }
        });
        getBridge().l().runOnUiThread(futureTask);
        try {
            Bitmap bitmapCreateBitmap = (Bitmap) futureTask.get();
            v0Var.w();
            Context contextQ = getBridge().q();
            File file = new File(contextQ.getCacheDir(), strN);
            try {
                file.getParentFile().mkdirs();
                j0 j0VarK = v0Var.k("rect");
                if (j0VarK != null) {
                    try {
                        i10 = j0VarK.getInt("x");
                        i11 = j0VarK.getInt("y");
                        i12 = j0VarK.getInt("width");
                        i13 = j0VarK.getInt("height");
                    } catch (JSONException unused) {
                        v0Var.q("Failed to parse rect");
                        return;
                    }
                } else {
                    i13 = 0;
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                }
                float f10 = contextQ.getResources().getDisplayMetrics().scaledDensity;
                int i14 = (int) (i10 * f10);
                int i15 = (int) (i11 * f10);
                int iMin = Math.min(bitmapCreateBitmap.getWidth() - i14, (int) (i12 * f10));
                int iMin2 = Math.min(bitmapCreateBitmap.getHeight() - i15, (int) (i13 * f10));
                if (j0VarK != null) {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i14, i15, iMin, iMin2);
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        j0 j0Var = new j0();
                        j0Var.j("uri", Uri.fromFile(file).toString());
                        notifyListeners(EVENT_SCREENSHOT_SAVED, j0Var, false);
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e10) {
                    l0.d(getLogTag(), "Failed to save screenshot", e10);
                }
            } catch (SecurityException e11) {
                l0.d(getLogTag(), "Failed to create intermediate folders", e11);
            }
        } catch (InterruptedException e12) {
            l0.d(getLogTag(), "Failed to capture screenshot", e12);
            v0Var.q("Failed to capture screenshot");
        } catch (ExecutionException e13) {
            l0.d(getLogTag(), "Failed to capture screenshot", e13.getCause());
            v0Var.q("Failed to capture screenshot");
        }
    }
}
