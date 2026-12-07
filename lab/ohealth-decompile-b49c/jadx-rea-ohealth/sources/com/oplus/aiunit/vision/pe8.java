package com.oplus.aiunit.vision;

import android.view.Display;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pe8;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/Function0;", "block", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "Landroid/view/Display;", "getPreviewDisplay", "()Landroid/view/Display;", "previewDisplay", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface pe8 {
    void a();

    @Nullable
    Display getPreviewDisplay();

    void i(@NotNull Function0<Unit> block);
}
