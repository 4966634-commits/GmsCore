package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.AestheticsDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.slot.picture.ScoreOutputSlot;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/client/AestheticsClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/slot/picture/ScoreOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "useShMem", "", "process", "(Landroid/graphics/Bitmap;Z)F", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AestheticsClient extends k1<ym1, ScoreOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AestheticsClient(@NotNull Context context) {
        super(context, new AestheticsDetector(context), "AestheticsClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ float process$default(AestheticsClient aestheticsClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return aestheticsClient.process(bitmap, z);
    }

    @JvmOverloads
    public final float process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, 2, null);
    }

    @JvmOverloads
    public final float process(@NotNull final Bitmap bitmap, final boolean useShMem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Float f = (Float) runAction(new k1.a<Float>() { // from class: com.oplus.aiunit.vision.client.AestheticsClient.process.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Float failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Float) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @NotNull
            public Float run() {
                float score;
                i78 i78VarCreateInputSlot = AestheticsClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = AestheticsClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                ScoreOutputSlot scoreOutputSlot = (ScoreOutputSlot) j78VarCreateOutputSlot;
                if (ym1Var.setValue(bitmap, useShMem) == 0) {
                    AestheticsClient.this.getDetector().process(ym1Var, scoreOutputSlot);
                    score = scoreOutputSlot.getScore();
                } else {
                    score = 0.0f;
                }
                return Float.valueOf(score);
            }
        });
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }
}
