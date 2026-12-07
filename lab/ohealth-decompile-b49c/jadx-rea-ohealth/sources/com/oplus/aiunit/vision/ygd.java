package com.oplus.aiunit.vision;

import android.webkit.WebView;
import java.util.Objects;

/* loaded from: classes8.dex */
public class ygd extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 8;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public String getTag() {
        return "OnceProcessInitializer";
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        c22.a(this.mApplication);
        WebView.setDataDirectorySuffix(Objects.toString(c0f.a(), ":once"));
    }
}
