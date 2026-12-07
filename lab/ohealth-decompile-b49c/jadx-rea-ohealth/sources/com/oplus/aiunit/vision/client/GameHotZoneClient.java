package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.detector.picture.GameHotZoneDetector;
import com.oplus.aiunit.vision.result.picture.GameHotZoneItem;
import com.oplus.aiunit.vision.slot.picture.GameHotZoneOutputSlot;
import com.oplus.aiunit.vision.ym1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/client/GameHotZoneClient;", "Lcom/oplus/aiunit/vision/client/VisionClient;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/slot/picture/GameHotZoneOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "Lcom/oplus/aiunit/vision/result/picture/GameHotZoneItem;", "process", "(Landroid/graphics/Bitmap;)Ljava/util/List;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GameHotZoneClient extends VisionClient<ym1, GameHotZoneOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameHotZoneClient(@NotNull Context context) {
        super(context, new GameHotZoneDetector(context), "GameHotZoneClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final List<GameHotZoneItem> process(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        GameHotZoneOutputSlot gameHotZoneOutputSlotProcessEngine = processEngine(bitmap);
        if (gameHotZoneOutputSlotProcessEngine != null) {
            return gameHotZoneOutputSlotProcessEngine.getResult();
        }
        return null;
    }
}
