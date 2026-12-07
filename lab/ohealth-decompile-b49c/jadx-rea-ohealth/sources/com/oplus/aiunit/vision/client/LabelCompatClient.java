package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.LabelDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.result.picture.LabelResult;
import com.oplus.aiunit.vision.slot.picture.LabelOutputSlot;
import com.oplus.aiunit.vision.u9o;
import com.oplus.aiunit.vision.ym1;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.ClassifyLabel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/client/LabelCompatClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/slot/picture/LabelOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "checkSupported", "()Z", "Landroid/graphics/Bitmap;", "bitmap", "isCompat", "useShMem", "", "Lcom/oplus/aiunit/vision/result/picture/LabelResult;", "process", "(Landroid/graphics/Bitmap;ZZ)Ljava/util/List;", "compatSupported", "Z", "Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLabelCompatClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelCompatClient.kt\ncom/oplus/aiunit/vision/client/LabelCompatClient\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,77:1\n13309#2,2:78\n*S KotlinDebug\n*F\n+ 1 LabelCompatClient.kt\ncom/oplus/aiunit/vision/client/LabelCompatClient\n*L\n68#1:78,2\n*E\n"})
/* loaded from: classes11.dex */
public final class LabelCompatClient extends k1<ym1, LabelOutputSlot> {

    @NotNull
    public final Lazy a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LabelCompatClient(@NotNull final Context context) {
        super(context, new LabelDetector(context), "LabelCompatClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt.lazy(new Function0<OcrClient>() { // from class: com.oplus.aiunit.vision.client.LabelCompatClient$ocrClient$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClientF = OcrClient.f();
                ocrClientF.g(context);
                ocrClientF.l(ocrClientF.e() != -1 ? 2 | ocrClientF.e() : 2);
                return ocrClientF;
            }
        });
        this.b = u9o.b(context) != null;
    }

    public static /* synthetic */ List process$default(LabelCompatClient labelCompatClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return labelCompatClient.process(bitmap, z, z2);
    }

    @Override // com.oplus.aiunit.vision.k1
    public boolean checkSupported() {
        return super.checkSupported() || this.b;
    }

    @JvmOverloads
    @Nullable
    public final List<LabelResult> process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, false, 6, null);
    }

    @JvmOverloads
    @Nullable
    public final List<LabelResult> process(@NotNull Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, z, false, 4, null);
    }

    @JvmOverloads
    @Nullable
    public final List<LabelResult> process(@NotNull final Bitmap bitmap, boolean isCompat, final boolean useShMem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (isSupported()) {
            return (List) runAction(new k1.a<List<? extends LabelResult>>() { // from class: com.oplus.aiunit.vision.client.LabelCompatClient.process.1
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public List<? extends LabelResult> failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (List) k1.a.C0535a.a(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public List<? extends LabelResult> run() {
                    i78 i78VarCreateInputSlot = LabelCompatClient.this.getDetector().createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                    ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                    j78 j78VarCreateOutputSlot = LabelCompatClient.this.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                    LabelOutputSlot labelOutputSlot = (LabelOutputSlot) j78VarCreateOutputSlot;
                    if (ym1Var.setValue(bitmap, useShMem) != 0) {
                        return null;
                    }
                    LabelCompatClient.this.getDetector().process(ym1Var, labelOutputSlot);
                    return labelOutputSlot.getResult();
                }
            });
        }
        if (!isCompat || !this.b) {
            return null;
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ClassifyLabel[] classifyLabelArrD = ((OcrClient) value).d(bitmap);
        if (classifyLabelArrD == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ClassifyLabel classifyLabel : classifyLabelArrD) {
            int i = classifyLabel.mId;
            float f = classifyLabel.mScore;
            String str = classifyLabel.mLabel;
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            arrayList.add(new LabelResult(i, f, str, null, 8, null));
        }
        return arrayList;
    }
}
