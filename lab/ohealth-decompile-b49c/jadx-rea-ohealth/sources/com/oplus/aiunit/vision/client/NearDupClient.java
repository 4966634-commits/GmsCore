package com.oplus.aiunit.vision.client;

import android.content.Context;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.NearDupDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.result.picture.DupResult;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.slot.picture.DupOutputSlot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/client/NearDupClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "imageList", "", "featureList", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "options", "Lcom/oplus/aiunit/vision/result/picture/DupResult;", "process", "(Ljava/util/List;Ljava/util/List;Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;)Lcom/oplus/aiunit/vision/result/picture/DupResult;", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "value", "parameters", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "getParameters", "()Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "setParameters", "(Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;)V", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class NearDupClient extends k1<DupInputSlot, DupOutputSlot> {

    @Nullable
    public NearDupDetector.DupParameters a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearDupClient(@NotNull Context context) {
        super(context, new NearDupDetector(context), "NearDupClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DupResult process$default(NearDupClient nearDupClient, List list, List list2, DupInputSlot.DupOptions dupOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            dupOptions = null;
        }
        return nearDupClient.process(list, list2, dupOptions);
    }

    @Nullable
    /* renamed from: getParameters, reason: from getter */
    public final NearDupDetector.DupParameters getA() {
        return this.a;
    }

    @JvmOverloads
    @Nullable
    public final DupResult process(@NotNull List<DupInputSlot.DupImage> imageList) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return process$default(this, imageList, null, null, 6, null);
    }

    public final void setParameters(@Nullable NearDupDetector.DupParameters dupParameters) {
        this.a = dupParameters != null ? NearDupDetector.DupParameters.copy$default(dupParameters, 0.0f, 0, 0, 7, null) : null;
        getDetector().setParameters(this.a);
    }

    @JvmOverloads
    @Nullable
    public final DupResult process(@NotNull List<DupInputSlot.DupImage> imageList, @Nullable List<float[]> list) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return process$default(this, imageList, list, null, 4, null);
    }

    @JvmOverloads
    @Nullable
    public final DupResult process(@NotNull final List<DupInputSlot.DupImage> imageList, @Nullable final List<float[]> featureList, @Nullable final DupInputSlot.DupOptions options) {
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        return (DupResult) runAction(new k1.a<DupResult>() { // from class: com.oplus.aiunit.vision.client.NearDupClient.process.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public DupResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (DupResult) k1.a.C0535a.a(this, errorCode, str);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public DupResult run() {
                i78 i78VarCreateInputSlot = NearDupClient.this.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                DupInputSlot dupInputSlot = (DupInputSlot) i78VarCreateInputSlot;
                j78 j78VarCreateOutputSlot = NearDupClient.this.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                DupOutputSlot dupOutputSlot = (DupOutputSlot) j78VarCreateOutputSlot;
                if (dupInputSlot.setValue(imageList, featureList, options) != 0) {
                    return null;
                }
                NearDupClient.this.getDetector().process(dupInputSlot, dupOutputSlot);
                return dupOutputSlot.getResult();
            }
        });
    }
}
