package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplateSlotPackExportOutcome;
import com.oplus.aiunit.vision.n3n;
import com.oplus.aiunit.vision.t1n;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateSlotPackDispatch;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/k;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/k;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;", Constants.EXTRA_PARAMS, "", "isLinkage", "Lcom/oplus/aiunit/vision/l1n;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSlotPackDispatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSlotPackDispatch.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateSlotPackDispatch\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateSlotPackDispatch {

    @NotNull
    public static final TemplateSlotPackDispatch a = new TemplateSlotPackDispatch();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull TemplateSlotPackExportParams templateSlotPackExportParams, boolean z, @NotNull Continuation<? super TemplateSlotPackExportOutcome> continuation) {
        TemplateSlotPackDispatch$exportSlot$1 templateSlotPackDispatch$exportSlot$1;
        k kVarB;
        boolean z2;
        TemplateSlotPackExportParams templateSlotPackExportParams2 = templateSlotPackExportParams;
        if (continuation instanceof TemplateSlotPackDispatch$exportSlot$1) {
            templateSlotPackDispatch$exportSlot$1 = (TemplateSlotPackDispatch$exportSlot$1) continuation;
            int i = templateSlotPackDispatch$exportSlot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateSlotPackDispatch$exportSlot$1.label = i - Integer.MIN_VALUE;
            } else {
                templateSlotPackDispatch$exportSlot$1 = new TemplateSlotPackDispatch$exportSlot$1(this, continuation);
            }
        }
        Object obj = templateSlotPackDispatch$exportSlot$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateSlotPackDispatch$exportSlot$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            kVarB = b(templateSlotPackExportParams2.getItem());
            templateSlotPackDispatch$exportSlot$1.L$0 = templateSlotPackExportParams2;
            templateSlotPackDispatch$exportSlot$1.L$1 = kVarB;
            templateSlotPackDispatch$exportSlot$1.Z$0 = z;
            templateSlotPackDispatch$exportSlot$1.label = 1;
            Object objB = kVarB.b(templateSlotPackExportParams2, templateSlotPackDispatch$exportSlot$1);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            z2 = z;
            obj = objB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = templateSlotPackDispatch$exportSlot$1.Z$0;
            k kVar = (k) templateSlotPackDispatch$exportSlot$1.L$1;
            TemplateSlotPackExportParams templateSlotPackExportParams3 = (TemplateSlotPackExportParams) templateSlotPackDispatch$exportSlot$1.L$0;
            ResultKt.throwOnFailure(obj);
            z2 = z3;
            kVarB = kVar;
            templateSlotPackExportParams2 = templateSlotPackExportParams3;
        }
        TemplateVideoPackExporter.SlotDepthExport slotDepthExport = (TemplateVideoPackExporter.SlotDepthExport) obj;
        Context context = templateSlotPackExportParams2.getContext();
        TemplateImageItem item = templateSlotPackExportParams2.getItem();
        int slotIndex = templateSlotPackExportParams2.getSlotIndex();
        String packRoot = templateSlotPackExportParams2.getPackRoot();
        String templateRootDirPath = templateSlotPackExportParams2.getTemplateRootDirPath();
        d.SlotOverlayBundle overlayBundle = templateSlotPackExportParams2.getOverlayBundle();
        boolean includeFaceKitAssets = templateSlotPackExportParams2.getIncludeFaceKitAssets();
        boolean zP = b.p(b.a, templateSlotPackExportParams2.getItem(), false, z2, 2, null);
        String templateTempDirPath = templateSlotPackExportParams2.getTemplateTempDirPath();
        if (StringsKt.isBlank(templateTempDirPath)) {
            templateTempDirPath = null;
        }
        return new TemplateSlotPackExportOutcome(kVarB.a(new TemplateSlotPackBuildParams(context, slotDepthExport, item, slotIndex, packRoot, templateRootDirPath, overlayBundle, z2, false, zP, includeFaceKitAssets, templateTempDirPath, templateSlotPackExportParams2.getExportMode())), slotDepthExport.getRetryCount());
    }

    @NotNull
    public final k b(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.isVideoSlot() ? n3n.a : t1n.a;
    }
}
