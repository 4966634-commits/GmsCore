package com.heytap.health.hrv.service;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.health.hrv.HrvService;
import com.heytap.health.hrv.R$drawable;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.heytap.health.hrv.service.HrvStateServiceImpl;
import com.heytap.health.hrv.viewmodel.AchievementSkipVM;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SkipToday;
import com.oplus.aiunit.vision.HrvDateRangeStat;
import com.oplus.aiunit.vision.HrvStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.hxg;
import com.oplus.aiunit.vision.l6h;
import com.oplus.aiunit.vision.xyg;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/hrv/HrvService")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/hrv/service/HrvStateServiceImpl;", "Lcom/heytap/health/health/hrv/HrvService;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "datas", "", "B3", "(Ljava/util/List;)I", "Lcom/oplus/aiunit/vision/srg;", "dateRange", "Lcom/oplus/aiunit/vision/fj9;", "Y2", "(Lcom/oplus/aiunit/vision/srg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "", "click", "Landroid/view/View;", "h0", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "init", "(Landroid/content/Context;)V", "", "skipToday", "v1", "(Ljava/lang/Object;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvStateServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvStateServiceImpl.kt\ncom/heytap/health/hrv/service/HrvStateServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1869#2,2:145\n1563#2:147\n1634#2,3:148\n1563#2:151\n1634#2,3:152\n774#2:155\n865#2,2:156\n*S KotlinDebug\n*F\n+ 1 HrvStateServiceImpl.kt\ncom/heytap/health/hrv/service/HrvStateServiceImpl\n*L\n66#1:145,2\n72#1:147\n72#1:148,3\n75#1:151\n75#1:152,3\n92#1:155\n92#1:156,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HrvStateServiceImpl implements HrvService {
    private final int B3(List<PhysicalMentalStat> datas) {
        int avgStress = 0;
        if (datas.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : datas) {
            if (((PhysicalMentalStat) obj).getAvgStress() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            avgStress += ((PhysicalMentalStat) it.next()).getAvgStress();
        }
        return avgStress / arrayList.size();
    }

    public static final void e4(COUICheckBox cOUICheckBox, Function1 function1, View view) {
        if (cOUICheckBox.isChecked()) {
            hnh.m("health_common_sp_name").D("health_pop_stress_physical_mental", true);
        }
        function1.invoke(Boolean.FALSE);
    }

    public static final void f4(COUICheckBox cOUICheckBox, Function1 function1, View view) {
        if (cOUICheckBox.isChecked()) {
            hnh.m("health_common_sp_name").D("health_pop_stress_physical_mental", true);
        }
        function1.invoke(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x01a6 -> B:21:0x01ad). Please report as a decompilation issue!!! */
    @Override // com.heytap.health.health.hrv.HrvService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Y2(@NotNull RelativeDateRange relativeDateRange, @NotNull Continuation<? super HrvDateRangeStat> continuation) {
        HrvStateServiceImpl$fetchDateRangeHrvStat$1 hrvStateServiceImpl$fetchDateRangeHrvStat$1;
        int i;
        int i2;
        LocalDate beforeStartDate;
        LocalDate beforeEndDate;
        LocalDate startDate;
        String ssoid;
        Iterator it;
        Job job;
        Job job2;
        Iterable iterable;
        Ref.ObjectRef objectRef;
        int i3;
        int i4;
        Ref.ObjectRef objectRef2;
        LocalDate localDate;
        List list;
        StressDetailRepository stressDetailRepository;
        if (continuation instanceof HrvStateServiceImpl$fetchDateRangeHrvStat$1) {
            hrvStateServiceImpl$fetchDateRangeHrvStat$1 = (HrvStateServiceImpl$fetchDateRangeHrvStat$1) continuation;
            int i5 = hrvStateServiceImpl$fetchDateRangeHrvStat$1.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.label = i5 - Integer.MIN_VALUE;
            } else {
                hrvStateServiceImpl$fetchDateRangeHrvStat$1 = new HrvStateServiceImpl$fetchDateRangeHrvStat$1(this, continuation);
            }
        }
        Object obj = hrvStateServiceImpl$fetchDateRangeHrvStat$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = hrvStateServiceImpl$fetchDateRangeHrvStat$1.label;
        if (i6 == 0) {
            i = 1;
            i2 = 0;
            ResultKt.throwOnFailure(obj);
            beforeStartDate = relativeDateRange.getBeforeStartDate();
            beforeEndDate = relativeDateRange.getBeforeEndDate();
            startDate = relativeDateRange.getStartDate();
            LocalDate endDate = relativeDateRange.getEndDate();
            StressDetailRepository stressDetailRepository2 = new StressDetailRepository();
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = new ArrayList();
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef4.element = new ArrayList();
            ssoid = bm.a().getSsoid();
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HrvStateServiceImpl$fetchDateRangeHrvStat$beforeJob$1(objectRef3, stressDetailRepository2, ssoid, beforeStartDate, beforeEndDate, 4, null), 3, null);
            Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new HrvStateServiceImpl$fetchDateRangeHrvStat$afterJob$1(objectRef4, stressDetailRepository2, ssoid, startDate, endDate, 4, null), 3, null);
            List listListOf = CollectionsKt.listOf((Object[]) new Job[]{jobLaunch$default, jobLaunch$default2});
            List list2 = listListOf;
            it = list2.iterator();
            job = jobLaunch$default2;
            job2 = jobLaunch$default;
            iterable = list2;
            objectRef = objectRef3;
            i3 = 4;
            i4 = 0;
            objectRef2 = objectRef4;
            localDate = endDate;
            list = listListOf;
            stressDetailRepository = stressDetailRepository2;
            if (it.hasNext()) {
            }
        } else {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i4 = hrvStateServiceImpl$fetchDateRangeHrvStat$1.I$1;
            i3 = hrvStateServiceImpl$fetchDateRangeHrvStat$1.I$0;
            it = (Iterator) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$13;
            iterable = (Iterable) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$12;
            List list3 = (List) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$11;
            Job job3 = (Job) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$10;
            Job job4 = (Job) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$9;
            String str = (String) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$8;
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$7;
            Ref.ObjectRef objectRef6 = (Ref.ObjectRef) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$6;
            StressDetailRepository stressDetailRepository3 = (StressDetailRepository) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$5;
            localDate = (LocalDate) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$4;
            LocalDate localDate2 = (LocalDate) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$3;
            LocalDate localDate3 = (LocalDate) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$2;
            LocalDate localDate4 = (LocalDate) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$1;
            RelativeDateRange relativeDateRange2 = (RelativeDateRange) hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$0;
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository4 = stressDetailRepository3;
            int i7 = 1;
            Ref.ObjectRef objectRef7 = objectRef5;
            job2 = job4;
            list = list3;
            beforeStartDate = localDate4;
            startDate = localDate2;
            ssoid = str;
            job = job3;
            beforeEndDate = localDate3;
            relativeDateRange = relativeDateRange2;
            objectRef = objectRef6;
            objectRef2 = objectRef7;
            i2 = 0;
            i = i7;
            stressDetailRepository = stressDetailRepository4;
            if (it.hasNext()) {
                Object next = it.next();
                LocalDate localDate5 = localDate;
                Job job5 = (Job) next;
                stressDetailRepository4 = stressDetailRepository;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$0 = SpillingKt.nullOutSpilledVariable(relativeDateRange);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$1 = SpillingKt.nullOutSpilledVariable(beforeStartDate);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$2 = SpillingKt.nullOutSpilledVariable(beforeEndDate);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$3 = SpillingKt.nullOutSpilledVariable(startDate);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$4 = SpillingKt.nullOutSpilledVariable(localDate5);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$5 = SpillingKt.nullOutSpilledVariable(stressDetailRepository4);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$6 = objectRef;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$7 = objectRef2;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$8 = SpillingKt.nullOutSpilledVariable(ssoid);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$9 = SpillingKt.nullOutSpilledVariable(job2);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$10 = SpillingKt.nullOutSpilledVariable(job);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$11 = SpillingKt.nullOutSpilledVariable(list);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$12 = SpillingKt.nullOutSpilledVariable(iterable);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$13 = it;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$14 = SpillingKt.nullOutSpilledVariable(next);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.L$15 = SpillingKt.nullOutSpilledVariable(job5);
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.I$0 = i3;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.I$1 = i4;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.I$2 = i2;
                i7 = i;
                hrvStateServiceImpl$fetchDateRangeHrvStat$1.label = i7;
                if (job5.join(hrvStateServiceImpl$fetchDateRangeHrvStat$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                localDate = localDate5;
                objectRef7 = objectRef2;
                objectRef6 = objectRef;
                relativeDateRange2 = relativeDateRange;
                relativeDateRange = relativeDateRange2;
                objectRef = objectRef6;
                objectRef2 = objectRef7;
                i2 = 0;
                i = i7;
                stressDetailRepository = stressDetailRepository4;
                if (it.hasNext()) {
                    HrvStat hrvStat = new HrvStat(0L, B3((List) objectRef.element), 0);
                    HrvStat hrvStat2 = new HrvStat(0L, B3((List) objectRef2.element), 0);
                    Iterable<PhysicalMentalStat> iterable2 = (Iterable) objectRef.element;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                    for (PhysicalMentalStat physicalMentalStat : iterable2) {
                        arrayList.add(new HrvStat(h55.a(physicalMentalStat.getDate()), physicalMentalStat.getAvgStress(), physicalMentalStat.getStressState()));
                    }
                    Iterable<PhysicalMentalStat> iterable3 = (Iterable) objectRef2.element;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
                    for (PhysicalMentalStat physicalMentalStat2 : iterable3) {
                        arrayList2.add(new HrvStat(h55.a(physicalMentalStat2.getDate()), physicalMentalStat2.getAvgStress(), physicalMentalStat2.getStressState()));
                    }
                    return new HrvDateRangeStat(hrvStat, hrvStat2, arrayList, arrayList2);
                }
            }
        }
    }

    @Override // com.heytap.health.health.hrv.HrvService
    @NotNull
    public View h0(@NotNull Context context, @NotNull final Function1<? super Boolean, Unit> click) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(click, "click");
        View viewInflate = View.inflate(context, R$layout.health_hrv_stress_update, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.health_hrv_stress_description_icon);
        final COUICheckBox cOUICheckBox = (COUICheckBox) viewInflate.findViewById(R$id.hrv_stress_cb_no_notice);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_stress_cancel);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_stress_start);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvStateServiceImpl.e4(cOUICheckBox, click, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sk9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HrvStateServiceImpl.f4(cOUICheckBox, click, view);
            }
        });
        hxg<GifDrawable> hxgVarO0 = a.t(context).k().O0(Integer.valueOf(R$drawable.health_hrv_ani_stress_2_hrv));
        int i = R$drawable.health_hrv_stress_description_icon;
        hxgVarO0.j(i).d0(i).a(new xyg().s0(new l6h(40))).I0(imageView);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }

    @Override // com.heytap.health.health.hrv.HrvService
    public void v1(@NotNull Object skipToday) {
        Intrinsics.checkNotNullParameter(skipToday, "skipToday");
        if (skipToday instanceof FitnessProtoV2$SkipToday) {
            new AchievementSkipVM().w((FitnessProtoV2$SkipToday) skipToday);
        }
    }
}
