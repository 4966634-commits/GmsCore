package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.SubjectDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.k1;
import com.oplus.aiunit.vision.result.classify.SubjectResult;
import com.oplus.aiunit.vision.slot.picture.SubjectOutputSlot;
import com.oplus.aiunit.vision.u9o;
import com.oplus.aiunit.vision.ym1;
import com.oplus.ocrclient.OcrClient;
import com.oplus.ocrservice.DetResult;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/client/SubjectCompatClient;", "Lcom/oplus/aiunit/vision/k1;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/slot/picture/SubjectOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "checkSupported", "()Z", "Landroid/graphics/Bitmap;", "bitmap", "isCompat", "useShMem", "Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "process", "(Landroid/graphics/Bitmap;ZZ)Lcom/oplus/aiunit/vision/result/classify/SubjectResult;", "compatSupported", "Z", "Lcom/oplus/ocrclient/OcrClient;", "ocrClient$delegate", "Lkotlin/Lazy;", "getOcrClient", "()Lcom/oplus/ocrclient/OcrClient;", "ocrClient", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SubjectCompatClient extends k1<ym1, SubjectOutputSlot> {

    @NotNull
    public final Lazy a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubjectCompatClient(@NotNull final Context context) {
        super(context, new SubjectDetector(context), "SubjectCompatClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt.lazy(new Function0<OcrClient>() { // from class: com.oplus.aiunit.vision.client.SubjectCompatClient$ocrClient$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final OcrClient invoke() {
                OcrClient ocrClientF = OcrClient.f();
                ocrClientF.g(context);
                ocrClientF.l(ocrClientF.e() != -1 ? 8 | ocrClientF.e() : 8);
                return ocrClientF;
            }
        });
        this.b = u9o.e(context);
    }

    public static /* synthetic */ SubjectResult process$default(SubjectCompatClient subjectCompatClient, Bitmap bitmap, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return subjectCompatClient.process(bitmap, z, z2);
    }

    @Override // com.oplus.aiunit.vision.k1
    public boolean checkSupported() {
        return super.checkSupported() || this.b;
    }

    @JvmOverloads
    @Nullable
    public final SubjectResult process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, false, 6, null);
    }

    @JvmOverloads
    @Nullable
    public final SubjectResult process(@NotNull Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, z, false, 4, null);
    }

    @JvmOverloads
    @Nullable
    public final SubjectResult process(@NotNull final Bitmap bitmap, boolean isCompat, final boolean useShMem) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (isSupported()) {
            return (SubjectResult) runAction(new k1.a<SubjectResult>() { // from class: com.oplus.aiunit.vision.client.SubjectCompatClient.process.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public SubjectResult failure(@NotNull ErrorCode errorCode, @NotNull String str) {
                    return (SubjectResult) k1.a.C0535a.a(this, errorCode, str);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.oplus.aiunit.vision.k1.a
                @Nullable
                public SubjectResult run() {
                    i78 i78VarCreateInputSlot = SubjectCompatClient.this.getDetector().createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(i78VarCreateInputSlot, "createInputSlot(...)");
                    ym1 ym1Var = (ym1) i78VarCreateInputSlot;
                    j78 j78VarCreateOutputSlot = SubjectCompatClient.this.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(j78VarCreateOutputSlot, "createOutputSlot(...)");
                    SubjectOutputSlot subjectOutputSlot = (SubjectOutputSlot) j78VarCreateOutputSlot;
                    if (ym1Var.setValue(bitmap, useShMem) != 0) {
                        return null;
                    }
                    SubjectCompatClient.this.getDetector().process(ym1Var, subjectOutputSlot);
                    return subjectOutputSlot.getResult();
                }
            });
        }
        if (!isCompat || !this.b) {
            return null;
        }
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        DetResult detResultK = ((OcrClient) value).k(bitmap);
        if (detResultK != null) {
            return new SubjectResult(detResultK.getmObjectCls(), detResultK.getmConf(), detResultK.getmLeft(), detResultK.getmTop(), detResultK.getmRight(), detResultK.getmBottom(), detResultK.getmImageWidth(), detResultK.getmImageHeight(), detResultK.getmCls(), detResultK.getmArea(), detResultK.getmCenterness(), detResultK.ismIsMajor());
        }
        return null;
    }
}
