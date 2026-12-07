package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B+\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/vision/ym1;", "I", "Lcom/oplus/aiunit/vision/j78;", UserInfo.SEX_OTHER, "Lcom/oplus/aiunit/vision/k1;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/core/base/FrameDetector;", "detector", "", "tag", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/core/base/FrameDetector;Ljava/lang/String;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "useShMem", "processInner", "(Landroid/graphics/Bitmap;Z)Lcom/oplus/aiunit/vision/j78;", "processEngine", "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/j78;", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public class VisionClient<I extends ym1, O extends j78> extends k1<I, O> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisionClient(@NotNull Context context, @NotNull FrameDetector<I, O> detector, @NotNull String tag) {
        super(context, detector, tag);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public static /* synthetic */ j78 processInner$default(VisionClient visionClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processInner");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return visionClient.processInner(bitmap, z);
    }

    @Nullable
    public final O processEngine(@NotNull final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (O) runAction(new k1.a<O>(this) { // from class: com.oplus.aiunit.vision.client.VisionClient.processEngine.1
            public final /* synthetic */ VisionClient<I, O> a;

            {
                this.a = this;
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public O failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (O) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public O run() {
                i78 i78VarCreateInputSlot = this.a.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                if (ym1Var.setTargetBitmap(bitmap) != 0) {
                    return null;
                }
                O o = (O) this.a.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(o, "createOutputSlot(...)");
                this.a.getDetector().process(ym1Var, o);
                return o;
            }
        });
    }

    @Nullable
    public final O processInner(@NotNull final Bitmap bitmap, final boolean useShMem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (O) runAction(new k1.a<O>(this) { // from class: com.oplus.aiunit.vision.client.VisionClient.processInner.1
            public final /* synthetic */ VisionClient<I, O> a;

            {
                this.a = this;
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public O failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                return (O) k1.a.C0535a.a(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.vision.k1.a
            @Nullable
            public O run() {
                i78 i78VarCreateInputSlot = this.a.getDetector().createInputSlot();
                Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                if (ym1Var.setValue(bitmap, useShMem) != 0) {
                    return null;
                }
                O o = (O) this.a.getDetector().createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(o, "createOutputSlot(...)");
                this.a.getDetector().process(ym1Var, o);
                return o;
            }
        });
    }
}
