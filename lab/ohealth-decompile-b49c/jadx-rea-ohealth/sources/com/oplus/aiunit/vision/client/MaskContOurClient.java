package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.MaskContourDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/client/MaskContOurClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "mask", "", "portWidth", "portHeight", "dilatePixel", "", "process", "(Landroid/graphics/Bitmap;III)Ljava/lang/String;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MaskContOurClient extends k1<i78, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskContOurClient(@NotNull Context context) {
        super(context, new MaskContourDetector(context), "MaskContOurClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final String process(@NotNull final Bitmap mask, final int portWidth, final int portHeight, final int dilatePixel) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        return (String) runAction(new k1.a<String>() { // from class: com.oplus.aiunit.vision.client.MaskContOurClient.process.1
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (String) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public String run() {
                i78 i78VarCreateInputSlot = MaskContOurClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                j78 j78VarCreateOutputSlot = MaskContOurClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                i78VarCreateInputSlot.setTargetBitmap(mask, "mask", Boolean.TRUE);
                i78VarCreateInputSlot.setCustomParam("width", String.valueOf(portWidth));
                i78VarCreateInputSlot.setCustomParam(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, String.valueOf(portHeight));
                i78VarCreateInputSlot.setCustomParam("dilatePixel", String.valueOf(dilatePixel));
                MaskContOurClient.this.getDetector().process(i78VarCreateInputSlot, j78VarCreateOutputSlot);
                String jsonResult = j78VarCreateOutputSlot.getJsonResult();
                o1.a(MaskContOurClient.this.getTAG(), "jsonStr = " + jsonResult);
                return jsonResult;
            }
        });
    }
}
