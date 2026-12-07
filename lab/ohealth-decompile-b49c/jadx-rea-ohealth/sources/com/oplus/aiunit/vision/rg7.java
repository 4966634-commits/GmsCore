package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import androidx.compose.material.OutlinedTextFieldKt;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\r\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroid/graphics/Bitmap;", "", "targetHeight", "c", "(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "Landroid/graphics/Path;", "path", "Landroid/graphics/Shader;", "shader", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", OutlinedTextFieldKt.BorderId, "b", "(Landroid/graphics/Path;Landroid/graphics/Shader;IIF)Landroid/graphics/Bitmap;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxProgressView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxProgressView.kt\ncom/heytap/sports/cast/FatMaxProgressViewKt\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,694:1\n90#2,6:695\n*S KotlinDebug\n*F\n+ 1 FatMaxProgressView.kt\ncom/heytap/sports/cast/FatMaxProgressViewKt\n*L\n682#1:695,6\n*E\n"})
/* loaded from: classes7.dex */
public final class rg7 {
    @NotNull
    public static final Bitmap b(@NotNull Path path, @NotNull Shader shader, int i, int i2, float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(shader, "shader");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setShader(shader);
        paint.setStyle(Paint.Style.FILL);
        paint.setMaskFilter(new BlurMaskFilter(f, BlurMaskFilter.Blur.NORMAL));
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public static final Bitmap c(Bitmap bitmap, int i) {
        if (i <= 0 || bitmap.getHeight() <= 0 || bitmap.getHeight() == i) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, RangesKt.coerceAtLeast((int) ((bitmap.getWidth() * i) / bitmap.getHeight()), 1), i, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }
}
