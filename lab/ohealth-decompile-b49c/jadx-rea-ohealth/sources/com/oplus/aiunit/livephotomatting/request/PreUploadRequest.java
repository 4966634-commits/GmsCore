package com.oplus.aiunit.livephotomatting.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.od1;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class PreUploadRequest extends od1 {

    @Nullable
    private String uri;

    @Nullable
    public final String getUri() {
        return this.uri;
    }

    public final void setUri(@Nullable String str) {
        this.uri = str;
    }
}
