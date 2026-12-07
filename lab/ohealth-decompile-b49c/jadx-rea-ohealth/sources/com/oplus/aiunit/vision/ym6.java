package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* loaded from: classes7.dex */
public interface ym6 {
    Response a(Request request);

    default void b(Request request, Call$Callback call$Callback) {
        call$Callback.onReceive(a(request));
    }

    String getName();
}
