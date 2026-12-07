package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/xdi;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/udi;", "model", "Landroid/graphics/Bitmap;", "previewBitmap", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/udi;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Landroid/content/Context;", "Landroid/widget/FrameLayout;", "b", "Landroid/widget/FrameLayout;", "rootContainer", "Landroid/view/View;", "c", "Landroid/view/View;", "root", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class xdi {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout rootContainer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final View root;

    public xdi(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        FrameLayout frameLayout = new FrameLayout(context);
        this.rootContainer = frameLayout;
        View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.watch.watchface.R$layout.watch_face_layout_share_image_card, (ViewGroup) frameLayout, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.root = viewInflate;
    }

    @NotNull
    public final Bitmap a(@NotNull ShareImageModel model, @Nullable Bitmap previewBitmap) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(model, "model");
        odi odiVar = odi.a;
        odiVar.j(this.root, this.context, model, previewBitmap);
        int iA = oth.a(this.context, 360.0f);
        int iA2 = oth.a(this.context, 480.0f);
        this.root.measure(View.MeasureSpec.makeMeasureSpec(iA, 1073741824), View.MeasureSpec.makeMeasureSpec(iA2, 1073741824));
        this.root.layout(0, 0, iA, iA2);
        odi.h(odiVar, this.root, model.getDeviceInfo(), false, 4, null);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA, iA2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        this.root.draw(canvas);
        return bitmapCreateBitmap;
    }
}
