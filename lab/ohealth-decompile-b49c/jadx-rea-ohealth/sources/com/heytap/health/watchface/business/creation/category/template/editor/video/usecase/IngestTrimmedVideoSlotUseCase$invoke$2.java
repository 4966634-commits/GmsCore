package com.heytap.health.watchface.business.creation.category.template.editor.video.usecase;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.VideoCoverAssetPrepareUseCase;
import com.heytap.health.watchface.business.creation.category.template.engine.palette.ImageContentType;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.j1n;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase$invoke$2", f = "IngestTrimmedVideoSlotUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {162, 246}, m = "invokeSuspend", n = {"hydrated", "widgetId", "fileStore", "artifacts", "gate", "invokeT0", "stepT0", "gateT0", "prepareT0", "hydrated", "widgetId", "fileStore", "artifacts", "gate", "prepared", "promoted", "coverPath", "coverBitmap", "colored", "built", "withWindow", "videoUri", "invokeT0", "stepT0", "gateT0", "prepareT0", "promoteT0", "buildT0", "slotW", "slotH", "resetT0", "keyT0"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "J$2", "J$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5", "I$0", "I$1", "J$6", "J$7"})
@SourceDebugExtension({"SMAP\nIngestTrimmedVideoSlotUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IngestTrimmedVideoSlotUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/usecase/IngestTrimmedVideoSlotUseCase$invoke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
/* loaded from: classes2.dex */
public final class IngestTrimmedVideoSlotUseCase$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ String $coverUri;
    final /* synthetic */ TemplateImageItem $draft;
    final /* synthetic */ String $scopedRoot;
    final /* synthetic */ TemplateFrameItem $selectedFrame;
    final /* synthetic */ qnm $template;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    long J$5;
    long J$6;
    long J$7;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ IngestTrimmedVideoSlotUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IngestTrimmedVideoSlotUseCase$invoke$2(TemplateImageItem templateImageItem, qnm qnmVar, TemplateFrameItem templateFrameItem, String str, String str2, IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase, Continuation<? super IngestTrimmedVideoSlotUseCase$invoke$2> continuation) {
        super(2, continuation);
        this.$draft = templateImageItem;
        this.$template = qnmVar;
        this.$selectedFrame = templateFrameItem;
        this.$scopedRoot = str;
        this.$coverUri = str2;
        this.this$0 = ingestTrimmedVideoSlotUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IngestTrimmedVideoSlotUseCase$invoke$2(this.$draft, this.$template, this.$selectedFrame, this.$scopedRoot, this.$coverUri, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0204  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        nsh nshVarD;
        Object obj2;
        d dVar;
        qnm qnmVar;
        boolean z;
        long jElapsedRealtime;
        long j;
        TemplateImageItem templateImageItem;
        Object objQ;
        Object obj3;
        VideoEditGateContext videoEditGateContext;
        d dVar2;
        Object obj4;
        String str2;
        long j2;
        long j3;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        ImageContentType contentType;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette2;
        String str3;
        String str4;
        long jElapsedRealtime2;
        long j4;
        Object objE;
        TemplateImageItem templateImageItem2;
        String str5;
        String str6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            str = null;
            ResultKt.throwOnFailure(obj);
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            TemplateImageItem templateImageItemA = j1n.a(this.$draft, this.$template, this.$selectedFrame);
            String widgetId = templateImageItemA.getWidgetId();
            if (widgetId == null || StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            yr6 yr6Var = yr6.a;
            yr6Var.b("IngestTrimmedVideo", "step hydrate cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime4) + "ms widgetId=" + widgetId);
            if (widgetId == null) {
                yr6Var.f("IngestTrimmedVideo", "invoke skip: blank widgetId");
                return null;
            }
            if (StringsKt.isBlank(this.$scopedRoot)) {
                yr6Var.f("IngestTrimmedVideo", "invoke skip: blank scopedRoot widgetId=" + widgetId);
                return null;
            }
            String sourceUri = templateImageItemA.getSourceUri();
            if (sourceUri == null || StringsKt.isBlank(sourceUri)) {
                yr6Var.f("IngestTrimmedVideo", "invoke skip: blank sourceUri widgetId=" + widgetId);
                return null;
            }
            long jElapsedRealtime5 = SystemClock.elapsedRealtime();
            nshVarD = osh.d(this.$scopedRoot, widgetId);
            d dVarB = d.INSTANCE.b(VideoEditDraftIo.a.c(nshVarD));
            String str7 = this.$coverUri;
            if (str7 != null) {
                String path = Uri.parse(str7).getPath();
                if (path == null) {
                    obj2 = coroutine_suspended;
                    str3 = str7;
                } else {
                    obj2 = coroutine_suspended;
                    str3 = path;
                }
                File file = new File(str3);
                if (dVarB != null && file.isFile()) {
                    dVarB.c(file);
                }
                Unit unit = Unit.INSTANCE;
            } else {
                obj2 = coroutine_suspended;
            }
            String str8 = this.$scopedRoot;
            qnm qnmVar2 = this.$template;
            TemplateFrameItem templateFrameItem = this.$selectedFrame;
            String rootDir = qnmVar2 != null ? qnmVar2.getRootDir() : null;
            qnm qnmVar3 = this.$template;
            String elementBgShadeMaskPath = (qnmVar3 == null || (imagePalette2 = qnmVar3.getImagePalette()) == null) ? null : imagePalette2.getElementBgShadeMaskPath();
            qnm qnmVar4 = this.$template;
            if (qnmVar4 == null || (imagePalette = qnmVar4.getImagePalette()) == null || (contentType = imagePalette.getContentType()) == null) {
                dVar = dVarB;
            } else {
                dVar = dVarB;
                if (contentType.isMulti()) {
                    qnmVar = qnmVar2;
                    z = true;
                }
                VideoEditGateContext videoEditGateContext2 = new VideoEditGateContext(str8, qnmVar, templateFrameItem, rootDir, elementBgShadeMaskPath, z);
                yr6Var.b("IngestTrimmedVideo", "step fileStore+gate cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime5) + "ms widgetId=" + widgetId);
                jElapsedRealtime = SystemClock.elapsedRealtime();
                VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase = this.this$0.coverPrepare;
                this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItemA);
                this.L$1 = widgetId;
                this.L$2 = nshVarD;
                this.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
                this.L$4 = videoEditGateContext2;
                this.J$0 = jElapsedRealtime3;
                this.J$1 = jElapsedRealtime4;
                j = jElapsedRealtime5;
                this.J$2 = j;
                this.J$3 = jElapsedRealtime;
                this.label = 1;
                templateImageItem = templateImageItemA;
                objQ = videoCoverAssetPrepareUseCase.q(templateImageItem, nshVarD, this);
                obj3 = obj2;
                if (objQ != obj3) {
                    return obj3;
                }
                videoEditGateContext = videoEditGateContext2;
                dVar2 = dVar;
                obj = objQ;
                obj4 = obj3;
                str2 = widgetId;
                j2 = jElapsedRealtime4;
                j3 = jElapsedRealtime3;
            }
            qnmVar = qnmVar2;
            z = false;
            VideoEditGateContext videoEditGateContext22 = new VideoEditGateContext(str8, qnmVar, templateFrameItem, rootDir, elementBgShadeMaskPath, z);
            yr6Var.b("IngestTrimmedVideo", "step fileStore+gate cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime5) + "ms widgetId=" + widgetId);
            jElapsedRealtime = SystemClock.elapsedRealtime();
            VideoCoverAssetPrepareUseCase videoCoverAssetPrepareUseCase2 = this.this$0.coverPrepare;
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItemA);
            this.L$1 = widgetId;
            this.L$2 = nshVarD;
            this.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
            this.L$4 = videoEditGateContext22;
            this.J$0 = jElapsedRealtime3;
            this.J$1 = jElapsedRealtime4;
            j = jElapsedRealtime5;
            this.J$2 = j;
            this.J$3 = jElapsedRealtime;
            this.label = 1;
            templateImageItem = templateImageItemA;
            objQ = videoCoverAssetPrepareUseCase2.q(templateImageItem, nshVarD, this);
            obj3 = obj2;
            if (objQ != obj3) {
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jElapsedRealtime2 = this.J$7;
                j4 = this.J$0;
                str4 = (String) this.L$12;
                TemplateImageItem templateImageItem3 = (TemplateImageItem) this.L$11;
                str5 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                objE = obj;
                templateImageItem2 = templateImageItem3;
                str = null;
                str6 = (String) objE;
                if (str6 != null || StringsKt.isBlank(str6)) {
                    yr6.a.f("IngestTrimmedVideo", "invoke fail: videoContentKey blank widgetId=" + str5 + " uri=" + str4);
                    return str;
                }
                TemplateImageItem templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItem2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, str6, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
                yr6 yr6Var2 = yr6.a;
                yr6Var2.d("IngestTrimmedVideo", "step contentKey cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + "ms widgetId=" + str5 + " key=" + StringsKt.take(str6, 16) + "…");
                long jElapsedRealtime6 = SystemClock.elapsedRealtime() - j4;
                String sourceUri2 = templateImageItemCopy$default.getSourceUri();
                String cover = templateImageItemCopy$default.getCover();
                String bgPath = templateImageItemCopy$default.getBgPath();
                boolean z2 = templateImageItemCopy$default.getBgMask() != null;
                yr6Var2.d("IngestTrimmedVideo", "invoke ok cost=" + jElapsedRealtime6 + "ms widgetId=" + str5 + " sourceUri=" + sourceUri2 + " cover=" + cover + " bgPath=" + bgPath + " hasBgMask=" + z2 + " videoContentKey=" + StringsKt.take(str6, 16) + "…");
                return templateImageItemCopy$default;
            }
            jElapsedRealtime = this.J$3;
            j = this.J$2;
            long j5 = this.J$1;
            j3 = this.J$0;
            VideoEditGateContext videoEditGateContext3 = (VideoEditGateContext) this.L$4;
            str = null;
            d dVar3 = (d) this.L$3;
            nsh nshVar = (nsh) this.L$2;
            String str9 = (String) this.L$1;
            TemplateImageItem templateImageItem4 = (TemplateImageItem) this.L$0;
            ResultKt.throwOnFailure(obj);
            videoEditGateContext = videoEditGateContext3;
            dVar2 = dVar3;
            nshVarD = nshVar;
            templateImageItem = templateImageItem4;
            obj4 = coroutine_suspended;
            str2 = str9;
            j2 = j5;
        }
        VideoCoverAssetPrepareUseCase.Result result = (VideoCoverAssetPrepareUseCase.Result) obj;
        d dVar4 = dVar2;
        TemplateImageItem templateItem = result.getTemplateItem();
        TemplateImageItem templateImageItem5 = templateImageItem;
        yr6 yr6Var3 = yr6.a;
        long j6 = jElapsedRealtime;
        long jElapsedRealtime7 = SystemClock.elapsedRealtime() - j6;
        Object obj5 = obj4;
        StringBuilder sb = new StringBuilder();
        long j7 = j;
        sb.append("step prepareLocal cost=");
        sb.append(jElapsedRealtime7);
        sb.append("ms widgetId=");
        sb.append(str2);
        yr6Var3.b("IngestTrimmedVideo", sb.toString());
        long jElapsedRealtime8 = SystemClock.elapsedRealtime();
        TemplateImageItem templateImageItemO = VideoEditDraftIo.a.o(nshVarD, str2, templateItem);
        long jElapsedRealtime9 = SystemClock.elapsedRealtime() - jElapsedRealtime8;
        String cover2 = templateImageItemO.getCover();
        boolean z3 = cover2 == null || StringsKt.isBlank(cover2);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("step promote cost=");
        sb2.append(jElapsedRealtime9);
        sb2.append("ms widgetId=");
        sb2.append(str2);
        sb2.append(" hasCover=");
        sb2.append(!z3);
        yr6Var3.b("IngestTrimmedVideo", sb2.toString());
        String cover3 = templateImageItemO.getCover();
        if (cover3 == null || StringsKt.isBlank(cover3)) {
            yr6Var3.f("IngestTrimmedVideo", "invoke fail: missing cover widgetId=" + str2);
            return str;
        }
        Bitmap bitmapB = ln1.b(cover3);
        if (bitmapB == null || bitmapB.isRecycled() || bitmapB.getWidth() <= 0 || bitmapB.getHeight() <= 0) {
            yr6Var3.f("IngestTrimmedVideo", "invoke fail: cover decode widgetId=" + str2 + " path=" + cover3);
            return str;
        }
        try {
            VideoEditSessionHelper videoEditSessionHelper = VideoEditSessionHelper.a;
            TemplateImageItem templateImageItemA2 = videoEditSessionHelper.a(this.this$0.context, templateImageItemO, nshVarD.getRoot().getAbsolutePath(), bitmapB);
            long jElapsedRealtime10 = SystemClock.elapsedRealtime();
            nsh nshVar2 = nshVarD;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(templateImageItemA2.getWidthPx(), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(templateImageItemA2.getHeightPx(), 1);
            TemplateImageItem templateImageItemD = videoEditSessionHelper.d(this.this$0.context, videoEditGateContext, templateImageItemA2, false, null, (4096 & 32) != 0 ? null : null, (4096 & 64) != 0 ? null : null, nshVar2.getRoot().getAbsolutePath(), (4096 & 256) != 0 ? 0 : 0, (4096 & 512) != 0 ? 0 : 0, (4096 & 1024) != 0 ? 0 : iCoerceAtLeast, (4096 & 2048) != 0 ? 0 : iCoerceAtLeast2, (4096 & 4096) != 0);
            yr6Var3.b("IngestTrimmedVideo", "step buildResult cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime10) + "ms widgetId=" + str2 + " ok=" + (templateImageItemD != null));
            if (templateImageItemD == null) {
                yr6Var3.f("IngestTrimmedVideo", "invoke fail: buildResult null widgetId=" + str2);
                return str;
            }
            long jElapsedRealtime11 = SystemClock.elapsedRealtime();
            erm ermVar = erm.a;
            TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(ermVar.o(templateImageItemD, this.this$0.context), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, true, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -134217729, -1, 3, null);
            long j8 = j2;
            long j9 = j3;
            yr6Var3.d("IngestTrimmedVideo", "step persistWindow cost=" + (SystemClock.elapsedRealtime() - jElapsedRealtime11) + "ms widgetId=" + str2 + " tw=" + templateImageItemCopy$default2.getTextureWindowVisibleW() + "x" + templateImageItemCopy$default2.getTextureWindowVisibleH() + " pan=" + templateImageItemCopy$default2.getTextureWindowPanX() + Consistents.CONTACT_DOS + templateImageItemCopy$default2.getTextureWindowPanY() + " cv=" + templateImageItemCopy$default2.getContentViewWidth() + "x" + templateImageItemCopy$default2.getContentViewHeight() + " persisted=" + ermVar.e(templateImageItemCopy$default2));
            String sourceUri3 = templateImageItemCopy$default2.getSourceUri();
            str4 = (sourceUri3 == null || StringsKt.isBlank(sourceUri3)) ? str : sourceUri3;
            if (str4 == null || StringsKt.isBlank(str4)) {
                yr6Var3.f("IngestTrimmedVideo", "invoke fail: blank sourceUri after persistWindow widgetId=" + str2);
                return str;
            }
            jElapsedRealtime2 = SystemClock.elapsedRealtime();
            TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(this.this$0.context);
            Uri uri = Uri.parse(str4);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            this.L$0 = SpillingKt.nullOutSpilledVariable(templateImageItem5);
            this.L$1 = str2;
            this.L$2 = SpillingKt.nullOutSpilledVariable(nshVar2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(dVar4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(videoEditGateContext);
            this.L$5 = SpillingKt.nullOutSpilledVariable(templateItem);
            this.L$6 = SpillingKt.nullOutSpilledVariable(templateImageItemO);
            this.L$7 = SpillingKt.nullOutSpilledVariable(cover3);
            this.L$8 = SpillingKt.nullOutSpilledVariable(bitmapB);
            this.L$9 = SpillingKt.nullOutSpilledVariable(templateImageItemA2);
            this.L$10 = SpillingKt.nullOutSpilledVariable(templateImageItemD);
            this.L$11 = templateImageItemCopy$default2;
            this.L$12 = str4;
            j4 = j9;
            this.J$0 = j4;
            this.J$1 = j8;
            this.J$2 = j7;
            this.J$3 = j6;
            this.J$4 = jElapsedRealtime8;
            this.J$5 = jElapsedRealtime10;
            this.I$0 = iCoerceAtLeast;
            this.I$1 = iCoerceAtLeast2;
            this.J$6 = jElapsedRealtime11;
            this.J$7 = jElapsedRealtime2;
            this.label = 2;
            objE = templateVideoMattingCacheF.e(uri, this);
            if (objE == obj5) {
                return obj5;
            }
            templateImageItem2 = templateImageItemCopy$default2;
            str5 = str2;
            str6 = (String) objE;
            if (str6 != null) {
            }
            yr6.a.f("IngestTrimmedVideo", "invoke fail: videoContentKey blank widgetId=" + str5 + " uri=" + str4);
            return str;
        } finally {
            if (!bitmapB.isRecycled()) {
                bitmapB.recycle();
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((IngestTrimmedVideoSlotUseCase$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
