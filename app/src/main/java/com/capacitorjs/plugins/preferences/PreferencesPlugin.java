package com.capacitorjs.plugins.preferences;

import com.getcapacitor.a1;
import com.getcapacitor.g0;
import com.getcapacitor.j0;
import com.getcapacitor.u0;
import com.getcapacitor.v0;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@d7.b(name = "Preferences")
public class PreferencesPlugin extends u0 {
    private d preferences;

    @a1
    public void clear(v0 v0Var) {
        this.preferences.c();
        v0Var.w();
    }

    @a1
    public void configure(v0 v0Var) {
        try {
            e eVar = e.f7478q;
            e eVarClone = eVar.clone();
            eVarClone.f7479p = v0Var.o("group", eVar.f7479p);
            this.preferences = new d(getContext(), eVarClone);
            v0Var.w();
        } catch (CloneNotSupportedException e10) {
            v0Var.r("Error while configuring", e10);
        }
    }

    @a1
    public void get(v0 v0Var) {
        String strN = v0Var.n("key");
        if (strN == null) {
            v0Var.q("Must provide key");
            return;
        }
        Object objE = this.preferences.e(strN);
        j0 j0Var = new j0();
        if (objE == null) {
            objE = JSONObject.NULL;
        }
        j0Var.put("value", objE);
        v0Var.x(j0Var);
    }

    @a1
    public void keys(v0 v0Var) {
        String[] strArr = (String[]) this.preferences.f().toArray(new String[0]);
        j0 j0Var = new j0();
        try {
            j0Var.put("keys", new g0(strArr));
            v0Var.x(j0Var);
        } catch (JSONException e10) {
            v0Var.r("Unable to serialize response.", e10);
        }
    }

    @Override // com.getcapacitor.u0
    public void load() {
        this.preferences = new d(getContext(), e.f7478q);
    }

    @a1
    public void migrate(v0 v0Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        d dVar = new d(getContext(), e.f7478q);
        for (String str : (java.lang.Iterable<String>) dVar.f()) {
            String strE = dVar.e(str);
            if (this.preferences.e(str) == null) {
                this.preferences.h(str, strE);
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        j0 j0Var = new j0();
        j0Var.put("migrated", new g0((Collection) arrayList));
        j0Var.put("existing", new g0((Collection) arrayList2));
        v0Var.x(j0Var);
    }

    @a1
    public void remove(v0 v0Var) {
        String strN = v0Var.n("key");
        if (strN == null) {
            v0Var.q("Must provide key");
        } else {
            this.preferences.g(strN);
            v0Var.w();
        }
    }

    @a1
    public void removeOld(v0 v0Var) {
        v0Var.w();
    }

    @a1
    public void set(v0 v0Var) {
        String strN = v0Var.n("key");
        if (strN == null) {
            v0Var.q("Must provide key");
            return;
        }
        this.preferences.h(strN, v0Var.n("value"));
        v0Var.w();
    }
}
