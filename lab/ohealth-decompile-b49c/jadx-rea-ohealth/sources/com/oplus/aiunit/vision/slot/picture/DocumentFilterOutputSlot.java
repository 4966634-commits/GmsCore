package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.vision.data.DocumentFilterResult;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DocumentFilterOutputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "", "errorCode", "Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "getResult", "(I)Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DocumentFilterOutputSlot extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentFilterOutputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @Nullable
    public final DocumentFilterResult getResult(int errorCode) {
        DocumentFilterResult documentFilterResultFromJson = DocumentFilterResult.INSTANCE.fromJson(errorCode);
        if (documentFilterResultFromJson == null) {
            return null;
        }
        documentFilterResultFromJson.setBitmap(getBitmap("filter_result"));
        return documentFilterResultFromJson;
    }
}
