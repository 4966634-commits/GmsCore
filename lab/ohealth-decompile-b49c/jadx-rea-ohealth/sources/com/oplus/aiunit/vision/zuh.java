package com.oplus.aiunit.vision;

import android.os.Process;
import io.grpc.Status;

/* loaded from: classes12.dex */
public final class zuh {
    public static final int a = Process.myUid();

    public class a extends avh {
        @Override // com.oplus.aiunit.vision.avh
        public Status checkAuthorization(int i) {
            return i == zuh.a ? Status.e : Status.l.r("Rejected by (internal-only) security policy");
        }
    }

    public static avh b() {
        return new a();
    }
}
