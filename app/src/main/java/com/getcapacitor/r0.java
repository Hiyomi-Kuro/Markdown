package com.getcapacitor;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum r0 {
    GRANTED("granted"),
    DENIED("denied"),
    PROMPT("prompt"),
    PROMPT_WITH_RATIONALE("prompt-with-rationale");


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f7717p;

    r0(String str) {
        this.f7717p = str;
    }

    public static r0 f(String str) {
        return valueOf(str.toUpperCase(Locale.ROOT).replace('-', '_'));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f7717p;
    }
}
