package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.PackLayerComponentId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplatePackExportOverlayBinder;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpOverlayRefreshPlan;
import com.oplus.aiunit.vision.OverlayBindContext;
import com.oplus.aiunit.vision.OverlayBuildContext;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.d4n;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.nn1;
import com.oplus.aiunit.vision.pyd;
import com.oplus.aiunit.vision.qy1;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0081\u0001\u0010(\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u001b¢\u0006\u0004\b+\u0010,JM\u0010-\u001a\u00020'2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a*\u00020%H\u0002¢\u0006\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "bundle", "", "slotW", "slotH", "isMultiImage", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "images", "Lcom/oplus/aiunit/vision/azm;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;IIZLjava/util/List;)Lcom/oplus/aiunit/vision/azm;", "Landroid/content/Context;", "context", TypedValues.AttributesType.S_FRAME, "hostWidth", "hostHeight", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "Landroid/graphics/Typeface;", "resolveTypeface", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "callbacks", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Landroid/graphics/Bitmap;", "borderBitmap", "shadeBackground", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;", "refreshPlan", "", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/azm;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lkotlin/jvm/functions/Function1;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;Lcom/oplus/aiunit/vision/q3e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)V", "overlay", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Landroid/graphics/Typeface;", "b", "(Landroid/content/Context;Landroid/graphics/Bitmap;IILcom/oplus/aiunit/vision/q3e;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;)V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/PackLayerComponentId;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/session/h;)Lkotlin/jvm/functions/Function1;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePackExportOverlayBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePackExportOverlayBinder.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePackExportOverlayBinder {

    @NotNull
    public static final TemplatePackExportOverlayBinder a = new TemplatePackExportOverlayBinder();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH&¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportOverlayBinder$a;", "", "Landroid/view/View;", "view", "", "hostWidth", "Lcom/heytap/health/video/api/DepthOverlayExportTrack;", "exportTrack", "layerZ", "", "e", "(Landroid/view/View;ILcom/heytap/health/video/api/DepthOverlayExportTrack;I)V", "g", "Lcom/oplus/aiunit/vision/dzd;", "spec", "", "f", "(Lcom/oplus/aiunit/vision/dzd;I)J", "", "refreshKey", "overlayId", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;J)V", "c", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void a(long overlayId);

        default void b(long overlayId) {
        }

        void c(long overlayId);

        default void d(long overlayId) {
        }

        void e(@NotNull View view, int hostWidth, @NotNull DepthOverlayExportTrack exportTrack, int layerZ);

        long f(@NotNull dzd spec, int hostWidth);

        void g(@NotNull View view, int hostWidth, @NotNull DepthOverlayExportTrack exportTrack, int layerZ);

        void h(@NotNull String refreshKey, long overlayId);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackLayerComponentId.values().length];
            try {
                iArr[PackLayerComponentId.TIME_BG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackLayerComponentId.TIME_DIGITS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackLayerComponentId.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_BG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PackLayerComponentId.WIDGET_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PackLayerComponentId.MULTI_SLOT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PackLayerComponentId.FRAME_SPLIT_TRANSPARENT_STRIP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PackLayerComponentId.STICKER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_BORDER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_BLACK_PLATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PackLayerComponentId.BIZ_SHADE_BG.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PackLayerComponentId.MAIN_VIDEO_BASE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[PackLayerComponentId.MAIN_VIDEO_PORTRAIT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void c(TemplatePackExportOverlayBinder templatePackExportOverlayBinder, Context context, Bitmap bitmap, int i, int i2, PackLayerAssignment packLayerAssignment, a aVar, OverlayScene overlayScene, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            packLayerAssignment = null;
        }
        templatePackExportOverlayBinder.b(context, bitmap, i, i2, packLayerAssignment, aVar, (i3 & 64) != 0 ? OverlayScene.VP : overlayScene);
    }

    public static /* synthetic */ void e(TemplatePackExportOverlayBinder templatePackExportOverlayBinder, Context context, TemplatePreviewFrame templatePreviewFrame, int i, int i2, OverlayScene overlayScene, Function1 function1, a aVar, PackLayerAssignment packLayerAssignment, Bitmap bitmap, Bitmap bitmap2, VpOverlayRefreshPlan vpOverlayRefreshPlan, int i3, Object obj) {
        if ((i3 & 128) != 0) {
            packLayerAssignment = null;
        }
        if ((i3 & 256) != 0) {
            bitmap = null;
        }
        if ((i3 & 512) != 0) {
            bitmap2 = null;
        }
        if ((i3 & 1024) != 0) {
            vpOverlayRefreshPlan = VpOverlayRefreshPlan.INSTANCE.a();
        }
        templatePackExportOverlayBinder.d(context, templatePreviewFrame, i, i2, overlayScene, function1, aVar, packLayerAssignment, bitmap, bitmap2, vpOverlayRefreshPlan);
    }

    public static final boolean i(VpOverlayRefreshPlan vpOverlayRefreshPlan, PackLayerComponentId id) {
        Intrinsics.checkNotNullParameter(id, "id");
        switch (b.$EnumSwitchMapping$0[id.ordinal()]) {
            case 1:
                return vpOverlayRefreshPlan.getTimeBackground();
            case 2:
                return vpOverlayRefreshPlan.getTimeDigits();
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return vpOverlayRefreshPlan.getTopOverlays();
            case 9:
                return vpOverlayRefreshPlan.getSticker();
            case 10:
            case 11:
                return vpOverlayRefreshPlan.getBorder();
            case 12:
                return vpOverlayRefreshPlan.getMask();
            case 13:
            case 14:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void b(@NotNull Context context, @Nullable Bitmap borderBitmap, int hostWidth, int hostHeight, @Nullable PackLayerAssignment assignment, @NotNull a callbacks, @NotNull OverlayScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(scene, "scene");
        OverlayBuildContext overlayBuildContextF = pyd.f(pyd.a, scene, new TemplatePreviewFrame("border_only", "", RangesKt.coerceAtLeast(hostWidth, 1), RangesKt.coerceAtLeast(hostHeight, 1), null, false, null, 0L, null, null, null, 2032, null), assignment, borderBitmap, null, 16, null);
        OverlayBindContext overlayBindContext = new OverlayBindContext(overlayBuildContextF, context, RangesKt.coerceAtLeast(hostWidth, 1), RangesKt.coerceAtLeast(hostHeight, 1), callbacks, new TemplatePackExportOverlayBinder$applyBorderOverlayOnly$bindCtx$1(this), null, 64, null);
        nn1 nn1Var = nn1.a;
        if (nn1Var.h(overlayBuildContextF)) {
            nn1Var.d(overlayBindContext);
        }
        qy1 qy1Var = qy1.a;
        if (qy1Var.h(overlayBuildContextF)) {
            qy1Var.d(overlayBindContext);
        }
    }

    public final void d(@NotNull Context context, @NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight, @NotNull OverlayScene scene, @NotNull Function1<? super TemplateTopOverlayData, ? extends Typeface> resolveTypeface, @NotNull a callbacks, @Nullable PackLayerAssignment assignment, @Nullable Bitmap borderBitmap, @Nullable Bitmap shadeBackground, @NotNull VpOverlayRefreshPlan refreshPlan) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resolveTypeface, "resolveTypeface");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(refreshPlan, "refreshPlan");
        pyd pydVar = pyd.a;
        pydVar.d(context, pydVar.e(scene, frame, assignment, borderBitmap, shadeBackground), hostWidth, hostHeight, callbacks, resolveTypeface, h(refreshPlan), refreshPlan.g());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Typeface f(@NotNull TemplateTopOverlayData overlay) {
        Typeface typefaceM4889constructorimpl;
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Typeface typeface = overlay.getTypeface();
        if (typeface == null) {
            String fontFamily = overlay.getFontFamily();
            if (fontFamily == null) {
                typeface = null;
            } else {
                if (StringsKt.isBlank(fontFamily)) {
                    fontFamily = null;
                }
                if (fontFamily != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(fontFamily, 0));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                    }
                    typeface = (Typeface) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
                }
            }
        }
        int iQ = d4n.a.q(overlay.getFontWeight());
        try {
            Result.Companion companion3 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(Typeface.create(typeface, iQ, false));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            typefaceM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m4892exceptionOrNullimpl(typefaceM4889constructorimpl) == null) {
            typeface = typefaceM4889constructorimpl;
        }
        return typeface;
    }

    public final boolean g(@NotNull OverlayScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return scene == OverlayScene.PREVIEW_COVER;
    }

    public final Function1<PackLayerComponentId, Boolean> h(final VpOverlayRefreshPlan vpOverlayRefreshPlan) {
        if (vpOverlayRefreshPlan.n()) {
            return null;
        }
        return new Function1() { // from class: com.oplus.aiunit.vision.lym
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TemplatePackExportOverlayBinder.i(vpOverlayRefreshPlan, (PackLayerComponentId) obj));
            }
        };
    }

    @NotNull
    public final TemplatePreviewFrame j(@NotNull d.SlotOverlayBundle bundle, int slotW, int slotH, boolean isMultiImage, @NotNull List<TemplateImageItem> images) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(images, "images");
        return new TemplatePreviewFrame("pack_export", "", slotW, slotH, images, isMultiImage, null, 0L, bundle.getTime(), bundle.c(), bundle.getSticker(), 192, null);
    }
}
