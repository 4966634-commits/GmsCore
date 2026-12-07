package com.heytap.sports.share.repo;

import android.graphics.Bitmap;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.sporthealth.blib.weiget.share.vb.PicType;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$string;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.l53;
import com.oplus.aiunit.vision.t2n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y3a;
import com.oplus.aiunit.vision.z8b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/t2n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.sports.share.repo.OptionsRepository$queryTemplateList$2", f = "OptionsRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, ScreenMirrorSportProto.OPPO_SPORT_TYPE.TREADMILL_CLIMB_VALUE, FitnessProto$FitnessCmdId.HRV_SKIP_TODAY_VALUE, FitnessProto$FitnessCmdId.CMD_SUNLIGHT_DETAIL_VALUE}, m = "invokeSuspend", n = {"$this$coroutineScope", "sportName", "imagesAsync", "allSportDaysAsync", "sportDaysAsync", "mapTrackAsync", "sportMode", "$this$coroutineScope", "sportName", "imagesAsync", "allSportDaysAsync", "sportDaysAsync", "mapTrackAsync", "images", "sportMode", "$this$coroutineScope", "sportName", "imagesAsync", "allSportDaysAsync", "sportDaysAsync", "mapTrackAsync", "images", "sportMode", "allSportDays", "$this$coroutineScope", "sportName", "imagesAsync", "allSportDaysAsync", "sportDaysAsync", "mapTrackAsync", "images", "sportMode", "allSportDays", "sportDays"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2"})
@SourceDebugExtension({"SMAP\nOptionsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionsRepository.kt\ncom/heytap/sports/share/repo/OptionsRepository$queryTemplateList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1563#2:322\n1634#2,3:323\n774#2:326\n865#2,2:327\n*S KotlinDebug\n*F\n+ 1 OptionsRepository.kt\ncom/heytap/sports/share/repo/OptionsRepository$queryTemplateList$2\n*L\n237#1:322\n237#1:323,3\n237#1:326\n237#1:327,2\n*E\n"})
/* loaded from: classes7.dex */
final class OptionsRepository$queryTemplateList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends t2n>>, Object> {
    final /* synthetic */ OneTimeSport $oneTimeSport;
    final /* synthetic */ SportShareDataBean $shareDataBean;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ OptionsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionsRepository$queryTemplateList$2(OneTimeSport oneTimeSport, OptionsRepository optionsRepository, SportShareDataBean sportShareDataBean, Continuation<? super OptionsRepository$queryTemplateList$2> continuation) {
        super(2, continuation);
        this.$oneTimeSport = oneTimeSport;
        this.this$0 = optionsRepository;
        this.$shareDataBean = sportShareDataBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OptionsRepository$queryTemplateList$2 optionsRepository$queryTemplateList$2 = new OptionsRepository$queryTemplateList$2(this.$oneTimeSport, this.this$0, this.$shareDataBean, continuation);
        optionsRepository$queryTemplateList$2.L$0 = obj;
        return optionsRepository$queryTemplateList$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0215 A[LOOP:0: B:35:0x020e->B:37:0x0215, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0238  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        int iIntValue;
        Deferred deferredAsync$default;
        Object objAwait;
        Deferred deferred;
        Deferred deferred2;
        Deferred deferred3;
        Object objAwait2;
        List list;
        Deferred deferred4;
        Deferred deferred5;
        Deferred deferred6;
        String str2;
        Deferred deferred7;
        Object objAwait3;
        Deferred deferred8;
        int i;
        String str3;
        int i2;
        Object objAwait4;
        int i3;
        List list2;
        int i4;
        Iterator it;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$oneTimeSport == null) {
                iha.c("queryTemplateList oneTimeSport is null");
                return CollectionsKt.emptyList();
            }
            Pair pairE = this.this$0.e(this.$shareDataBean.getSportMode(), this.$oneTimeSport);
            str = (String) pairE.component1();
            iIntValue = ((Number) pairE.component2()).intValue();
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OptionsRepository$queryTemplateList$2$imagesAsync$1(this.this$0, null), 3, null);
            Deferred deferredAsync$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OptionsRepository$queryTemplateList$2$allSportDaysAsync$1(this.this$0, null), 3, null);
            Deferred deferredAsync$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OptionsRepository$queryTemplateList$2$sportDaysAsync$1(this.this$0, iIntValue, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new OptionsRepository$queryTemplateList$2$mapTrackAsync$1(this.this$0, this.$oneTimeSport, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = str;
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$3 = deferredAsync$default3;
            this.L$4 = deferredAsync$default4;
            this.L$5 = deferredAsync$default;
            this.I$0 = iIntValue;
            this.label = 1;
            objAwait = deferredAsync$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default3;
                deferred2 = deferredAsync$default4;
                deferred3 = deferredAsync$default2;
            }
            return coroutine_suspended;
        }
        if (i5 != 1) {
            if (i5 == 2) {
                int i6 = this.I$0;
                list = (List) this.L$6;
                Deferred deferred9 = (Deferred) this.L$5;
                Deferred deferred10 = (Deferred) this.L$4;
                Deferred deferred11 = (Deferred) this.L$3;
                deferred7 = (Deferred) this.L$2;
                String str4 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                iIntValue = i6;
                deferred4 = deferred11;
                deferred6 = deferred10;
                deferred5 = deferred9;
                str2 = str4;
                objAwait2 = obj;
                int iIntValue2 = ((Number) objAwait2).intValue();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = str2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred4);
                this.L$4 = SpillingKt.nullOutSpilledVariable(deferred6);
                this.L$5 = deferred5;
                this.L$6 = list;
                this.I$0 = iIntValue;
                this.I$1 = iIntValue2;
                this.label = 3;
                objAwait3 = deferred6.await(this);
                if (objAwait3 != coroutine_suspended) {
                    deferred8 = deferred4;
                    i = iIntValue2;
                    int i7 = iIntValue;
                    str3 = str2;
                    i2 = i7;
                    int iIntValue3 = ((Number) objAwait3).intValue();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = str3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(deferred8);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(deferred6);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(deferred5);
                    this.L$6 = list;
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.I$2 = iIntValue3;
                    this.label = 4;
                    objAwait4 = deferred5.await(this);
                    if (objAwait4 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i5 != 3) {
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i4 = this.I$2;
                i3 = this.I$1;
                list2 = (List) this.L$6;
                String str5 = (String) this.L$1;
                ResultKt.throwOnFailure(obj);
                str3 = str5;
                objAwait4 = obj;
                Bitmap bitmap = (Bitmap) objAwait4;
                List list3 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(new y3a(((PicType) it.next()).getPath(), false, 2, null));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((y3a) obj2).getCom.platform.account.webview.constant.Constants.KEY_WEB_URL java.lang.String().length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                iha.a("queryTemplateList templateSize=" + arrayList2.size() + ", allDays=" + i3 + ", days=" + i4);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(CollectionsKt.listOf((Object[]) new l53[]{new l53(w0h.j(R$string.sports_share_sport_check_in), i3, true), new l53(w0h.m(R$string.sports_share_detail_sport_check_in, str3), i4, false)}));
                arrayList3.add(new z8b(bitmap, R$drawable.share_template_item_map, false, 4, null));
                arrayList3.addAll(arrayList2);
                return arrayList3;
            }
            i = this.I$1;
            int i8 = this.I$0;
            List list4 = (List) this.L$6;
            deferred5 = (Deferred) this.L$5;
            deferred6 = (Deferred) this.L$4;
            Deferred deferred12 = (Deferred) this.L$3;
            deferred7 = (Deferred) this.L$2;
            str3 = (String) this.L$1;
            ResultKt.throwOnFailure(obj);
            i2 = i8;
            list = list4;
            deferred8 = deferred12;
            objAwait3 = obj;
            int iIntValue32 = ((Number) objAwait3).intValue();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = str3;
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred8);
            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred6);
            this.L$5 = SpillingKt.nullOutSpilledVariable(deferred5);
            this.L$6 = list;
            this.I$0 = i2;
            this.I$1 = i;
            this.I$2 = iIntValue32;
            this.label = 4;
            objAwait4 = deferred5.await(this);
            if (objAwait4 != coroutine_suspended) {
                i3 = i;
                list2 = list;
                i4 = iIntValue32;
                Bitmap bitmap2 = (Bitmap) objAwait4;
                List list32 = list2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list32, 10));
                it = list32.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayList22 = new ArrayList();
                while (r0.hasNext()) {
                }
                iha.a("queryTemplateList templateSize=" + arrayList22.size() + ", allDays=" + i3 + ", days=" + i4);
                ArrayList arrayList32 = new ArrayList();
                arrayList32.addAll(CollectionsKt.listOf((Object[]) new l53[]{new l53(w0h.j(R$string.sports_share_sport_check_in), i3, true), new l53(w0h.m(R$string.sports_share_detail_sport_check_in, str3), i4, false)}));
                arrayList32.add(new z8b(bitmap2, R$drawable.share_template_item_map, false, 4, null));
                arrayList32.addAll(arrayList22);
                return arrayList32;
            }
            return coroutine_suspended;
        }
        int i9 = this.I$0;
        deferredAsync$default = (Deferred) this.L$5;
        deferred2 = (Deferred) this.L$4;
        deferred = (Deferred) this.L$3;
        deferred3 = (Deferred) this.L$2;
        str = (String) this.L$1;
        ResultKt.throwOnFailure(obj);
        iIntValue = i9;
        objAwait = obj;
        List list5 = (List) objAwait;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = str;
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$4 = deferred2;
        this.L$5 = deferredAsync$default;
        this.L$6 = list5;
        this.I$0 = iIntValue;
        this.label = 2;
        objAwait2 = deferred.await(this);
        if (objAwait2 != coroutine_suspended) {
            Deferred deferred13 = deferredAsync$default;
            list = list5;
            deferred4 = deferred;
            deferred5 = deferred13;
            Deferred deferred14 = deferred3;
            deferred6 = deferred2;
            str2 = str;
            deferred7 = deferred14;
            int iIntValue22 = ((Number) objAwait2).intValue();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = str2;
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred7);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferred4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(deferred6);
            this.L$5 = deferred5;
            this.L$6 = list;
            this.I$0 = iIntValue;
            this.I$1 = iIntValue22;
            this.label = 3;
            objAwait3 = deferred6.await(this);
            if (objAwait3 != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends t2n>> continuation) {
        return ((OptionsRepository$queryTemplateList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
