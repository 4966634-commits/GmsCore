package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.VideoSwitchPlaceholderBinder;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.nsh;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$swapLiveStrokeSlot$2", f = "TemplateEditPreviewController.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 10, 10, 10, 10}, l = {666, 672, 674, 677, 678, 682, 698, ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE, 706, 707, 714}, m = "invokeSuspend", n = {"session", "opGen", "session", "shownItem", "opGen", "session", "shownItem", "opGen", "session", "shownItem", "opGen", "session", "shownItem", "opGen", "session", "shownItem", "opGen", "session", "shownItem", StravaActivity.ERROR, "opGen", "session", "shownItem", "ready", "opGen", "session", "shownItem", "ready", "opGen", "session", "shownItem", "ready", "opGen", "session", "shownItem", "ready", "opGen"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes2.dex */
public final class TemplateEditPreviewController$swapLiveStrokeSlot$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateImageItem>, Object> {
    final /* synthetic */ boolean $allowCachedStrokeCover;
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $placeholderItem;
    final /* synthetic */ Function1<Continuation<? super TemplateImageItem>, Object> $prepareMountedItem;
    final /* synthetic */ TemplateImageItem $restoreItem;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TemplateEditPreviewController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TemplateEditPreviewController$swapLiveStrokeSlot$2(TemplateEditPreviewController templateEditPreviewController, TemplateImageItem templateImageItem, nsh nshVar, boolean z, TemplateImageItem templateImageItem2, Function1<? super Continuation<? super TemplateImageItem>, ? extends Object> function1, Continuation<? super TemplateEditPreviewController$swapLiveStrokeSlot$2> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPreviewController;
        this.$placeholderItem = templateImageItem;
        this.$fileStore = nshVar;
        this.$allowCachedStrokeCover = z;
        this.$restoreItem = templateImageItem2;
        this.$prepareMountedItem = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPreviewController$swapLiveStrokeSlot$2(this.this$0, this.$placeholderItem, this.$fileStore, this.$allowCachedStrokeCover, this.$restoreItem, this.$prepareMountedItem, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x02fe, code lost:
    
        if (r12.x1(r7, r0, r5, r11) == r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0180, code lost:
    
        if (r12.x1(r6, r13, r0, r11) == r1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01cb, code lost:
    
        if (r12.x1(r7, r13, r5, r11) == r1) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0309 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0318 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145 A[Catch: all -> 0x018d, PHI: r0 r5 r6 r11 r13
  0x0145: PHI (r0v12 int) = (r0v10 int), (r0v13 int) binds: [B:59:0x0141, B:42:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r5v8 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem) = 
  (r5v5 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
  (r5v10 com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem)
 binds: [B:59:0x0141, B:42:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r6v5 com.heytap.health.watchface.business.creation.category.template.preview.session.a) = 
  (r6v3 com.heytap.health.watchface.business.creation.category.template.preview.session.a)
  (r6v7 com.heytap.health.watchface.business.creation.category.template.preview.session.a)
 binds: [B:59:0x0141, B:42:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r11v7 com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$swapLiveStrokeSlot$2) = 
  (r11v5 com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$swapLiveStrokeSlot$2)
  (r11v8 com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController$swapLiveStrokeSlot$2)
 binds: [B:59:0x0141, B:42:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r13v12 java.lang.Object) = (r13v11 java.lang.Object), (r13v0 java.lang.Object) binds: [B:59:0x0141, B:42:0x00cb] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014d A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0191 A[Catch: all -> 0x018d, TRY_ENTER, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b2 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ea A[Catch: all -> 0x018d, TRY_ENTER, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0228 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024d A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0271 A[Catch: all -> 0x018d, TryCatch #5 {all -> 0x018d, blocks: (B:100:0x029e, B:89:0x0245, B:91:0x024d, B:94:0x0271, B:96:0x0279, B:97:0x0281, B:80:0x01e6, B:82:0x01ea, B:85:0x0228, B:109:0x02b9, B:112:0x0301, B:114:0x0309, B:116:0x033f, B:115:0x0318, B:72:0x01aa, B:74:0x01b2, B:77:0x01cf, B:61:0x0145, B:63:0x014d, B:69:0x0191, B:58:0x012b, B:54:0x0120), top: B:123:0x000a }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        TemplateEditPreviewController$swapLiveStrokeSlot$2 templateEditPreviewController$swapLiveStrokeSlot$2;
        TemplateEditPreviewController$swapLiveStrokeSlot$2 templateEditPreviewController$swapLiveStrokeSlot$22;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar;
        int i;
        TemplateEditPreviewController templateEditPreviewController;
        TemplateImageItem templateImageItem;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2;
        TemplateImageItem templateImageItem2;
        int i2;
        Exception exc;
        CancellationException cancellationException;
        TemplateImageItem templateImageItem3;
        TemplateImageItem templateImageItem4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        int i3 = this.this$0.videoFocusGen;
                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar3 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.this$0.sessionFactory.invoke();
                        try {
                            if (this.this$0.P0(aVar3, "swapLiveStrokeSlot", this.$placeholderItem)) {
                                this.this$0.u0();
                                templateEditPreviewController = this.this$0;
                                templateEditPreviewController.s0();
                                return null;
                            }
                            this.this$0.c1(aVar3);
                            VideoSwitchPlaceholderBinder videoSwitchPlaceholderBinder = VideoSwitchPlaceholderBinder.a;
                            Context context = this.this$0.context;
                            TemplateImageItem templateImageItem5 = this.$placeholderItem;
                            nsh nshVar = this.$fileStore;
                            boolean z = this.$allowCachedStrokeCover;
                            this.L$0 = aVar3;
                            this.I$0 = i3;
                            this.label = 1;
                            templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                            Object objE = videoSwitchPlaceholderBinder.e(context, templateImageItem5, nshVar, z, templateEditPreviewController$swapLiveStrokeSlot$22);
                            if (objE == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            aVar = aVar3;
                            i = i3;
                            obj = objE;
                            templateImageItem = (TemplateImageItem) obj;
                            TemplateEditPreviewController templateEditPreviewController2 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                            templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = aVar;
                            templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                            templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i;
                            templateEditPreviewController$swapLiveStrokeSlot$22.label = 2;
                            obj = templateEditPreviewController2.L1(templateImageItem, templateEditPreviewController$swapLiveStrokeSlot$22);
                            if (obj == coroutine_suspended) {
                                if (((Boolean) obj).booleanValue()) {
                                    hnp.b("TemplateEditPreviewCtrl", "swapLiveStrokeSlot placeholder failed widgetId=" + templateEditPreviewController$swapLiveStrokeSlot$22.$placeholderItem.getWidgetId());
                                    TemplateEditPreviewController templateEditPreviewController3 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                    TemplateImageItem templateImageItem6 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                                    templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i;
                                    templateEditPreviewController$swapLiveStrokeSlot$22.label = 3;
                                    break;
                                } else {
                                    TemplateEditPreviewController templateEditPreviewController4 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                    TemplateImageItem templateImageItem7 = templateEditPreviewController$swapLiveStrokeSlot$22.$placeholderItem;
                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = aVar;
                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                                    templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i;
                                    templateEditPreviewController$swapLiveStrokeSlot$22.label = 4;
                                    obj = templateEditPreviewController4.l1(aVar, templateImageItem7, templateEditPreviewController$swapLiveStrokeSlot$22);
                                    if (obj != coroutine_suspended) {
                                        aVar2 = aVar;
                                        templateImageItem2 = templateImageItem;
                                        i2 = i;
                                        if (((Boolean) obj).booleanValue()) {
                                            TemplateEditPreviewController templateEditPreviewController5 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                            TemplateImageItem templateImageItem8 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                                            templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                                            templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                            templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                            templateEditPreviewController$swapLiveStrokeSlot$22.label = 5;
                                            break;
                                        } else {
                                            try {
                                                Function1<Continuation<? super TemplateImageItem>, Object> function1 = templateEditPreviewController$swapLiveStrokeSlot$22.$prepareMountedItem;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = aVar2;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.label = 6;
                                                obj = function1.invoke(templateEditPreviewController$swapLiveStrokeSlot$22);
                                            } catch (CancellationException e) {
                                                cancellationException = e;
                                                if (!templateEditPreviewController$swapLiveStrokeSlot$22.this$0.Q1(i2)) {
                                                }
                                            } catch (Exception e2) {
                                                exc = e2;
                                                hnp.b("TemplateEditPreviewCtrl", "swapLiveStrokeSlot prepare failed widgetId=" + templateEditPreviewController$swapLiveStrokeSlot$22.$placeholderItem.getWidgetId() + " " + exc.getMessage());
                                                TemplateEditPreviewController templateEditPreviewController6 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                TemplateImageItem templateImageItem9 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = SpillingKt.nullOutSpilledVariable(exc);
                                                templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.label = 7;
                                                break;
                                            }
                                            if (obj != coroutine_suspended) {
                                                templateImageItem3 = (TemplateImageItem) obj;
                                                if (templateImageItem3 != null) {
                                                    hnp.b("TemplateEditPreviewCtrl", "swapLiveStrokeSlot prepare null widgetId=" + templateEditPreviewController$swapLiveStrokeSlot$22.$placeholderItem.getWidgetId());
                                                    TemplateEditPreviewController templateEditPreviewController7 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                    TemplateImageItem templateImageItem10 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem3);
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.label = 8;
                                                    if (templateEditPreviewController7.x1(aVar2, templateImageItem10, i2, templateEditPreviewController$swapLiveStrokeSlot$22) == coroutine_suspended) {
                                                    }
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                                                    templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                    templateEditPreviewController.s0();
                                                    return null;
                                                }
                                                TemplateEditPreviewController templateEditPreviewController8 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = aVar2;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = templateImageItem3;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                templateEditPreviewController$swapLiveStrokeSlot$22.label = 9;
                                                Object objT0 = templateEditPreviewController8.T0(aVar2, templateImageItem3, false, templateEditPreviewController$swapLiveStrokeSlot$22);
                                                if (objT0 != coroutine_suspended) {
                                                    templateImageItem4 = templateImageItem3;
                                                    obj = objT0;
                                                    if (((Boolean) obj).booleanValue()) {
                                                        TemplateEditPreviewController templateEditPreviewController9 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                        TemplateImageItem templateImageItem11 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem4);
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.label = 10;
                                                        if (templateEditPreviewController9.x1(aVar2, templateImageItem11, i2, templateEditPreviewController$swapLiveStrokeSlot$22) == coroutine_suspended) {
                                                        }
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                                                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                        templateEditPreviewController.s0();
                                                        return null;
                                                    }
                                                    String strR0 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0.r0(templateImageItem4);
                                                    if (strR0 != null) {
                                                        TemplateEditPreviewController templateEditPreviewController10 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                        templateEditPreviewController10.lastLoadKey = strR0;
                                                        templateEditPreviewController10.lastVideoComposeSucceeded = true;
                                                    }
                                                    TemplateEditPreviewController templateEditPreviewController11 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = templateImageItem4;
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.label = 11;
                                                    obj = templateEditPreviewController11.e1(aVar2, i2, templateEditPreviewController$swapLiveStrokeSlot$22);
                                                    if (obj == coroutine_suspended) {
                                                    }
                                                    if (((Boolean) obj).booleanValue()) {
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                                                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.s0();
                                                        return templateImageItem4;
                                                    }
                                                    templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                                                    templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                                                    templateEditPreviewController.s0();
                                                    return null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            templateEditPreviewController$swapLiveStrokeSlot$2 = this;
                            th = th;
                            templateEditPreviewController$swapLiveStrokeSlot$2.this$0.u0();
                            templateEditPreviewController$swapLiveStrokeSlot$2.this$0.s0();
                            throw th;
                        }
                    case 1:
                        i = this.I$0;
                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar4 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        aVar = aVar4;
                        templateImageItem = (TemplateImageItem) obj;
                        TemplateEditPreviewController templateEditPreviewController22 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = aVar;
                        templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i;
                        templateEditPreviewController$swapLiveStrokeSlot$22.label = 2;
                        obj = templateEditPreviewController22.L1(templateImageItem, templateEditPreviewController$swapLiveStrokeSlot$22);
                        if (obj == coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    case 2:
                        i = this.I$0;
                        templateImageItem = (TemplateImageItem) this.L$1;
                        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        return coroutine_suspended;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    case 4:
                        i = this.I$0;
                        templateImageItem = (TemplateImageItem) this.L$1;
                        aVar = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        aVar2 = aVar;
                        templateImageItem2 = templateImageItem;
                        i2 = i;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        return coroutine_suspended;
                    case 5:
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    case 6:
                        i2 = this.I$0;
                        templateImageItem2 = (TemplateImageItem) this.L$1;
                        aVar2 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                            templateImageItem3 = (TemplateImageItem) obj;
                            if (templateImageItem3 != null) {
                            }
                        } catch (CancellationException e3) {
                            cancellationException = e3;
                            templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                            if (!templateEditPreviewController$swapLiveStrokeSlot$22.this$0.Q1(i2)) {
                                templateEditPreviewController$swapLiveStrokeSlot$22.this$0.d(aVar2);
                                templateEditPreviewController$swapLiveStrokeSlot$22.this$0.editPlaceholderController.y();
                                throw cancellationException;
                            }
                            hnp.d("TemplateEditPreviewCtrl", "swapLiveStrokeSlot cancel stale gen=" + i2 + " current=" + templateEditPreviewController$swapLiveStrokeSlot$22.this$0.videoFocusGen);
                            templateEditPreviewController$swapLiveStrokeSlot$22.this$0.e(aVar2);
                            throw cancellationException;
                        } catch (Exception e4) {
                            exc = e4;
                            templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                            hnp.b("TemplateEditPreviewCtrl", "swapLiveStrokeSlot prepare failed widgetId=" + templateEditPreviewController$swapLiveStrokeSlot$22.$placeholderItem.getWidgetId() + " " + exc.getMessage());
                            TemplateEditPreviewController templateEditPreviewController62 = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                            TemplateImageItem templateImageItem92 = templateEditPreviewController$swapLiveStrokeSlot$22.$restoreItem;
                            templateEditPreviewController$swapLiveStrokeSlot$22.L$0 = SpillingKt.nullOutSpilledVariable(aVar2);
                            templateEditPreviewController$swapLiveStrokeSlot$22.L$1 = SpillingKt.nullOutSpilledVariable(templateImageItem2);
                            templateEditPreviewController$swapLiveStrokeSlot$22.L$2 = SpillingKt.nullOutSpilledVariable(exc);
                            templateEditPreviewController$swapLiveStrokeSlot$22.I$0 = i2;
                            templateEditPreviewController$swapLiveStrokeSlot$22.label = 7;
                            break;
                        }
                        return coroutine_suspended;
                    case 7:
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    case 8:
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    case 9:
                        int i4 = this.I$0;
                        TemplateImageItem templateImageItem12 = (TemplateImageItem) this.L$2;
                        TemplateImageItem templateImageItem13 = (TemplateImageItem) this.L$1;
                        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar5 = (com.heytap.health.watchface.business.creation.category.template.preview.session.a) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        aVar2 = aVar5;
                        templateImageItem2 = templateImageItem13;
                        i2 = i4;
                        templateImageItem4 = templateImageItem12;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        return coroutine_suspended;
                    case 10:
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    case 11:
                        templateImageItem4 = (TemplateImageItem) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        templateEditPreviewController$swapLiveStrokeSlot$22 = this;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        templateEditPreviewController$swapLiveStrokeSlot$22.this$0.u0();
                        templateEditPreviewController = templateEditPreviewController$swapLiveStrokeSlot$22.this$0;
                        templateEditPreviewController.s0();
                        return null;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
                templateEditPreviewController$swapLiveStrokeSlot$2 = this;
                templateEditPreviewController$swapLiveStrokeSlot$2.this$0.u0();
                templateEditPreviewController$swapLiveStrokeSlot$2.this$0.s0();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateImageItem> continuation) {
        return ((TemplateEditPreviewController$swapLiveStrokeSlot$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
