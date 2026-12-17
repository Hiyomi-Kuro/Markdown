package org.apache.cordova;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import xd.h;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class NativeToJsMessageQueue {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f15134e = 16777216;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedList f15136b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f15137c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f15138d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class EvalBridgeMode extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f15139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f15140b;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ NativeToJsMessageQueue f15141p;

            a(NativeToJsMessageQueue nativeToJsMessageQueue) {
                this.f15141p = nativeToJsMessageQueue;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strJ = this.f15141p.j();
                if (strJ != null) {
                    EvalBridgeMode.this.f15139a.evaluateJavascript(strJ, null);
                }
            }
        }

        public EvalBridgeMode(d dVar, h hVar) {
            this.f15139a = dVar;
            this.f15140b = hVar;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f15140b.getActivity().runOnUiThread(new a(nativeToJsMessageQueue));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class LoadUrlBridgeMode extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f15143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f15144b;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ NativeToJsMessageQueue f15145p;

            a(NativeToJsMessageQueue nativeToJsMessageQueue) {
                this.f15145p = nativeToJsMessageQueue;
            }

            @Override // java.lang.Runnable
            public void run() {
                String strJ = this.f15145p.j();
                if (strJ != null) {
                    LoadUrlBridgeMode.this.f15143a.loadUrl("javascript:" + strJ, false);
                }
            }
        }

        public LoadUrlBridgeMode(d dVar, h hVar) {
            this.f15143a = dVar;
            this.f15144b = hVar;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f15144b.getActivity().runOnUiThread(new a(nativeToJsMessageQueue));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class NoOpBridgeMode extends a {
        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class OnlineEventsBridgeMode extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f15147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f15149c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OnlineEventsBridgeMode.this.f15148b = false;
                OnlineEventsBridgeMode.this.f15149c = true;
                OnlineEventsBridgeMode.this.f15147a.b(true);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class b implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ NativeToJsMessageQueue f15151p;

            b(NativeToJsMessageQueue nativeToJsMessageQueue) {
                this.f15151p = nativeToJsMessageQueue;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f15151p.g()) {
                    return;
                }
                OnlineEventsBridgeMode.this.f15149c = false;
                OnlineEventsBridgeMode.this.f15147a.b(OnlineEventsBridgeMode.this.f15148b);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public interface c {
            void a(Runnable runnable);

            void b(boolean z10);
        }

        public OnlineEventsBridgeMode(c cVar) {
            this.f15147a = cVar;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void notifyOfFlush(NativeToJsMessageQueue nativeToJsMessageQueue, boolean z10) {
            if (!z10 || this.f15149c) {
                return;
            }
            this.f15148b = !this.f15148b;
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f15147a.a(new b(nativeToJsMessageQueue));
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void reset() {
            this.f15147a.a(new a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {
        public void notifyOfFlush(NativeToJsMessageQueue nativeToJsMessageQueue, boolean z10) {
        }

        public abstract void onNativeToJsMessageAvailable(NativeToJsMessageQueue nativeToJsMessageQueue);

        public void reset() {
        }
    }

    private int d(b bVar) {
        int iB = bVar.b();
        return String.valueOf(iB).length() + iB + 1;
    }

    private void e(b bVar) {
        synchronized (this) {
            try {
                if (this.f15138d == null) {
                    q.a("JsMessageQueue", "Dropping Native->JS message due to disabled bridge");
                    return;
                }
                this.f15136b.add(bVar);
                if (!this.f15135a) {
                    this.f15138d.onNativeToJsMessageAvailable(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h(b bVar, StringBuilder sb2) {
        sb2.append(bVar.b());
        sb2.append(' ');
        bVar.e(sb2);
    }

    public void a(a aVar) {
        this.f15137c.add(aVar);
    }

    public void b(String str) {
        e(new b(str));
    }

    public void c(f fVar, String str) {
        if (str == null) {
            q.d("JsMessageQueue", "Got plugin result with no callbackId", new Throwable());
            return;
        }
        boolean z10 = fVar.f() == f.a.NO_RESULT.ordinal();
        boolean zA = fVar.a();
        if (z10 && zA) {
            return;
        }
        e(new b(fVar, str));
    }

    public boolean f() {
        return this.f15138d != null;
    }

    public boolean g() {
        return this.f15136b.isEmpty();
    }

    public String i(boolean z10) {
        int i10;
        synchronized (this) {
            try {
                a aVar = this.f15138d;
                if (aVar == null) {
                    return null;
                }
                aVar.notifyOfFlush(this, z10);
                if (this.f15136b.isEmpty()) {
                    return null;
                }
                Iterator it = this.f15136b.iterator();
                int i11 = 0;
                int i12 = 0;
                while (it.hasNext()) {
                    int iD = d((b) it.next());
                    if (i11 > 0 && (i10 = f15134e) > 0 && i12 + iD > i10) {
                        break;
                    }
                    i12 += iD;
                    i11++;
                }
                StringBuilder sb2 = new StringBuilder(i12);
                for (int i13 = 0; i13 < i11; i13++) {
                    h((b) this.f15136b.removeFirst(), sb2);
                }
                if (!this.f15136b.isEmpty()) {
                    sb2.append('*');
                }
                return sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String j() {
        int i10;
        synchronized (this) {
            try {
                if (this.f15136b.size() == 0) {
                    return null;
                }
                Iterator it = this.f15136b.iterator();
                int i11 = 0;
                int i12 = 0;
                while (it.hasNext()) {
                    int iB = ((b) it.next()).b() + 50;
                    if (i11 > 0 && (i10 = f15134e) > 0 && i12 + iB > i10) {
                        break;
                    }
                    i12 += iB;
                    i11++;
                }
                int i13 = i11 == this.f15136b.size() ? 1 : 0;
                StringBuilder sb2 = new StringBuilder(i12 + (i13 != 0 ? 0 : 100));
                for (int i14 = 0; i14 < i11; i14++) {
                    b bVar = (b) this.f15136b.removeFirst();
                    if (i13 == 0 || i14 + 1 != i11) {
                        sb2.append("try{");
                        bVar.d(sb2);
                        sb2.append("}finally{");
                    } else {
                        bVar.d(sb2);
                    }
                }
                if (i13 == 0) {
                    sb2.append("window.setTimeout(function(){cordova.require('cordova/plugin/android/polling').pollOnce();},0);");
                }
                while (i13 < i11) {
                    sb2.append('}');
                    i13++;
                }
                return sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k() {
        synchronized (this) {
            this.f15136b.clear();
            l(-1);
        }
    }

    public void l(int i10) {
        if (i10 < -1 || i10 >= this.f15137c.size()) {
            q.a("JsMessageQueue", "Invalid NativeToJsBridgeMode: " + i10);
            return;
        }
        a aVar = i10 < 0 ? null : (a) this.f15137c.get(i10);
        if (aVar != this.f15138d) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Set native->JS mode to ");
            sb2.append(aVar == null ? "null" : aVar.getClass().getSimpleName());
            q.a("JsMessageQueue", sb2.toString());
            synchronized (this) {
                try {
                    this.f15138d = aVar;
                    if (aVar != null) {
                        aVar.reset();
                        if (!this.f15135a && !this.f15136b.isEmpty()) {
                            aVar.onNativeToJsMessageAvailable(this);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void m(boolean z10) {
        a aVar;
        if (this.f15135a && z10) {
            q.d("JsMessageQueue", "nested call to setPaused detected.", new Throwable());
        }
        this.f15135a = z10;
        if (z10) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f15136b.isEmpty() && (aVar = this.f15138d) != null) {
                    aVar.onNativeToJsMessageAvailable(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f15153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f f15154b;

        b(String str) {
            str.getClass();
            this.f15153a = str;
            this.f15154b = null;
        }

        static int c(f fVar) {
            switch (fVar.c()) {
                case 1:
                    return fVar.g().length() + 1;
                case 2:
                default:
                    return fVar.b().length();
                case 3:
                    return fVar.b().length() + 1;
                case 4:
                case 5:
                    return 1;
                case 6:
                    return fVar.b().length() + 1;
                case 7:
                    return fVar.b().length() + 1;
                case 8:
                    int length = 1;
                    for (int i10 = 0; i10 < fVar.e(); i10++) {
                        int iC = c(fVar.d(i10));
                        length += String.valueOf(iC).length() + 1 + iC;
                    }
                    return length;
            }
        }

        static void f(StringBuilder sb2, f fVar) {
            switch (fVar.c()) {
                case 1:
                    sb2.append('s');
                    sb2.append(fVar.g());
                    break;
                case 2:
                default:
                    sb2.append(fVar.b());
                    break;
                case 3:
                    sb2.append('n');
                    sb2.append(fVar.b());
                    break;
                case 4:
                    sb2.append(fVar.b().charAt(0));
                    break;
                case 5:
                    sb2.append('N');
                    break;
                case 6:
                    sb2.append('A');
                    sb2.append(fVar.b());
                    break;
                case 7:
                    sb2.append('S');
                    sb2.append(fVar.b());
                    break;
                case 8:
                    sb2.append('M');
                    for (int i10 = 0; i10 < fVar.e(); i10++) {
                        f fVarD = fVar.d(i10);
                        sb2.append(String.valueOf(c(fVarD)));
                        sb2.append(' ');
                        f(sb2, fVarD);
                    }
                    break;
            }
        }

        void a(StringBuilder sb2) {
            int iC = this.f15154b.c();
            if (iC == 5) {
                sb2.append("null");
                return;
            }
            if (iC == 6) {
                sb2.append("cordova.require('cordova/base64').toArrayBuffer('");
                sb2.append(this.f15154b.b());
                sb2.append("')");
                return;
            }
            if (iC == 7) {
                sb2.append("atob('");
                sb2.append(this.f15154b.b());
                sb2.append("')");
            } else {
                if (iC != 8) {
                    sb2.append(this.f15154b.b());
                    return;
                }
                int iE = this.f15154b.e();
                for (int i10 = 0; i10 < iE; i10++) {
                    new b(this.f15154b.d(i10), this.f15153a).a(sb2);
                    if (i10 < iE - 1) {
                        sb2.append(",");
                    }
                }
            }
        }

        int b() {
            f fVar = this.f15154b;
            return fVar == null ? this.f15153a.length() + 1 : String.valueOf(fVar.f()).length() + 3 + this.f15153a.length() + 1 + c(this.f15154b);
        }

        void d(StringBuilder sb2) {
            f fVar = this.f15154b;
            if (fVar == null) {
                sb2.append(this.f15153a);
                return;
            }
            int iF = fVar.f();
            boolean z10 = iF == f.a.OK.ordinal() || iF == f.a.NO_RESULT.ordinal();
            sb2.append("cordova.callbackFromNative('");
            sb2.append(this.f15153a);
            sb2.append("',");
            sb2.append(z10);
            sb2.append(",");
            sb2.append(iF);
            sb2.append(",[");
            a(sb2);
            sb2.append("],");
            sb2.append(this.f15154b.a());
            sb2.append(");");
        }

        void e(StringBuilder sb2) {
            f fVar = this.f15154b;
            if (fVar == null) {
                sb2.append('J');
                sb2.append(this.f15153a);
                return;
            }
            int iF = fVar.f();
            boolean z10 = iF == f.a.NO_RESULT.ordinal();
            boolean z11 = iF == f.a.OK.ordinal();
            boolean zA = this.f15154b.a();
            sb2.append((z10 || z11) ? 'S' : 'F');
            sb2.append(zA ? '1' : '0');
            sb2.append(iF);
            sb2.append(' ');
            sb2.append(this.f15153a);
            sb2.append(' ');
            f(sb2, this.f15154b);
        }

        b(f fVar, String str) {
            if (str != null && fVar != null) {
                this.f15153a = str;
                this.f15154b = fVar;
                return;
            }
            throw null;
        }
    }
}
