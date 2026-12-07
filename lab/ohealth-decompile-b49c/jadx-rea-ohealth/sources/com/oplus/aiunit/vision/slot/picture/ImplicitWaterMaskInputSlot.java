package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.picture.ImplicitWaterMaskItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "Lcom/oplus/aiunit/vision/i78;", "Lcom/oplus/aiunit/vision/l1;", "aiContext", "<init>", "(Lcom/oplus/aiunit/vision/l1;)V", "Landroid/graphics/Bitmap;", "bitmap", "", "setTargetBitmap", "(Landroid/graphics/Bitmap;)I", "Landroid/graphics/ColorSpace;", "getInputColorSpace", "()Landroid/graphics/ColorSpace;", "", "input_text", "x", "y", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "setValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "colorSpace", "Landroid/graphics/ColorSpace;", "getColorSpace", "setColorSpace", "(Landroid/graphics/ColorSpace;)V", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImplicitWaterMaskInputSlot extends i78 {
    public ColorSpace colorSpace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImplicitWaterMaskInputSlot(@NotNull l1 aiContext) {
        super(aiContext);
        Intrinsics.checkNotNullParameter(aiContext, "aiContext");
    }

    @NotNull
    public final ColorSpace getColorSpace() {
        ColorSpace colorSpace = this.colorSpace;
        if (colorSpace != null) {
            return colorSpace;
        }
        Intrinsics.throwUninitializedPropertyAccessException("colorSpace");
        return null;
    }

    @NotNull
    public final ColorSpace getInputColorSpace() {
        return getColorSpace();
    }

    public final void setColorSpace(@NotNull ColorSpace colorSpace) {
        Intrinsics.checkNotNullParameter(colorSpace, "<set-?>");
        this.colorSpace = colorSpace;
    }

    @Override // com.oplus.aiunit.vision.i78
    public int setTargetBitmap(@Nullable Bitmap bitmap) {
        Intrinsics.checkNotNull(bitmap);
        ColorSpace colorSpace = bitmap.getColorSpace();
        Intrinsics.checkNotNull(colorSpace);
        setColorSpace(colorSpace);
        return super.setTargetBitmap(bitmap);
    }

    public final void setValue(@NotNull String input_text, @NotNull String x, @NotNull String y, @NotNull String width, @NotNull String height) {
        Intrinsics.checkNotNullParameter(input_text, "input_text");
        Intrinsics.checkNotNullParameter(x, "x");
        Intrinsics.checkNotNullParameter(y, "y");
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(height, "height");
        setJsonSource(new ImplicitWaterMaskItem(input_text, x, y, width, height).toString());
    }
}
