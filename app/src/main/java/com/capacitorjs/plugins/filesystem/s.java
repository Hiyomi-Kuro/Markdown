package com.capacitorjs.plugins.filesystem;

import android.os.FileObserver;
import com.getcapacitor.l0;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class s extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f7448d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a(int i10, File file);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends FileObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f7449a;

        public b(String str, int i10) {
            super(str, i10);
            this.f7449a = str;
        }

        @Override // android.os.FileObserver
        public void onEvent(int i10, String str) {
            File file = str == null ? new File(this.f7449a) : new File(this.f7449a, str);
            int i11 = i10 & 4095;
            if (i11 != 256) {
                if (i11 == 1024) {
                    s.this.h(this.f7449a);
                }
            } else if (file.isDirectory() && s.this.j(file)) {
                s.this.f(file.getAbsolutePath());
            }
            s.this.e(i10, file);
        }
    }

    public s(String str, int i10, a aVar) {
        super(str, i10);
        this.f7445a = new HashMap();
        this.f7446b = str;
        this.f7447c = i10 | 1280;
        this.f7448d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i10, File file) {
        a aVar = this.f7448d;
        if (aVar != null) {
            aVar.a(i10 & 4095, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(String str) {
        synchronized (this.f7445a) {
            i(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        synchronized (this.f7445a) {
            try {
                FileObserver fileObserver = (FileObserver) this.f7445a.remove(str);
                if (fileObserver != null) {
                    fileObserver.stopWatching();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(String str) {
        FileObserver fileObserver = (FileObserver) this.f7445a.remove(str);
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        b bVar = new b(str, this.f7447c);
        bVar.startWatching();
        this.f7445a.put(str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(File file) {
        return (file.getName().equals(".") || file.getName().equals("..")) ? false : true;
    }

    public void g(List list) {
        synchronized (this.f7445a) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    File file = new File(str);
                    l0.b(str, file.getAbsolutePath());
                    if (j(file)) {
                        i(file.getAbsolutePath());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.FileObserver
    public void onEvent(int i10, String str) {
        e(i10, str == null ? new File(this.f7446b) : new File(this.f7446b, str));
    }

    @Override // android.os.FileObserver
    public void startWatching() {
        Stack stack = new Stack();
        stack.push(this.f7446b);
        synchronized (this.f7445a) {
            while (!stack.empty()) {
                try {
                    String str = (String) stack.pop();
                    i(str);
                    File[] fileArrListFiles = new File(str).listFiles();
                    if (fileArrListFiles != null) {
                        for (File file : fileArrListFiles) {
                            if (file.isDirectory() && j(file)) {
                                stack.push(file.getAbsolutePath());
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.os.FileObserver
    public void stopWatching() {
        synchronized (this.f7445a) {
            try {
                Iterator it = this.f7445a.values().iterator();
                while (it.hasNext()) {
                    ((FileObserver) it.next()).stopWatching();
                }
                this.f7445a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
