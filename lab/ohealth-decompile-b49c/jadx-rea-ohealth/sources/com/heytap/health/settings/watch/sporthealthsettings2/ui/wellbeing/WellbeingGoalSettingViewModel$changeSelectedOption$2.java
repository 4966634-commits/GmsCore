package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeSelectedOption$2", f = "WellbeingGoalSettingViewModel.kt", i = {0, 0, 1, 1}, l = {84, 80}, m = "invokeSuspend", n = {"parts", "replace", "parts", "replace"}, s = {"L$0", "L$1", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nWellbeingGoalSettingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WellbeingGoalSettingViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel$changeSelectedOption$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n774#2:132\n865#2,2:133\n1563#2:135\n1634#2,3:136\n*S KotlinDebug\n*F\n+ 1 WellbeingGoalSettingViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel$changeSelectedOption$2\n*L\n73#1:132\n73#1:133,2\n74#1:135\n74#1:136,3\n*E\n"})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingViewModel$changeSelectedOption$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ List<Integer> $group;
    final /* synthetic */ int $type;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WellbeingGoalSettingViewModel this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeSelectedOption$2$1", f = "WellbeingGoalSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingViewModel$changeSelectedOption$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super DeviceSettings>, Object> {
        int label;
        final /* synthetic */ WellbeingGoalSettingViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = wellbeingGoalSettingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.this$0.p0().v();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super DeviceSettings> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingViewModel$changeSelectedOption$2(WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel, List<Integer> list, int i, Continuation<? super WellbeingGoalSettingViewModel$changeSelectedOption$2> continuation) {
        super(1, continuation);
        this.this$0 = wellbeingGoalSettingViewModel;
        this.$group = list;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WellbeingGoalSettingViewModel$changeSelectedOption$2(this.this$0, this.$group, this.$type, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        String str;
        WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List listSplit$default = StringsKt.split$default((CharSequence) this.this$0.X().getNewGoalSettingSelected().getSettingValue(), new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listSplit$default) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boxing.boxInt(Integer.parseInt(StringsKt.trim((CharSequence) it.next()).toString())));
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
            int size = mutableList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.$group.contains(mutableList.get(i2))) {
                    mutableList.set(i2, Boxing.boxInt(this.$type));
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(mutableList, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
            WellbeingGoalSettingViewModel wellbeingGoalSettingViewModel2 = this.this$0;
            SHSettingViewModel sHSettingViewModelP0 = wellbeingGoalSettingViewModel2.p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.NAP_NEWGOALSETTINGSELECTED;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, strJoinToString$default)));
            this.L$0 = SpillingKt.nullOutSpilledVariable(mutableList);
            this.L$1 = SpillingKt.nullOutSpilledVariable(strJoinToString$default);
            this.L$2 = wellbeingGoalSettingViewModel2;
            this.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, this);
            if (objA != coroutine_suspended) {
                str = strJoinToString$default;
                wellbeingGoalSettingViewModel = wellbeingGoalSettingViewModel2;
                list = mutableList;
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        wellbeingGoalSettingViewModel = (WellbeingGoalSettingViewModel) this.L$2;
        String str2 = (String) this.L$1;
        List list2 = (List) this.L$0;
        ResultKt.throwOnFailure(obj);
        list = list2;
        str = str2;
        objA = obj;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = SpillingKt.nullOutSpilledVariable(str);
        this.L$2 = null;
        this.label = 2;
        Object objB0 = wellbeingGoalSettingViewModel.B0((Integer) objA, anonymousClass1, this);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((WellbeingGoalSettingViewModel$changeSelectedOption$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
