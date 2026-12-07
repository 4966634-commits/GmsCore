package com.oplus.aiunit.vision;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes3.dex */
public final class e2r extends r1r {
    @Override // com.oplus.aiunit.vision.r1r
    public final URLConnection b(URL url, String str) throws IOException {
        return url.openConnection();
    }

    public e2r() {
    }
}
