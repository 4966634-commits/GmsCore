package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.aiedgekit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.sc1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class b61<IP extends BaseInputSlot, OP extends sc1> extends FrameDetector<IP, OP> {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public String b;

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b61(@NotNull Context context, @NotNull String detectorName) {
        super(context, detectorName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectorName, "detectorName");
        this.b = "defaultAppTag";
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{8192, 8192, 8192, 8192, 8192, 8192};
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        extras.putString("custom::biz_key", this.b);
        return extras;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b61(@NotNull Context context, @NotNull String detectorName, @NotNull String appTag) {
        this(context, detectorName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(detectorName, "detectorName");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        this.b = appTag;
    }
}
