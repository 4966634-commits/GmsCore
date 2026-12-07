package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.editor.video.usecase.IngestTrimmedVideoSlotUseCase;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.qnm;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$appendPickedVideo$2", f = "ImageNormalTabFragment.kt", i = {0, 0}, l = {792}, m = "invokeSuspend", n = {"editActivity", "scopedRoot"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
final class ImageNormalTabFragment$appendPickedVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TemplateFrameItem $frameItem;
    final /* synthetic */ Ref.IntRef $height;
    final /* synthetic */ String $videoUriStr;
    final /* synthetic */ String $widgetId;
    final /* synthetic */ Ref.IntRef $width;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$appendPickedVideo$2(ImageNormalTabFragment imageNormalTabFragment, String str, String str2, TemplateFrameItem templateFrameItem, Ref.IntRef intRef, Ref.IntRef intRef2, Continuation<? super ImageNormalTabFragment$appendPickedVideo$2> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$widgetId = str;
        this.$videoUriStr = str2;
        this.$frameItem = templateFrameItem;
        this.$width = intRef;
        this.$height = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$appendPickedVideo$2(this.this$0, this.$widgetId, this.$videoUriStr, this.$frameItem, this.$width, this.$height, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fe  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        View view;
        Unit unit;
        View view2;
        Runnable runnable;
        String str;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        Object objC;
        final TemplateEditActivity templateEditActivity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        String str2 = null;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                    Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity");
                    TemplateEditActivity templateEditActivity2 = (TemplateEditActivity) fragmentActivityRequireActivity;
                    String strS0 = ((TemplateEditPresenter) templateEditActivity2.pa()).S0();
                    if (strS0 == null || StringsKt.isBlank(strS0)) {
                        hnp.g(this.this$0.TAG, "appendPickedVideo skip: blank scopedRoot widgetId=" + this.$widgetId);
                        iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                        unit = Unit.INSTANCE;
                        this.this$0.isMediaEditorActive = false;
                        view2 = this.this$0.getView();
                        if (view2 == null) {
                            return unit;
                        }
                        final ImageNormalTabFragment imageNormalTabFragment = this.this$0;
                        runnable = new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageNormalTabFragment.C1(imageNormalTabFragment);
                            }
                        };
                        Boxing.boxBoolean(view2.post(runnable));
                        return unit;
                    }
                    Context applicationContext = this.this$0.requireContext().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    IngestTrimmedVideoSlotUseCase ingestTrimmedVideoSlotUseCase = new IngestTrimmedVideoSlotUseCase(applicationContext);
                    String str3 = this.$widgetId;
                    str2 = this.$videoUriStr;
                    qnm qnmVarC1 = this.this$0.p0().c1();
                    TemplateFrameItem templateFrameItem = this.$frameItem;
                    int i3 = this.$width.element;
                    int i4 = this.$height.element;
                    com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ0 = this.this$0.q0();
                    if (aVarQ0 == null || !aVarQ0.getSupportsVideoDof()) {
                        str = str3;
                        z2 = false;
                    } else {
                        str = str3;
                        z2 = true;
                    }
                    com.heytap.health.watchface.business.creation.category.template.engine.palette.a aVarQ02 = this.this$0.q0();
                    if (aVarQ02 == null || !aVarQ02.getSupportsFrameSplit()) {
                        z3 = false;
                        i = i3;
                        z4 = false;
                    } else {
                        z3 = false;
                        i = i3;
                        z4 = true;
                    }
                    try {
                        this.L$0 = templateEditActivity2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(strS0);
                        this.label = 1;
                        try {
                            objC = ingestTrimmedVideoSlotUseCase.c(str, str2, strS0, qnmVarC1, templateFrameItem, i, i4, z2, z4, (1536 & 512) != 0 ? null : null, (1536 & 1024) != 0 ? TemplateSlotMediaType.VIDEO : null, this);
                            if (objC == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            templateEditActivity = templateEditActivity2;
                        } catch (Throwable th) {
                            th = th;
                            z = 0;
                            this.this$0.isMediaEditorActive = z;
                            view = this.this$0.getView();
                            if (view != null) {
                                final ImageNormalTabFragment imageNormalTabFragment2 = this.this$0;
                                Boxing.boxBoolean(view.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ImageNormalTabFragment.C1(imageNormalTabFragment2);
                                    }
                                }));
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = z3;
                        this.this$0.isMediaEditorActive = z;
                        view = this.this$0.getView();
                        if (view != null) {
                        }
                        throw th;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    TemplateEditActivity templateEditActivity3 = (TemplateEditActivity) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    templateEditActivity = templateEditActivity3;
                    objC = obj;
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) objC;
                if (templateImageItem == null) {
                    hnp.g(this.this$0.TAG, "appendPickedVideo ingest fail widgetId=" + this.$widgetId);
                    iin.e(this.this$0.getString(R$string.watch_face_video_save_fail));
                    unit = Unit.INSTANCE;
                    this.this$0.isMediaEditorActive = false;
                    view2 = this.this$0.getView();
                    if (view2 != null) {
                        final ImageNormalTabFragment imageNormalTabFragment3 = this.this$0;
                        runnable = new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageNormalTabFragment.C1(imageNormalTabFragment3);
                            }
                        };
                        Boxing.boxBoolean(view2.post(runnable));
                    }
                    return unit;
                }
                templateEditActivity.ec(Boxing.boxInt(0));
                List<TemplateImageItem> mutableList = CollectionsKt.toMutableList((Collection) this.this$0.p0().g1().getValue().getImage().b());
                mutableList.add(0, templateImageItem);
                this.this$0.p0().d2(mutableList, false);
                this.this$0.p0().D1(templateImageItem.getRelatedId(), templateImageItem.getDataSourceId(), Boxing.boxInt(0));
                View view3 = this.this$0.getView();
                if (view3 != null) {
                    Boxing.boxBoolean(view3.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            templateEditActivity.qc();
                        }
                    }));
                }
                hnp.d(this.this$0.TAG, "appendPickedVideo ingest ok widgetId=" + this.$widgetId);
                this.this$0.isMediaEditorActive = false;
                View view4 = this.this$0.getView();
                if (view4 != null) {
                    final ImageNormalTabFragment imageNormalTabFragment4 = this.this$0;
                    Boxing.boxBoolean(view4.post(new Runnable() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ImageNormalTabFragment.C1(imageNormalTabFragment4);
                        }
                    }));
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            z = str2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageNormalTabFragment$appendPickedVideo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
