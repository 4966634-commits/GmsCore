package com.oplus.gallery.openapi;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/oplus/gallery/openapi/OpenApiErrorCode;", "", "<init>", "()V", "SUCCESS", "", "ERROR_PERMISSION_DENIED", "ERROR_INPUT_URI_UNREADABLE", "ERROR_UNSUPPORTED_INPUT_TYPE", "ERROR_INVALID_ARGUMENT", "ERROR_IMAGE_MATTING_FAILED", "ERROR_VIDEO_MATTING_FAILED", "ERROR_STROKE_RENDER_FAILED", "ERROR_EXPORT_OR_SAVE_FAILED", "ERROR_NO_SPACE", "ERROR_TASK_NOT_FOUND", "ERROR_TASK_CANCELLED", "ERROR_NETWORK_UNAVAILABLE", "ERROR_CALLBACK_FAILED", "ERROR_SERVICE_DISCONNECTED", "ERROR_TRANSACTION_TOO_LARGE", "libopenapi_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OpenApiErrorCode {
    public static final int ERROR_CALLBACK_FAILED = 213;
    public static final int ERROR_EXPORT_OR_SAVE_FAILED = 208;
    public static final int ERROR_IMAGE_MATTING_FAILED = 205;
    public static final int ERROR_INPUT_URI_UNREADABLE = 202;
    public static final int ERROR_INVALID_ARGUMENT = 204;
    public static final int ERROR_NETWORK_UNAVAILABLE = 212;
    public static final int ERROR_NO_SPACE = 209;
    public static final int ERROR_PERMISSION_DENIED = 201;
    public static final int ERROR_SERVICE_DISCONNECTED = 214;
    public static final int ERROR_STROKE_RENDER_FAILED = 207;
    public static final int ERROR_TASK_CANCELLED = 211;
    public static final int ERROR_TASK_NOT_FOUND = 210;
    public static final int ERROR_TRANSACTION_TOO_LARGE = 215;
    public static final int ERROR_UNSUPPORTED_INPUT_TYPE = 203;
    public static final int ERROR_VIDEO_MATTING_FAILED = 206;

    @NotNull
    public static final OpenApiErrorCode INSTANCE = new OpenApiErrorCode();
    public static final int SUCCESS = 0;

    private OpenApiErrorCode() {
    }
}
