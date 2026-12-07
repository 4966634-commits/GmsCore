package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.FatMaxProgressView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/kg7;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/o3p;", "data", "Landroid/graphics/Bitmap;", "reuse", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxProgressBitmapRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxProgressBitmapRenderer.kt\ncom/heytap/sports/cast/notification/FatMaxProgressBitmapRenderer\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,69:1\n90#2,6:70\n*S KotlinDebug\n*F\n+ 1 FatMaxProgressBitmapRenderer.kt\ncom/heytap/sports/cast/notification/FatMaxProgressBitmapRenderer\n*L\n48#1:70,6\n*E\n"})
/* loaded from: classes7.dex */
public final class kg7 {

    @NotNull
    public static final kg7 a = new kg7();

    @NotNull
    public final Bitmap a(@NotNull Context context, @NotNull WatchSportDisplayData data, @Nullable Bitmap reuse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        FatMaxNotifyArgs fatMaxNotifyArgsA = zzo.a.a(data, 0);
        Configuration configuration = context.getResources().getConfiguration();
        gek gekVar = gek.a;
        Intrinsics.checkNotNull(configuration);
        float fB = gekVar.b(configuration);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) TypedValue.applyDimension(1, fB, displayMetrics), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((int) TypedValue.applyDimension(1, 28.0f, displayMetrics), 1);
        if (eg7.a.a(reuse, iCoerceAtLeast, iCoerceAtLeast2)) {
            Intrinsics.checkNotNull(reuse);
            reuse.eraseColor(0);
        } else {
            reuse = Bitmap.createBitmap(iCoerceAtLeast, iCoerceAtLeast2, Bitmap.Config.ARGB_8888);
        }
        FatMaxProgressView fatMaxProgressView = new FatMaxProgressView(context);
        fatMaxProgressView.t(fatMaxNotifyArgsA.getData(), fatMaxNotifyArgsA.getDataLow(), fatMaxNotifyArgsA.getDataHigh(), fatMaxNotifyArgsA.getType());
        fatMaxProgressView.measure(View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, 1073741824), View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast2, 1073741824));
        fatMaxProgressView.layout(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        fatMaxProgressView.draw(new Canvas(reuse));
        fatMaxProgressView.w();
        return reuse;
    }
}
