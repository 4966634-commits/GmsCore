package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.srb;

/* loaded from: classes8.dex */
public class y2a extends srb {
    public String r;
    public int s;

    public static class a extends srb.a<a, y2a> {
        public String r;
        public int s;

        public a(Uri uri) {
            super(uri);
        }

        public y2a v() {
            return new y2a(this);
        }
    }

    public y2a(a aVar) {
        super(aVar);
        this.r = aVar.r;
        this.s = aVar.s;
    }
}
