package com.oplus.aiunit.livephotomatting.request;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.od1;
import java.util.List;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public final class ImageMattingRequest extends od1 {

    @Nullable
    private List<String> imageBackUriList;

    @Nullable
    private String imageUri;

    @Nullable
    private String maskUri;

    @Nullable
    private String sessionId;

    @Nullable
    public final List<String> getImageBackUriList() {
        return this.imageBackUriList;
    }

    @Nullable
    public final String getImageUri() {
        return this.imageUri;
    }

    @Nullable
    public final String getMaskUri() {
        return this.maskUri;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    public final void setImageBackUriList(@Nullable List<String> list) {
        this.imageBackUriList = list;
    }

    public final void setImageUri(@Nullable String str) {
        this.imageUri = str;
    }

    public final void setMaskUri(@Nullable String str) {
        this.maskUri = str;
    }

    public final void setSessionId(@Nullable String str) {
        this.sessionId = str;
    }
}
