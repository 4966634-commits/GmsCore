package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/zl0;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/xl0;", "current", "", "initialFingerprint", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xl0;Ljava/lang/String;)Lcom/oplus/aiunit/vision/xl0;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class zl0 {

    @NotNull
    public static final zl0 a = new zl0();

    @NotNull
    public final ApplyBiSnapshot a(@NotNull ApplyBiSnapshot current, @Nullable String initialFingerprint) {
        Intrinsics.checkNotNullParameter(current, "current");
        return current.a((65527 & 1) != 0 ? current.dialType : 0, (65527 & 2) != 0 ? current.groupName : 0, (65527 & 4) != 0 ? current.templateId : null, (65527 & 8) != 0 ? current.isEdit : ((initialFingerprint == null || Intrinsics.areEqual(current.c(), initialFingerprint)) ? 0 : 1) ^ 1, (65527 & 16) != 0 ? current.featureEditor : null, (65527 & 32) != 0 ? current.timeBean : null, (65527 & 64) != 0 ? current.timeColor : null, (65527 & 128) != 0 ? current.imageEditor : null, (65527 & 256) != 0 ? current.imageEditorSwitch : null, (65527 & 512) != 0 ? current.photoBean : null, (65527 & 1024) != 0 ? current.backgroundColor : null, (65527 & 2048) != 0 ? current.imgCount : null, (65527 & 4096) != 0 ? current.dataMatching : null, (65527 & 8192) != 0 ? current.imgType : null, (65527 & 16384) != 0 ? current.componentsPosition : null, (65527 & 32768) != 0 ? current.components : null);
    }
}
