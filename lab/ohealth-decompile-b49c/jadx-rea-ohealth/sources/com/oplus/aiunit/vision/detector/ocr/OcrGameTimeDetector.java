package com.oplus.aiunit.vision.detector.ocr;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.common.GameType;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.slot.ocr.GameTimeOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/detector/ocr/OcrGameTimeDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/slot/ocr/GameTimeOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/common/GameType;", "type", "createInputSlot", "(Lcom/oplus/aiunit/vision/common/GameType;)Lcom/oplus/aiunit/vision/i78;", "()Lcom/oplus/aiunit/vision/i78;", "createOutputSlot", "()Lcom/oplus/aiunit/vision/slot/ocr/GameTimeOutputSlot;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrGameTimeDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrGameTimeDetector.kt\ncom/oplus/aiunit/vision/detector/ocr/OcrGameTimeDetector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes11.dex */
public final class OcrGameTimeDetector extends FrameDetector<i78, GameTimeOutputSlot> {

    @NotNull
    public final Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrGameTimeDetector(@NotNull Context context) {
        super(context, "ocr_game_time");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @NotNull
    public final i78 createInputSlot(@NotNull GameType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        i78 i78Var = new i78(this);
        i78Var.setCustomParam("gametype", type.getAlias());
        return i78Var;
    }

    @NotNull
    /* renamed from: getContext, reason: from getter */
    public final Context getA() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public i78 createInputSlot() {
        i78 i78Var = new i78(this);
        i78Var.setCustomParam("gametype", GameType.WZ.getAlias());
        return i78Var;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public GameTimeOutputSlot createOutputSlot() {
        return new GameTimeOutputSlot(this);
    }
}
