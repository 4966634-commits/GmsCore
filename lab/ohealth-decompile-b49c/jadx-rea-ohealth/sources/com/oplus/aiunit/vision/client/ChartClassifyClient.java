package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.doc.ChartClassifyDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/client/ChartClassifyClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "process", "(Landroid/graphics/Bitmap;)Ljava/lang/Boolean;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ChartClassifyClient extends k1<ym1, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartClassifyClient(@NotNull Context context) {
        super(context, new ChartClassifyDetector(context), "ChartClassifyClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Boolean process(@NotNull final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        o1.a(getTAG(), "process()");
        return (Boolean) runAction(new k1.a<Boolean>() { // from class: com.oplus.aiunit.vision.client.ChartClassifyClient.process.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Boolean failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (Boolean) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public Boolean run() {
                ParamPackage paramPackage;
                i78 i78VarCreateInputSlot = ChartClassifyClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                Boolean boolValueOf = null;
                if (ym1Var.setValue(bitmap, true, true) == 0) {
                    j78 j78VarCreateOutputSlot = ChartClassifyClient.this.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                    ChartClassifyClient.this.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                    FramePackage framePackage = j78VarCreateOutputSlot.getFramePackage();
                    if (framePackage != null && (paramPackage = framePackage.getParamPackage()) != null) {
                        boolValueOf = Boolean.valueOf(paramPackage.getParamBoolean("result_data"));
                    }
                    o1.a(ChartClassifyClient.this.getTAG(), "process() result = " + boolValueOf);
                }
                return boolValueOf;
            }
        });
    }
}
