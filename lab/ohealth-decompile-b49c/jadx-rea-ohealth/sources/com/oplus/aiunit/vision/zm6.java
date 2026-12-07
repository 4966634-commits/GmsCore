package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;

/* loaded from: classes8.dex */
public interface zm6 {
    Response a(Request request);

    default void b(Request request, zn2 zn2Var) {
        zn2Var.onReceive(a(request));
    }
}
