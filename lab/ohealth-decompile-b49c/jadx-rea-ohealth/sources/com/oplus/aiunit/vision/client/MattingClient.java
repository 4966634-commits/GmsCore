package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.MattingDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.aiunit.vision.slot.picture.MattingInputSlot;
import com.oplus.aiunit.vision.slot.picture.MattingOutputSlot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/client/MattingClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "options", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "process", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;)Ljava/util/List;", "mattingResultList", "uhdBitmap", "(Ljava/util/List;Landroid/graphics/Bitmap;)Ljava/util/List;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MattingClient extends k1<MattingInputSlot, MattingOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingClient(@NotNull Context context) {
        super(context, new MattingDetector(context), "MattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List process$default(MattingClient mattingClient, Bitmap bitmap, MattingInputSlot.MattingOptions mattingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            mattingOptions = null;
        }
        return mattingClient.process(bitmap, mattingOptions);
    }

    @JvmOverloads
    @Nullable
    public final List<MattingResult> process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, 2, null);
    }

    @JvmOverloads
    @Nullable
    public final List<MattingResult> process(@NotNull final Bitmap bitmap, @Nullable final MattingInputSlot.MattingOptions options) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (List) runAction(new k1.a<List<? extends MattingResult>>() { // from class: com.oplus.aiunit.vision.client.MattingClient.process.1
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public List<? extends MattingResult> failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (List) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public List<? extends MattingResult> run() {
                i78 i78VarCreateInputSlot = MattingClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                MattingInputSlot mattingInputSlot = (MattingInputSlot) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = MattingClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                MattingOutputSlot mattingOutputSlot = (MattingOutputSlot) j78VarCreateOutputSlot;
                mattingInputSlot.setValue(bitmap, options);
                MattingClient.this.getDetector().process(mattingInputSlot, mattingOutputSlot);
                return mattingOutputSlot.getResult();
            }
        });
    }

    @Nullable
    public final List<MattingResult> process(@NotNull final List<MattingResult> mattingResultList, @NotNull final Bitmap uhdBitmap) {
        Intrinsics.checkNotNullParameter(mattingResultList, "mattingResultList");
        Intrinsics.checkNotNullParameter(uhdBitmap, "uhdBitmap");
        return (List) runAction(new k1.a<List<? extends MattingResult>>() { // from class: com.oplus.aiunit.vision.client.MattingClient.process.2
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public List<? extends MattingResult> failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (List) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public List<? extends MattingResult> run() throws JSONException {
                i78 i78VarCreateInputSlot = MattingClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                MattingInputSlot mattingInputSlot = (MattingInputSlot) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = MattingClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                MattingOutputSlot mattingOutputSlot = (MattingOutputSlot) j78VarCreateOutputSlot;
                mattingInputSlot.setUhdInputs(mattingResultList, uhdBitmap);
                MattingClient.this.getDetector().process(mattingInputSlot, mattingOutputSlot);
                return mattingOutputSlot.getResult();
            }
        });
    }
}
