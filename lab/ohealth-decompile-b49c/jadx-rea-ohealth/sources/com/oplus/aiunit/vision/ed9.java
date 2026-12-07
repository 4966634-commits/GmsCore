package com.oplus.aiunit.vision;

import com.heytap.epona.Response;

/* loaded from: classes7.dex */
public class ed9 implements y74<Response, com.oplus.epona.Response> {
    @Override // com.oplus.aiunit.vision.y74
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.oplus.epona.Response convert(Response response) throws Throwable {
        if (response.isSuccessful()) {
            return com.oplus.epona.Response.newResponse(response.getBundle());
        }
        try {
            response.checkThrowable(Exception.class);
            return com.oplus.epona.Response.errorResponse(response.getMessage());
        } catch (Exception e) {
            return com.oplus.epona.Response.errorResponse(e);
        }
    }
}
