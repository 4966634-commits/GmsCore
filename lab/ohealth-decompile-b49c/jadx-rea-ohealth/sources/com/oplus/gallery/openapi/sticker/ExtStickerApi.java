package com.oplus.gallery.openapi.sticker;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/openapi/sticker/ExtStickerApi;", "", "<init>", "()V", "ACTION_EXTERNAL_OPEN_SERVICE_STICKER", "", "CAPABILITY_STICKER_LIST", "DEFAULT_QUERY_LIMIT", "", "MAX_QUERY_LIMIT", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ExtStickerApi {

    @NotNull
    public static final String ACTION_EXTERNAL_OPEN_SERVICE_STICKER = "com.oplus.gallery.action.EXTERNAL_OPEN_SERVICE_STICKER";

    @NotNull
    public static final String CAPABILITY_STICKER_LIST = "StickerList";
    public static final int DEFAULT_QUERY_LIMIT = 100;

    @NotNull
    public static final ExtStickerApi INSTANCE = new ExtStickerApi();
    public static final int MAX_QUERY_LIMIT = 200;

    private ExtStickerApi() {
    }
}
