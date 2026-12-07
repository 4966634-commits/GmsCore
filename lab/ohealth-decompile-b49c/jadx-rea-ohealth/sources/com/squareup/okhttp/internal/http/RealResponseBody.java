package com.squareup.okhttp.internal.http;

import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.oplus.aiunit.vision.y22;
import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.ResponseBody;

/* loaded from: classes12.dex */
public final class RealResponseBody extends ResponseBody {
    private final Headers headers;
    private final y22 source;

    public RealResponseBody(Headers headers, y22 y22Var) {
        this.headers = headers;
        this.source = y22Var;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public long contentLength() {
        return OkHeaders.contentLength(this.headers);
    }

    @Override // com.squareup.okhttp.ResponseBody
    public MediaType contentType() {
        String str = this.headers.get(FileSyncModel.ContentTypeHeader);
        if (str != null) {
            return MediaType.parse(str);
        }
        return null;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public y22 source() {
        return this.source;
    }
}
