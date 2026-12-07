package com.oplus.aiunit.vision;

import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;

/* loaded from: classes12.dex */
public interface pb3 extends qq3, r85 {

    public static final class a implements pb3 {
        @Override // com.oplus.aiunit.vision.qq3, com.oplus.aiunit.vision.r85
        public String getMessageEncoding() {
            return "gzip";
        }
    }

    public static final class b implements pb3 {
        public static final pb3 a = new b();

        @Override // com.oplus.aiunit.vision.qq3, com.oplus.aiunit.vision.r85
        public String getMessageEncoding() {
            return ServiceNodeBundleKeys.IDENTITY;
        }
    }
}
