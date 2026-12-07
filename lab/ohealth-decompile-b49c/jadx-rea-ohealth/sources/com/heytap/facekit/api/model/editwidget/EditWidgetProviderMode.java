package com.heytap.facekit.api.model.editwidget;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b(\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006,"}, d2 = {"Lcom/heytap/facekit/api/model/editwidget/EditWidgetProviderMode;", "", "", "value", "", "label", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getValue", "()I", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SMALL", "MID", "LARGE", "DATA", "STRIP_LEFT", "STRIP_CENTER", "STRIP_RIGHT", "ARC_UP_LEFT", "ARC_UP_CENTER", "ARC_UP_RIGHT", "ARC_DOWN_LEFT", "ARC_DOWN_CENTER", "ARC_DOWN_RIGHT", "ROUND_ARC_UP_LEFT", "ROUND_ARC_UP_RIGHT", "ROUND_ARC_DOWN_LEFT", "ROUND_ARC_DOWN_RIGHT", "ROUND_ARC_UP", "ROUND_ARC_DOWN", "ROUND_ARC_LEFT", "ROUND_ARC_RIGHT", "ROUND_ARC_UP_LARGE", "ROUND_ARC_DOWN_LARGE", "ROUND_ARC_LEFT_LARGE", "ROUND_ARC_RIGHT_LARGE", "LARGE2", "BOX", "CUSTOM_CIRCLE", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public enum EditWidgetProviderMode {
    SMALL(0, "小widget"),
    MID(1, "中widget"),
    LARGE(2, "大widget"),
    DATA(3, "数据"),
    STRIP_LEFT(4, "小长条widget--左"),
    STRIP_CENTER(5, "小长条widget--居中"),
    STRIP_RIGHT(6, "小长条widget--右"),
    ARC_UP_LEFT(7, "弧形widget--左上"),
    ARC_UP_CENTER(8, "弧形widget--上居中"),
    ARC_UP_RIGHT(9, "弧形widget--右上"),
    ARC_DOWN_LEFT(10, "弧形widget--左下"),
    ARC_DOWN_CENTER(11, "弧形widget--下居中"),
    ARC_DOWN_RIGHT(12, "弧形widget--右下"),
    ROUND_ARC_UP_LEFT(13, "圆表弧形widget--左上"),
    ROUND_ARC_UP_RIGHT(14, "圆表弧形widget--右上"),
    ROUND_ARC_DOWN_LEFT(15, "圆表弧形widget--左下"),
    ROUND_ARC_DOWN_RIGHT(16, "圆表弧形widget--右下"),
    ROUND_ARC_UP(17, "圆表弧形widget--正上"),
    ROUND_ARC_DOWN(18, "圆表弧形widget--正下"),
    ROUND_ARC_LEFT(19, "圆表弧形widget--正左"),
    ROUND_ARC_RIGHT(20, "圆表弧形widget--正右"),
    ROUND_ARC_UP_LARGE(21, "圆表弧形大widget--正上"),
    ROUND_ARC_DOWN_LARGE(22, "圆表弧形大widget--正下"),
    ROUND_ARC_LEFT_LARGE(23, "圆表弧形大widget--正左"),
    ROUND_ARC_RIGHT_LARGE(24, "圆表弧形大widget--正右"),
    LARGE2(25, "LARGE2 widget"),
    BOX(26, "BOX widget"),
    CUSTOM_CIRCLE(100, "表盘自定义widget");


    @NotNull
    private final String label;
    private final int value;

    EditWidgetProviderMode(int i, String str) {
        this.value = i;
        this.label = str;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getValue() {
        return this.value;
    }
}
