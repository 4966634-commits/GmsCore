package com.oplus.aiunit.vision.detector.ocr;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.r1;
import com.oplus.aiunit.vision.slot.ocr.OCRTextPreClassifyOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u001d\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OCRTextPreClassifyDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/ocr/OCRTextPreClassifyOutputSlot;", "Landroid/content/Context;", "context", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isSupported", "()Z", "", "getConfigMemoryPool", "()[I", "createInputSlot", "()Lcom/oplus/aiunit/vision/i78;", "createOutputSlot", "()Lcom/oplus/aiunit/vision/slot/ocr/OCRTextPreClassifyOutputSlot;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class OCRTextPreClassifyDetector extends FrameDetector<i78, OCRTextPreClassifyOutputSlot> {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OCRTextPreClassifyDetector(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public i78 createInputSlot() {
        return new i78(this);
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4};
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public boolean isSupported() {
        if (Intrinsics.areEqual(((FrameDetector) this).detectName, "ocr_text_classify_super")) {
            r1.Companion companion = r1.INSTANCE;
            Context mContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            if (!companion.h(mContext, 400003)) {
                o1.n("OCRTextPreClassifyDetector", "isSupported false. AIUnit version is below 400003!");
                return false;
            }
        }
        return super.isSupported();
    }

    public /* synthetic */ OCRTextPreClassifyDetector(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "ocr_text_pre_classify" : str);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public OCRTextPreClassifyOutputSlot createOutputSlot() {
        return new OCRTextPreClassifyOutputSlot(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OCRTextPreClassifyDetector(@NotNull Context context, @Nullable String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
