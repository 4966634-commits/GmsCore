package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/app/Activity;", "Lcom/oplus/aiunit/vision/lrn;", "b", "(Landroid/app/Activity;)Lcom/oplus/aiunit/vision/lrn;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/app/Activity;)Ljava/lang/String;", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class hs {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final String a(@NotNull Activity name) {
        Intrinsics.checkParameterIsNotNull(name, "$this$name");
        if (name instanceof hrn) {
            String strB = ((hrn) name).b();
            Intrinsics.checkExpressionValueIsNotNull(strB, "this.screenName");
            return strB;
        }
        String name2 = name.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "this.javaClass.name");
        return name2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final lrn b(@NotNull Activity screenProperties) {
        Intrinsics.checkParameterIsNotNull(screenProperties, "$this$screenProperties");
        if (screenProperties instanceof hrn) {
            return ((hrn) screenProperties).a();
        }
        return null;
    }
}
