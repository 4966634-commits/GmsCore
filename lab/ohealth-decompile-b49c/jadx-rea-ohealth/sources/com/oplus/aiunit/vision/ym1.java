package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.core.FrameUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "useShMem", "", "setValue", "(Landroid/graphics/Bitmap;Z)I", "shareBitmap", "(Landroid/graphics/Bitmap;ZZ)I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public class ym1 extends i78 {

    @NotNull
    private static final String TAG = "BitmapInputSlot";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym1(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    public final int setValue(@NotNull Bitmap bitmap, boolean useShMem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return setValue(bitmap, useShMem, false);
    }

    public final int setValue(@NotNull Bitmap bitmap, boolean useShMem, boolean shareBitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        cleanExistFrameUnit();
        if (useShMem) {
            setTargetBitmap(bitmap, Boolean.valueOf(shareBitmap));
        } else {
            addFrameUnit(new FrameUnit(bitmap, "input_0"));
        }
        return getErrorCode().value();
    }
}
