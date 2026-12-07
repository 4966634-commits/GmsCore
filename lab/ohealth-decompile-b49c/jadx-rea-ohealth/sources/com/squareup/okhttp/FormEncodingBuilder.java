package com.squareup.okhttp;

import com.oplus.aiunit.vision.l22;
import java.io.EOFException;

/* loaded from: classes12.dex */
public final class FormEncodingBuilder {
    private static final MediaType CONTENT_TYPE = MediaType.parse("application/x-www-form-urlencoded");
    private final l22 content = new l22();

    public FormEncodingBuilder add(String str, String str2) throws EOFException {
        if (this.content.getSize() > 0) {
            this.content.u(38);
        }
        HttpUrl.canonicalize(this.content, str, 0, str.length(), okhttp3.HttpUrl.FORM_ENCODE_SET, false, true, true);
        this.content.u(61);
        HttpUrl.canonicalize(this.content, str2, 0, str2.length(), okhttp3.HttpUrl.FORM_ENCODE_SET, false, true, true);
        return this;
    }

    public FormEncodingBuilder addEncoded(String str, String str2) throws EOFException {
        if (this.content.getSize() > 0) {
            this.content.u(38);
        }
        HttpUrl.canonicalize(this.content, str, 0, str.length(), okhttp3.HttpUrl.FORM_ENCODE_SET, true, true, true);
        this.content.u(61);
        HttpUrl.canonicalize(this.content, str2, 0, str2.length(), okhttp3.HttpUrl.FORM_ENCODE_SET, true, true, true);
        return this;
    }

    public RequestBody build() {
        return RequestBody.create(CONTENT_TYPE, this.content.y0());
    }
}
