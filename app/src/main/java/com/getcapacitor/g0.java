package com.getcapacitor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g0 extends JSONArray {
    public g0() {
    }

    public List a() throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < length(); i10++) {
            get(i10);
            try {
                arrayList.add(get(i10));
            } catch (Exception unused) {
                throw new JSONException("Not all items are instances of the given type");
            }
        }
        return arrayList;
    }

    public g0(String str) throws JSONException {
        super(str);
    }

    public g0(Collection collection) {
        super(collection);
    }

    public g0(Object obj) throws JSONException {
        super(obj);
    }
}
