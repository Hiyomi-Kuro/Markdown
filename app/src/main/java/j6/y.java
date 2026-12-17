package j6;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WebViewProviderBoundaryInterface f12895a;

    public y(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f12895a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, i6.f.a aVar) {
        this.f12895a.addWebMessageListener(str, strArr, zd.a.c(new u(aVar)));
    }
}
