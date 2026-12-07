package com.oplus.gallery.openapi.stroke;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/oplus/gallery/openapi/stroke/ExtStrokeApi;", "", "<init>", "()V", "ACTION_EXTERNAL_OPEN_SERVICE_STROKE", "", "CAPABILITY_EXTERNAL_STROKE", "CAPABILITY_LIVE_CONTENT_EDIT", "CAPABILITY_LIVE_STICKER", "STROKE_STYLE_SOLID_STATIC", "", "STROKE_STYLE_DASHED_STATIC", "STROKE_STYLE_HAND_DRAWN_STATIC", "STROKE_STYLE_SOLID_DYNAMIC", "STROKE_STYLE_DASHED_DYNAMIC", "STROKE_STYLE_HAND_DRAWN_DYNAMIC", "STROKE_CAP_BUTT", "STROKE_CAP_ROUND", "STROKE_CAP_SQUARE", "STROKE_INPUT_TYPE_STATIC", "STROKE_INPUT_TYPE_VIDEO", "STROKE_INPUT_TYPE_LIVE", "MAX_CONTOUR_SUBJECTS", "MAX_CONTOUR_POINTS_PER_SUBJECT", "isDynamicStrokeStyle", "", "style", "isStaticStrokeStyle", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ExtStrokeApi {

    @NotNull
    public static final String ACTION_EXTERNAL_OPEN_SERVICE_STROKE = "com.oplus.gallery.action.EXTERNAL_OPEN_SERVICE_STROKE";

    @NotNull
    public static final String CAPABILITY_EXTERNAL_STROKE = "ExternalStroke";

    @NotNull
    public static final String CAPABILITY_LIVE_CONTENT_EDIT = "LiveContentEdit";

    @NotNull
    public static final String CAPABILITY_LIVE_STICKER = "LiveSticker";

    @NotNull
    public static final ExtStrokeApi INSTANCE = new ExtStrokeApi();
    public static final int MAX_CONTOUR_POINTS_PER_SUBJECT = 8000;
    public static final int MAX_CONTOUR_SUBJECTS = 6;
    public static final int STROKE_CAP_BUTT = 0;
    public static final int STROKE_CAP_ROUND = 1;
    public static final int STROKE_CAP_SQUARE = 2;
    public static final int STROKE_INPUT_TYPE_LIVE = 2;
    public static final int STROKE_INPUT_TYPE_STATIC = 0;
    public static final int STROKE_INPUT_TYPE_VIDEO = 1;
    public static final int STROKE_STYLE_DASHED_DYNAMIC = 5;
    public static final int STROKE_STYLE_DASHED_STATIC = 2;
    public static final int STROKE_STYLE_HAND_DRAWN_DYNAMIC = 6;
    public static final int STROKE_STYLE_HAND_DRAWN_STATIC = 3;
    public static final int STROKE_STYLE_SOLID_DYNAMIC = 4;
    public static final int STROKE_STYLE_SOLID_STATIC = 1;

    private ExtStrokeApi() {
    }

    public final boolean isDynamicStrokeStyle(int style) {
        return style == 4 || style == 5 || style == 6;
    }

    public final boolean isStaticStrokeStyle(int style) {
        return style == 1 || style == 2 || style == 3;
    }
}
