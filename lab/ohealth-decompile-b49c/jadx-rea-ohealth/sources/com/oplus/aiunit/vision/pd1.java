package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class pd1 {

    @Nullable
    private transient Bitmap bitmap;

    @Nullable
    private Map<String, ? extends Object> extension;

    @NotNull
    private String requestId = "";
    private int timeout = 30000;

    @Nullable
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    public final Map<String, Object> getExtension() {
        return this.extension;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public final int getTimeout() {
        return this.timeout;
    }

    public final void setBitmap(@Nullable Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setExtension(@Nullable Map<String, ? extends Object> map) {
        this.extension = map;
    }

    public final void setRequestId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setTimeout(int i) {
        this.timeout = i;
    }
}
