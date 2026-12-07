package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.fragment.app.FragmentActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditActivity;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TimeRenderMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment$manageLauncher$1$1", f = "ImageNormalTabFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 2}, l = {285, 301, 306}, m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "item$iv", "item", "styleId", "widgetId", "$i$f$forEachIndexed", "index$iv", "index", "$i$a$-forEachIndexed-ImageNormalTabFragment$manageLauncher$1$1$1", "addedVideos", "scopedRoot", "addedVideos"}, s = {"L$0", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nImageNormalTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$manageLauncher$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1224:1\n1878#2,2:1225\n1880#2:1228\n774#2:1229\n865#2,2:1230\n1#3:1227\n*S KotlinDebug\n*F\n+ 1 ImageNormalTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageNormalTabFragment$manageLauncher$1$1\n*L\n282#1:1225,2\n282#1:1228\n292#1:1229\n292#1:1230,2\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$manageLauncher$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TemplateImageItem> $newItems;
    final /* synthetic */ Map<String, String> $pendingStyles;
    final /* synthetic */ Set<String> $previousIds;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$manageLauncher$1$1(ImageNormalTabFragment imageNormalTabFragment, List<TemplateImageItem> list, Map<String, String> map, Set<String> set, Continuation<? super ImageNormalTabFragment$manageLauncher$1$1> continuation) {
        super(2, continuation);
        this.this$0 = imageNormalTabFragment;
        this.$newItems = list;
        this.$pendingStyles = map;
        this.$previousIds = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageNormalTabFragment$manageLauncher$1$1(this.this$0, this.$newItems, this.$pendingStyles, this.$previousIds, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e1, code lost:
    
        if (r7.p0(r15, r2, r4, r18) == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b7, code lost:
    
        if (r2.m0(r18) == r1) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea  */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e5 -> B:33:0x00e6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ImageNormalTabFragment imageNormalTabFragment;
        Iterator it;
        Iterable iterable;
        int i;
        Map<String, String> map;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        TemplateEditPresenter templateEditPresenter;
        String widgetId;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.p0().d2(this.$newItems, false);
            List<TemplateImageItem> list = this.$newItems;
            Map<String, String> map2 = this.$pendingStyles;
            imageNormalTabFragment = this.this$0;
            it = list.iterator();
            iterable = list;
            i = 0;
            map = map2;
            i2 = 0;
            if (it.hasNext()) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            i = this.I$1;
            i2 = this.I$0;
            it = (Iterator) this.L$3;
            imageNormalTabFragment = (ImageNormalTabFragment) this.L$2;
            map = (Map) this.L$1;
            iterable = (Iterable) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (it.hasNext()) {
                Object next = it.next();
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) next;
                String widgetId2 = templateImageItem.getWidgetId();
                if (widgetId2 != null) {
                    String str2 = !StringsKt.isBlank(widgetId2) ? widgetId2 : null;
                    if (str2 != null && (str = map.get(str2)) != null) {
                        TemplateEditViewModel templateEditViewModelP0 = imageNormalTabFragment.p0();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                        this.L$1 = map;
                        this.L$2 = imageNormalTabFragment;
                        this.L$3 = it;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(next);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(str2);
                        this.I$0 = i2;
                        this.I$1 = i4;
                        this.I$2 = i;
                        this.I$3 = 0;
                        this.label = 1;
                    }
                }
                i = i4;
                if (it.hasNext()) {
                    List<TemplateImageItem> list2 = this.$newItems;
                    Set<String> set = this.$previousIds;
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        TemplateImageItem templateImageItem2 = (TemplateImageItem) obj2;
                        if (templateImageItem2.isVideoSlot() && (widgetId = templateImageItem2.getWidgetId()) != null) {
                            if (StringsKt.isBlank(widgetId)) {
                                widgetId = null;
                            }
                            if (widgetId != null) {
                                if (!set.contains(widgetId)) {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty() || this.this$0.p0().g1().getValue().getTimeRender().getMode() != TimeRenderMode.SMART) {
                        TemplateEditViewModel templateEditViewModelP02 = this.this$0.p0();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 3;
                    } else {
                        FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                        TemplateEditActivity templateEditActivity = fragmentActivityRequireActivity instanceof TemplateEditActivity ? (TemplateEditActivity) fragmentActivityRequireActivity : null;
                        String strS0 = (templateEditActivity == null || (templateEditPresenter = (TemplateEditPresenter) templateEditActivity.pa()) == null) ? null : templateEditPresenter.S0();
                        TemplateEditViewModel templateEditViewModelP03 = this.this$0.p0();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(strS0);
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.label = 2;
                        if (templateEditViewModelP03.r0(arrayList, strS0, this) != coroutine_suspended) {
                            arrayList2 = arrayList;
                            arrayList = arrayList2;
                            TemplateEditViewModel templateEditViewModelP022 = this.this$0.p0();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.label = 3;
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ?? r2 = (List) this.L$0;
        ResultKt.throwOnFailure(obj);
        arrayList2 = r2;
        arrayList = arrayList2;
        TemplateEditViewModel templateEditViewModelP0222 = this.this$0.p0();
        this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
        this.L$1 = null;
        this.L$2 = null;
        this.L$3 = null;
        this.L$4 = null;
        this.L$5 = null;
        this.L$6 = null;
        this.L$7 = null;
        this.label = 3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImageNormalTabFragment$manageLauncher$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
