package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u0004\u0018\u00010\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/eom;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/x2n;", "state", "", "hasTimePalette", "g", "(Lcom/oplus/aiunit/vision/x2n;Z)Z", "Lcom/oplus/aiunit/vision/x1n;", "layer", "f", "(Lcom/oplus/aiunit/vision/x1n;)Z", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "e", "(II)Z", "", "bitmapLongEdgePx", "businessScale", "b", "(FF)F", "screenWidth", "screenHeight", "c", "(Lcom/oplus/aiunit/vision/x1n;II)Lcom/oplus/aiunit/vision/x1n;", "", "Lcom/oplus/aiunit/vision/hfl;", "snapshots", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;II)Landroid/graphics/Bitmap;", "bitmap", "d", "(Landroid/graphics/Bitmap;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateAutoApplyChromeGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateAutoApplyChromeGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateAutoApplyChromeGate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n774#2:112\n865#2,2:113\n1761#2,3:115\n1#3:118\n*S KotlinDebug\n*F\n+ 1 TemplateAutoApplyChromeGate.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateAutoApplyChromeGate\n*L\n27#1:112\n27#1:113,2\n32#1:115,3\n*E\n"})
/* loaded from: classes2.dex */
public final class eom {

    @NotNull
    public static final eom a = new eom();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TimeRenderMode.values().length];
            try {
                iArr[TimeRenderMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeRenderMode.SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final Bitmap a(@NotNull List<StickerSnapshot> snapshots, int screenWidth, int screenHeight) {
        Intrinsics.checkNotNullParameter(snapshots, "snapshots");
        if (snapshots.isEmpty() || screenWidth <= 0 || screenHeight <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenWidth, screenHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i = 0;
        for (StickerSnapshot stickerSnapshot : snapshots) {
            Bitmap bitmap = stickerSnapshot.getBitmap();
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                float centerX = stickerSnapshot.getCenterX() >= 0.0f ? stickerSnapshot.getCenterX() : screenWidth / 2.0f;
                float centerY = stickerSnapshot.getCenterY() >= 0.0f ? stickerSnapshot.getCenterY() : screenHeight / 2.0f;
                float fCoerceAtLeast = RangesKt.coerceAtLeast(bitmap.getWidth(), 1.0f);
                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(bitmap.getHeight(), 1.0f);
                float fB = b(Math.max(fCoerceAtLeast, fCoerceAtLeast2), stickerSnapshot.getScale());
                Matrix matrix = new Matrix();
                matrix.postScale(fB, fB);
                matrix.postTranslate(centerX - ((fCoerceAtLeast * fB) / 2.0f), centerY - ((fCoerceAtLeast2 * fB) / 2.0f));
                if (stickerSnapshot.getRotation() != 0.0f) {
                    matrix.postRotate(stickerSnapshot.getRotation(), centerX, centerY);
                }
                canvas.drawBitmap(bitmap, matrix, null);
                i++;
            }
        }
        if (i != 0) {
            return bitmapCreateBitmap;
        }
        bitmapCreateBitmap.recycle();
        return null;
    }

    public final float b(float bitmapLongEdgePx, float businessScale) {
        return RangesKt.coerceAtLeast(businessScale, 0.0f) * (90.0f / RangesKt.coerceAtLeast(bitmapLongEdgePx, 1.0f));
    }

    @Nullable
    public final TemplateStickerLayer c(@Nullable TemplateStickerLayer layer, int screenWidth, int screenHeight) {
        Bitmap bitmapA;
        if (layer == null || layer.b().isEmpty() || f(layer) || screenWidth <= 0 || screenHeight <= 0 || (bitmapA = a(layer.b(), screenWidth, screenHeight)) == null) {
            return null;
        }
        return new TemplateStickerLayer(bitmapA, layer.b());
    }

    public final boolean d(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap = null;
        }
        return bitmap != null;
    }

    public final boolean e(int width, int height) {
        return width > 1 && height > 1;
    }

    public final boolean f(@Nullable TemplateStickerLayer layer) {
        if (layer == null || layer.b().isEmpty()) {
            return true;
        }
        Bitmap bitmap = layer.getBitmap();
        if (bitmap.isRecycled()) {
            return false;
        }
        return e(bitmap.getWidth(), bitmap.getHeight());
    }

    public final boolean g(@NotNull TemplateUiState state, boolean hasTimePalette) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!hasTimePalette) {
            return true;
        }
        int i = a.$EnumSwitchMapping$0[state.getTimeRender().getMode().ordinal()];
        if (i == 1) {
            return d(state.getTimeRender().f().getTimeBp());
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List<TemplateTimeRenderItem> listD = state.getTimeRender().d();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listD.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String imageKey = ((TemplateTimeRenderItem) next).getImageKey();
            if (!(imageKey == null || StringsKt.isBlank(imageKey))) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return d(state.getTimeRender().f().getTimeBp()) || jzm.a.b(state).isEmpty();
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (a.d(((TemplateTimeRenderItem) it2.next()).getTimeState().getTimeBp())) {
                return true;
            }
        }
        return false;
    }
}
