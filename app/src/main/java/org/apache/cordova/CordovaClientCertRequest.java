package org.apache.cordova;

import android.webkit.ClientCertRequest;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import xd.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class CordovaClientCertRequest implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ClientCertRequest f15080a;

    public CordovaClientCertRequest(ClientCertRequest clientCertRequest) {
        this.f15080a = clientCertRequest;
    }

    public void cancel() {
        this.f15080a.cancel();
    }

    public String getHost() {
        return this.f15080a.getHost();
    }

    public String[] getKeyTypes() {
        return this.f15080a.getKeyTypes();
    }

    public int getPort() {
        return this.f15080a.getPort();
    }

    public Principal[] getPrincipals() {
        return this.f15080a.getPrincipals();
    }

    public void ignore() {
        this.f15080a.ignore();
    }

    public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
        this.f15080a.proceed(privateKey, x509CertificateArr);
    }
}
