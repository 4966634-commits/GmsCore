package com.heytap.facekit.api.model.editwidget;

import com.oplus.aiunit.vision.gc4;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\t8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Lcom/heytap/facekit/api/model/editwidget/DataElementTypeOption;", "", "", "attribute", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getAttribute$lib_face_kit_release", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/gc4;", "getCreatorKey-g6fFdFU$lib_face_kit_release", "creatorKey", "KCAL_INDEX", "WORKOUT_INDEX", "STEP_INDEX", "ACTIVITY_INDEX", "PAM_INDEX", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public enum DataElementTypeOption {
    KCAL_INDEX("HEALTH"),
    WORKOUT_INDEX("HEALTH"),
    STEP_INDEX("HEALTH"),
    ACTIVITY_INDEX("HEALTH"),
    PAM_INDEX("HEALTH");


    @NotNull
    private final String attribute;

    DataElementTypeOption(String str) {
        this.attribute = str;
    }

    @NotNull
    /* renamed from: getAttribute$lib_face_kit_release, reason: from getter */
    public final String getAttribute() {
        return this.attribute;
    }

    @NotNull
    /* renamed from: getCreatorKey-g6fFdFU$lib_face_kit_release, reason: not valid java name */
    public final String m4835getCreatorKeyg6fFdFU$lib_face_kit_release() {
        return gc4.a(name());
    }
}
