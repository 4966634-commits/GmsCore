package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.oplus.epona.Request;

/* loaded from: classes7.dex */
public class cod implements y74<Request, com.heytap.epona.Request> {
    @Override // com.oplus.aiunit.vision.y74
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.heytap.epona.Request convert(Request request) {
        com.heytap.epona.Request requestA = new Request.b().c(request.getComponentName()).b(request.getActionName()).a();
        requestA.putBundle(request.getBundle());
        return requestA;
    }
}
