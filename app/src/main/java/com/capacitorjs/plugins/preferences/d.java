package com.capacitorjs.plugins.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f7477a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        void a(SharedPreferences.Editor editor);
    }

    d(Context context, e eVar) {
        this.f7477a = context.getSharedPreferences(eVar.f7479p, 0);
    }

    private void d(a aVar) {
        SharedPreferences.Editor editorEdit = this.f7477a.edit();
        aVar.a(editorEdit);
        editorEdit.apply();
    }

    public void c() {
        d(new a() { // from class: com.capacitorjs.plugins.preferences.b
            @Override // com.capacitorjs.plugins.preferences.d.a
            public final void a(SharedPreferences.Editor editor) {
                editor.clear();
            }
        });
    }

    public String e(String str) {
        return this.f7477a.getString(str, null);
    }

    public Set f() {
        return this.f7477a.getAll().keySet();
    }

    public void g(final String str) {
        d(new a() { // from class: com.capacitorjs.plugins.preferences.c
            @Override // com.capacitorjs.plugins.preferences.d.a
            public final void a(SharedPreferences.Editor editor) {
                editor.remove(str);
            }
        });
    }

    public void h(final String str, final String str2) {
        d(new a() { // from class: com.capacitorjs.plugins.preferences.a
            @Override // com.capacitorjs.plugins.preferences.d.a
            public final void a(SharedPreferences.Editor editor) {
                editor.putString(str, str2);
            }
        });
    }
}
