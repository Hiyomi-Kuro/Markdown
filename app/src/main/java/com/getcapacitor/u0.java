package com.getcapacitor;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {
    private static final String BUNDLE_PERSISTED_OPTIONS_JSON_KEY = "_json";
    protected h bridge;
    protected x0 handle;
    private String lastPluginCallId;

    @Deprecated
    protected v0 savedLastCall;
    private final Map<String, f.c> activityLaunchers = new HashMap();
    private final Map<String, f.c> permissionLaunchers = new HashMap();
    private final Map<String, List<v0>> eventListeners = new HashMap();
    private final Map<String, List<j0>> retainedEventArguments = new HashMap();

    private void c(String str, v0 v0Var) {
        List<v0> list = this.eventListeners.get(str);
        if (list != null && !list.isEmpty()) {
            list.add(v0Var);
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.eventListeners.put(str, arrayList);
        arrayList.add(v0Var);
        l(str);
    }

    private f.c d(v0 v0Var, String str) {
        f.c cVar = this.activityLaunchers.get(str);
        if (cVar != null) {
            return cVar;
        }
        String str2 = String.format(Locale.US, "There is no ActivityCallback method registered for the name: %s. Please define a callback method annotated with @ActivityCallback that receives arguments: (PluginCall, ActivityResult)", str);
        l0.c(str2);
        v0Var.q(str2);
        return null;
    }

    private f.c e(v0 v0Var, String str) {
        f.c cVar = this.permissionLaunchers.get(str);
        if (cVar != null) {
            return cVar;
        }
        String str2 = String.format(Locale.US, "There is no PermissionCallback method registered for the name: %s. Please define a callback method annotated with @PermissionCallback that receives arguments: (PluginCall)", str);
        l0.c(str2);
        v0Var.q(str2);
        return null;
    }

    private String[] f(String[] strArr) {
        d7.b bVarE = this.handle.e();
        HashSet hashSet = new HashSet();
        for (d7.c cVar : bVarE.permissions()) {
            if (Arrays.asList(strArr).contains(cVar.alias())) {
                hashSet.addAll(Arrays.asList(cVar.strings()));
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    private void g(v0 v0Var) {
        q0 q0VarC = this.handle.c();
        String[] strArrPermissions = q0VarC.permissions();
        if (strArrPermissions.length <= 0) {
            v0Var.w();
        } else {
            saveCall(v0Var);
            pluginRequestPermissions(strArrPermissions, q0VarC.permissionRequestCode());
        }
    }

    private void j(v0 v0Var, String[] strArr, String str) {
        f.c cVarE = e(v0Var, str);
        if (cVarE == null) {
            return;
        }
        this.bridge.u0(v0Var);
        cVarE.a(strArr);
    }

    private void k(String str, v0 v0Var) {
        List<v0> list = this.eventListeners.get(str);
        if (list == null) {
            return;
        }
        list.remove(v0Var);
    }

    private void l(String str) {
        List<j0> list = this.retainedEventArguments.get(str);
        if (list == null) {
            return;
        }
        this.retainedEventArguments.remove(str);
        Iterator<j0> it = list.iterator();
        while (it.hasNext()) {
            notifyListeners(str, it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(Method method, f.a aVar) {
        v0 v0VarE = this.bridge.E(this.lastPluginCallId);
        if (v0VarE == null) {
            v0VarE = this.bridge.B();
        }
        try {
            method.setAccessible(true);
            method.invoke(this, v0VarE, aVar);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void i(Method method, Map map) {
        v0 v0VarY = this.bridge.y(this.handle.a());
        if (this.bridge.G0(this, v0VarY, map)) {
            try {
                method.setAccessible(true);
                method.invoke(this, v0VarY);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    @a1(returnType = "none")
    public void addListener(v0 v0Var) {
        String strN = v0Var.n("eventName");
        v0Var.y(Boolean.TRUE);
        c(strN, v0Var);
    }

    @a1
    @d7.d
    public void checkPermissions(v0 v0Var) {
        Map<String, r0> permissionStates = getPermissionStates();
        if (permissionStates.size() == 0) {
            v0Var.w();
            return;
        }
        j0 j0Var = new j0();
        for (Map.Entry<String, r0> entry : permissionStates.entrySet()) {
            j0Var.put(entry.getKey(), entry.getValue());
        }
        v0Var.x(j0Var);
    }

    public void execute(Runnable runnable) {
        this.bridge.i(runnable);
    }

    @Deprecated
    public void freeSavedCall() {
        this.savedLastCall.v(this.bridge);
        this.savedLastCall = null;
    }

    public androidx.appcompat.app.c getActivity() {
        return this.bridge.l();
    }

    public String getAppId() {
        return getContext().getPackageName();
    }

    public h getBridge() {
        return this.bridge;
    }

    public w0 getConfig() {
        return this.bridge.p().l(this.handle.a());
    }

    @Deprecated
    public Object getConfigValue(String str) {
        try {
            return getConfig().b().get(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    public Context getContext() {
        return this.bridge.q();
    }

    protected String getLogTag(String... strArr) {
        return l0.k(strArr);
    }

    public r0 getPermissionState(String str) {
        return getPermissionStates().get(str);
    }

    public Map<String, r0> getPermissionStates() {
        return this.bridge.z(this);
    }

    public x0 getPluginHandle() {
        return this.handle;
    }

    @Deprecated
    public v0 getSavedCall() {
        return this.savedLastCall;
    }

    @Deprecated
    protected void handleOnActivityResult(int i10, int i11, Intent intent) {
    }

    protected void handleOnConfigurationChanged(Configuration configuration) {
    }

    protected void handleOnDestroy() {
    }

    protected void handleOnNewIntent(Intent intent) {
    }

    protected void handleOnPause() {
    }

    protected void handleOnRestart() {
    }

    protected void handleOnResume() {
    }

    protected void handleOnStart() {
    }

    protected void handleOnStop() {
    }

    @Deprecated
    protected void handleRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (hasDefinedPermissions(strArr)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Missing the following permissions in AndroidManifest.xml:\n");
        for (String str : h7.f.b(getContext(), strArr)) {
            sb2.append(str + "\n");
        }
        this.savedLastCall.q(sb2.toString());
        this.savedLastCall = null;
    }

    @Deprecated
    public boolean hasDefinedPermissions(String[] strArr) {
        for (String str : strArr) {
            if (!h7.f.c(getContext(), str)) {
                return false;
            }
        }
        return true;
    }

    @Deprecated
    public boolean hasDefinedRequiredPermissions() {
        d7.b bVarE = this.handle.e();
        if (bVarE == null) {
            return hasDefinedPermissions(this.handle.c().permissions());
        }
        for (d7.c cVar : bVarE.permissions()) {
            for (String str : cVar.strings()) {
                if (!h7.f.c(getContext(), str)) {
                    return false;
                }
            }
        }
        return true;
    }

    protected boolean hasListeners(String str) {
        List<v0> list = this.eventListeners.get(str);
        if (list == null) {
            return false;
        }
        return !list.isEmpty();
    }

    @Deprecated
    public boolean hasPermission(String str) {
        return r3.a.a(getContext(), str) == 0;
    }

    @Deprecated
    public boolean hasRequiredPermissions() {
        d7.b bVarE = this.handle.e();
        if (bVarE == null) {
            for (String str : this.handle.c().permissions()) {
                if (r3.a.a(getContext(), str) != 0) {
                    return false;
                }
            }
            return true;
        }
        for (d7.c cVar : bVarE.permissions()) {
            for (String str2 : cVar.strings()) {
                if (r3.a.a(getContext(), str2) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    void initializeActivityLaunchers() {
        ArrayList<Method> arrayList = new ArrayList();
        for (Class<?> superclass = getClass(); !superclass.getName().equals(Object.class.getName()); superclass = superclass.getSuperclass()) {
            arrayList.addAll(Arrays.asList(superclass.getDeclaredMethods()));
        }
        for (final Method method : arrayList) {
            if (method.isAnnotationPresent(d7.a.class)) {
                this.activityLaunchers.put(method.getName(), this.bridge.l0(new g.c(), new s0(this, method)));
            } else if (method.isAnnotationPresent(d7.d.class)) {
                this.permissionLaunchers.put(method.getName(), this.bridge.l0(new g.b(), new t0(this, method)));
            }
        }
    }

    public boolean isPermissionDeclared(String str) {
        d7.b bVarE = this.handle.e();
        if (bVarE != null) {
            for (d7.c cVar : bVarE.permissions()) {
                if (str.equalsIgnoreCase(cVar.alias())) {
                    boolean z10 = true;
                    for (String str2 : cVar.strings()) {
                        z10 = z10 && h7.f.c(getContext(), str2);
                    }
                    return z10;
                }
            }
        }
        l0.c(String.format("isPermissionDeclared: No alias defined for %s or missing @CapacitorPlugin annotation.", str));
        return false;
    }

    public void load() {
    }

    protected void notifyListeners(String str, j0 j0Var, boolean z10) {
        l0.m(getLogTag(), "Notifying listeners for event " + str);
        List<v0> list = this.eventListeners.get(str);
        if (list != null && !list.isEmpty()) {
            Iterator it = new CopyOnWriteArrayList(list).iterator();
            while (it.hasNext()) {
                ((v0) it.next()).x(j0Var);
            }
            return;
        }
        l0.b(getLogTag(), "No listeners found for event " + str);
        if (z10) {
            List<j0> arrayList = this.retainedEventArguments.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(j0Var);
            this.retainedEventArguments.put(str, arrayList);
        }
    }

    @Deprecated
    public void pluginRequestAllPermissions() {
        q0 q0VarC = this.handle.c();
        q3.b.m(getActivity(), q0VarC.permissions(), q0VarC.permissionRequestCode());
    }

    @Deprecated
    public void pluginRequestPermission(String str, int i10) {
        q3.b.m(getActivity(), new String[]{str}, i10);
    }

    @Deprecated
    public void pluginRequestPermissions(String[] strArr, int i10) {
        q3.b.m(getActivity(), strArr, i10);
    }

    @a1(returnType = "promise")
    public void removeAllListeners(v0 v0Var) {
        this.eventListeners.clear();
        v0Var.w();
    }

    @a1(returnType = "none")
    public void removeListener(v0 v0Var) {
        String strN = v0Var.n("eventName");
        v0 v0VarE = this.bridge.E(v0Var.n("callbackId"));
        if (v0VarE != null) {
            k(strN, v0VarE);
            this.bridge.o0(v0VarE);
        }
    }

    protected void requestAllPermissions(v0 v0Var, String str) {
        d7.b bVarE = this.handle.e();
        if (bVarE != null) {
            HashSet hashSet = new HashSet();
            for (d7.c cVar : bVarE.permissions()) {
                hashSet.addAll(Arrays.asList(cVar.strings()));
            }
            j(v0Var, (String[]) hashSet.toArray(new String[0]), str);
        }
    }

    protected void requestPermissionForAlias(String str, v0 v0Var, String str2) {
        requestPermissionForAliases(new String[]{str}, v0Var, str2);
    }

    protected void requestPermissionForAliases(String[] strArr, v0 v0Var, String str) {
        if (strArr.length == 0) {
            l0.c("No permission alias was provided");
            return;
        }
        String[] strArrF = f(strArr);
        if (strArrF.length > 0) {
            j(v0Var, strArrF, str);
        }
    }

    @a1
    public void requestPermissions(v0 v0Var) {
        List listA;
        d7.b bVarE = this.handle.e();
        if (bVarE == null) {
            g(v0Var);
            return;
        }
        HashSet hashSet = new HashSet();
        g0 g0VarB = v0Var.b("permissions");
        String[] strArr = null;
        if (g0VarB != null) {
            try {
                listA = g0VarB.a();
            } catch (JSONException unused) {
                listA = null;
            }
        } else {
            listA = null;
        }
        HashSet hashSet2 = new HashSet();
        if (listA == null || listA.isEmpty()) {
            for (d7.c cVar : bVarE.permissions()) {
                if (cVar.strings().length != 0 && (cVar.strings().length != 1 || !cVar.strings()[0].isEmpty())) {
                    hashSet2.add(cVar.alias());
                } else if (!cVar.alias().isEmpty()) {
                    hashSet.add(cVar.alias());
                }
            }
            strArr = (String[]) hashSet2.toArray(new String[0]);
        } else {
            for (d7.c cVar2 : bVarE.permissions()) {
                if (listA.contains(cVar2.alias())) {
                    hashSet2.add(cVar2.alias());
                }
            }
            if (hashSet2.isEmpty()) {
                v0Var.q("No valid permission alias was requested of this plugin.");
            } else {
                strArr = (String[]) hashSet2.toArray(new String[0]);
            }
        }
        if (strArr != null && strArr.length > 0) {
            requestPermissionForAliases(strArr, v0Var, "checkPermissions");
            return;
        }
        if (hashSet.isEmpty()) {
            v0Var.w();
            return;
        }
        j0 j0Var = new j0();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            j0Var.j((String) it.next(), r0.GRANTED.toString());
        }
        v0Var.x(j0Var);
    }

    protected void restoreState(Bundle bundle) {
    }

    @Deprecated
    public void saveCall(v0 v0Var) {
        this.savedLastCall = v0Var;
    }

    protected Bundle saveInstanceState() {
        v0 v0VarE = this.bridge.E(this.lastPluginCallId);
        if (v0VarE == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        j0 j0VarG = v0VarE.g();
        if (j0VarG != null) {
            bundle.putString(BUNDLE_PERSISTED_OPTIONS_JSON_KEY, j0VarG.toString());
        }
        return bundle;
    }

    public void setBridge(h hVar) {
        this.bridge = hVar;
    }

    public void setPluginHandle(x0 x0Var) {
        this.handle = x0Var;
    }

    public Boolean shouldOverrideLoad(Uri uri) {
        return null;
    }

    public void startActivityForResult(v0 v0Var, Intent intent, String str) {
        f.c cVarD = d(v0Var, str);
        if (cVarD == null) {
            return;
        }
        this.bridge.x0(v0Var);
        this.lastPluginCallId = v0Var.f();
        this.bridge.s0(v0Var);
        cVarD.a(intent);
    }

    protected String getLogTag() {
        return l0.k(getClass().getSimpleName());
    }

    @Deprecated
    protected void startActivityForResult(v0 v0Var, Intent intent, int i10) {
        this.bridge.C0(v0Var, intent, i10);
    }

    protected void notifyListeners(String str, j0 j0Var) {
        notifyListeners(str, j0Var, false);
    }

    public static void a(u0 owner, java.lang.reflect.Method method, f.a value) { owner.h(method, value); }
    public static void b(u0 owner, java.lang.reflect.Method method, java.util.Map values) { owner.i(method, values); }
}
