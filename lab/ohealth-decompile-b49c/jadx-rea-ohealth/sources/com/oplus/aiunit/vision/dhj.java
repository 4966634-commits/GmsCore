package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.aiedgekit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.smartlayout.request.SmartLayoutRequest;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes9.dex */
public final class dhj extends BaseInputSlot {

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhj(@NotNull l1 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.aiedgekit.base.aisdk.common.BaseInputSlot
    public <T> void a(@Nullable T t) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        SmartLayoutRequest smartLayoutRequest = t instanceof SmartLayoutRequest ? (SmartLayoutRequest) t : null;
        if (smartLayoutRequest == null) {
            super.a(t);
            return;
        }
        Bitmap bitmap = smartLayoutRequest.getBitmap();
        if (bitmap != null) {
            setTargetBitmap(bitmap, Boolean.TRUE);
            o1.a("SmartLayoutInputSlot", "handleExpendInput: set bitmap, config = " + bitmap.getConfig());
        }
    }
}
