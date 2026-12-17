package org.apache.cordova;

import android.content.Context;
import org.xmlpull.v1.XmlPullParser;
import xd.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class AllowListPlugin extends org.apache.cordova.b {
    public static final String PLUGIN_NAME = "CordovaAllowListPlugin";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private xd.a f15075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private xd.a f15076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private xd.a f15077e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends xd.d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private l f15078j;

        private b() {
            this.f15078j = new l();
        }

        @Override // xd.d
        public void c(XmlPullParser xmlPullParser) {
        }

        @Override // xd.d
        public void d(XmlPullParser xmlPullParser) {
            String attributeValue;
            String name = xmlPullParser.getName();
            boolean z10 = false;
            if (name.equals("content")) {
                AllowListPlugin.this.f15075c.a(xmlPullParser.getAttributeValue(null, "src"), false);
                return;
            }
            if (name.equals("allow-navigation")) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "href");
                if (!"*".equals(attributeValue2)) {
                    AllowListPlugin.this.f15075c.a(attributeValue2, false);
                    return;
                }
                AllowListPlugin.this.f15075c.a("http://*/*", false);
                AllowListPlugin.this.f15075c.a("https://*/*", false);
                AllowListPlugin.this.f15075c.a("data:*", false);
                return;
            }
            if (name.equals("allow-intent")) {
                AllowListPlugin.this.f15076d.a(xmlPullParser.getAttributeValue(null, "href"), false);
                return;
            }
            if (!name.equals("access") || (attributeValue = xmlPullParser.getAttributeValue(null, "origin")) == null) {
                return;
            }
            if ("*".equals(attributeValue)) {
                AllowListPlugin.this.f15077e.a("http://*/*", false);
                AllowListPlugin.this.f15077e.a("https://*/*", false);
                return;
            }
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "subdomains");
            xd.a aVar = AllowListPlugin.this.f15077e;
            if (attributeValue3 != null && attributeValue3.compareToIgnoreCase("true") == 0) {
                z10 = true;
            }
            aVar.a(attributeValue, z10);
        }
    }

    public AllowListPlugin() {
    }

    public xd.a getAllowedIntents() {
        return this.f15076d;
    }

    public xd.a getAllowedNavigations() {
        return this.f15075c;
    }

    public xd.a getAllowedRequests() {
        return this.f15077e;
    }

    @Override // org.apache.cordova.b
    public void pluginInitialize() {
        if (this.f15075c == null) {
            this.f15075c = new xd.a();
            this.f15076d = new xd.a();
            this.f15077e = new xd.a();
            new b().e(this.webView.getContext());
        }
    }

    public void setAllowedIntents(xd.a aVar) {
        this.f15076d = aVar;
    }

    public void setAllowedNavigations(xd.a aVar) {
        this.f15075c = aVar;
    }

    public void setAllowedRequests(xd.a aVar) {
        this.f15077e = aVar;
    }

    @Override // org.apache.cordova.b
    public Boolean shouldAllowNavigation(String str) {
        if (this.f15075c.b(str)) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // org.apache.cordova.b
    public Boolean shouldAllowRequest(String str) {
        Boolean bool = Boolean.TRUE;
        if (bool.equals(shouldAllowNavigation(str)) || this.f15077e.b(str)) {
            return bool;
        }
        return null;
    }

    @Override // org.apache.cordova.b
    public Boolean shouldOpenExternalUrl(String str) {
        if (this.f15076d.b(str)) {
            return Boolean.TRUE;
        }
        return null;
    }

    public AllowListPlugin(Context context) {
        this(new xd.a(), new xd.a(), null);
        new b().e(context);
    }

    public AllowListPlugin(XmlPullParser xmlPullParser) {
        this(new xd.a(), new xd.a(), null);
        new b().f(xmlPullParser);
    }

    public AllowListPlugin(xd.a aVar, xd.a aVar2, xd.a aVar3) {
        if (aVar3 == null) {
            aVar3 = new xd.a();
            aVar3.a("file:///*", false);
            aVar3.a("data:*", false);
        }
        this.f15075c = aVar;
        this.f15076d = aVar2;
        this.f15077e = aVar3;
    }
}
