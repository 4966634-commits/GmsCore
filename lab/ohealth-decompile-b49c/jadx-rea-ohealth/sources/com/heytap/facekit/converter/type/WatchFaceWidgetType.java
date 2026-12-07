package com.heytap.facekit.converter.type;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b'\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(¨\u0006)"}, d2 = {"Lcom/heytap/facekit/converter/type/WatchFaceWidgetType;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "NONE", "STATIC_PIC", "ROTATION_PIC", "SELECT_PIC", "FRAME_ANIMATE", "TEXT_BOX", "CIRCLE_PROGRESS", "LINE_PROGRESS", "BESSEL_PROGRESS", "EDIT_WIDGET", "TIME_TEMPLATE", "ROUND", "RECTANGLE", "GROUP_TEXT", "HIDDEN_TAG", "JUMP", "MOVE_ANIMATE", "MINUTE_MOVE", "PARSE_WAY_OTHER", "ARC_TEXT_BOX", "LINE_PIC", "ARC_PIC", "GROUP_PIC", "CUSTOM_SELECT_PIC", "STATE_FRAME_ANIMATE", "FS_ANIMATION", "VJA_ANIMATION", "STYLE_ANIM", "PNG_DELTA_ANIMATION", "CUSTOM_COLOR", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFaceWidgetType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFaceWidgetType.kt\ncom/heytap/facekit/converter/type/WatchFaceWidgetType\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,124:1\n8811#2,2:125\n9071#2,4:127\n*S KotlinDebug\n*F\n+ 1 WatchFaceWidgetType.kt\ncom/heytap/facekit/converter/type/WatchFaceWidgetType\n*L\n114#1:125,2\n114#1:127,4\n*E\n"})
/* loaded from: classes8.dex */
public enum WatchFaceWidgetType {
    NONE(0),
    STATIC_PIC(1),
    ROTATION_PIC(2),
    SELECT_PIC(3),
    FRAME_ANIMATE(4),
    TEXT_BOX(5),
    CIRCLE_PROGRESS(6),
    LINE_PROGRESS(7),
    BESSEL_PROGRESS(8),
    EDIT_WIDGET(9),
    TIME_TEMPLATE(10),
    ROUND(11),
    RECTANGLE(12),
    GROUP_TEXT(13),
    HIDDEN_TAG(14),
    JUMP(15),
    MOVE_ANIMATE(17),
    MINUTE_MOVE(18),
    PARSE_WAY_OTHER(19),
    ARC_TEXT_BOX(20),
    LINE_PIC(21),
    ARC_PIC(22),
    GROUP_PIC(23),
    CUSTOM_SELECT_PIC(24),
    STATE_FRAME_ANIMATE(26),
    FS_ANIMATION(29),
    VJA_ANIMATION(30),
    STYLE_ANIM(31),
    PNG_DELTA_ANIMATION(32),
    CUSTOM_COLOR(33);


    @NotNull
    private static final Map<Integer, WatchFaceWidgetType> VALUE_MAP;
    private final int value;

    static {
        WatchFaceWidgetType[] watchFaceWidgetTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(watchFaceWidgetTypeArrValues.length), 16));
        for (WatchFaceWidgetType watchFaceWidgetType : watchFaceWidgetTypeArrValues) {
            linkedHashMap.put(Integer.valueOf(watchFaceWidgetType.value), watchFaceWidgetType);
        }
        VALUE_MAP = linkedHashMap;
    }

    WatchFaceWidgetType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
