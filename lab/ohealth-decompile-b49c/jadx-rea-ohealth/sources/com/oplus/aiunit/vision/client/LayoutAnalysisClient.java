package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.layout.LayoutAnalysisDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.result.layout.BoxItem;
import com.oplus.aiunit.vision.result.layout.LayoutAnalysisResult;
import com.oplus.aiunit.vision.ym1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/client/LayoutAnalysisClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "adaptiveFixConfThresholds", "exportIf", "", "Lcom/oplus/aiunit/vision/result/layout/BoxItem;", "getLayoutInfo", "(Landroid/graphics/Bitmap;ZZ)Ljava/util/List;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LayoutAnalysisClient extends k1<ym1, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutAnalysisClient(@NotNull Context context) {
        super(context, new LayoutAnalysisDetector(context), "LayoutAnalysisClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List getLayoutInfo$default(LayoutAnalysisClient layoutAnalysisClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return layoutAnalysisClient.getLayoutInfo(bitmap, z, z2);
    }

    @Nullable
    public final List<BoxItem> getLayoutInfo(@NotNull final Bitmap bitmap, final boolean adaptiveFixConfThresholds, final boolean exportIf) {
        LayoutAnalysisResult layoutAnalysisResultFromJson;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        o1.a(getTAG(), "getLayoutInfo()");
        j78 j78Var = (j78) runAction(new k1.a<j78>() { // from class: com.oplus.aiunit.vision.client.LayoutAnalysisClient$getLayoutInfo$json$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public j78 failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (j78) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public j78 run() {
                i78 i78VarCreateInputSlot = this.a.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                ym1Var.setCustomParam("adaptiveFixConfThresholds", String.valueOf(adaptiveFixConfThresholds));
                ym1Var.setCustomParam("exportIf", String.valueOf(exportIf));
                if (ym1Var.setValue(bitmap, true) != 0) {
                    return null;
                }
                j78 j78VarCreateOutputSlot = this.a.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                this.a.getDetector().process(ym1Var, j78VarCreateOutputSlot);
                return j78VarCreateOutputSlot;
            }
        });
        String jsonResult = j78Var != null ? j78Var.getJsonResult() : null;
        o1.a(getTAG(), "getLayoutInfo = " + jsonResult);
        if (jsonResult == null || (layoutAnalysisResultFromJson = LayoutAnalysisResult.INSTANCE.fromJson(jsonResult)) == null) {
            return null;
        }
        return layoutAnalysisResultFromJson.getGroupRects();
    }
}
