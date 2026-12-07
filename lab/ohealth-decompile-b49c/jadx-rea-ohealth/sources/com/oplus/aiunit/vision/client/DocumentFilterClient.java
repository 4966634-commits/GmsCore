package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.data.DocumentFilterResult;
import com.oplus.aiunit.vision.detector.picture.DocumentFilterDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.slot.picture.DocumentFilterOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/client/DocumentFilterClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/picture/DocumentFilterOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "getJsonResult", "()Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmap", "", "type", "Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "processStage", "(Landroid/graphics/Bitmap;I)Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "jsonResult", "Ljava/lang/String;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DocumentFilterClient extends k1<i78, DocumentFilterOutputSlot> {

    @NotNull
    public String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentFilterClient(@NotNull Context context) {
        super(context, new DocumentFilterDetector(context), "DocumentFilter_Client");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
    }

    @NotNull
    /* renamed from: getJsonResult, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @Nullable
    public final DocumentFilterResult processStage(@NotNull final Bitmap bitmap, final int type) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (DocumentFilterResult) runAction(new k1.a<DocumentFilterResult>() { // from class: com.oplus.aiunit.vision.client.DocumentFilterClient.processStage.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public DocumentFilterResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (DocumentFilterResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public DocumentFilterResult run() {
                i78 i78VarCreateInputSlot = DocumentFilterClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                j78 j78VarCreateOutputSlot = DocumentFilterClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                DocumentFilterOutputSlot documentFilterOutputSlot = (DocumentFilterOutputSlot) j78VarCreateOutputSlot;
                i78VarCreateInputSlot.setTargetBitmap(bitmap);
                i78VarCreateInputSlot.setCustomParam("type", String.valueOf(type));
                o1.a(DocumentFilterClient.this.getTAG(), "type: " + type);
                ErrorCode errorCodeProcess = DocumentFilterClient.this.getDetector().process(i78VarCreateInputSlot, documentFilterOutputSlot);
                DocumentFilterClient.this.a = "DocumentFilterClient process success";
                return documentFilterOutputSlot.getResult(errorCodeProcess.value());
            }
        });
    }
}
