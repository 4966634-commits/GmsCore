package com.heytap.sports.record.details.vm;

import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.health.sport.SportChartDataUtils;
import com.heytap.sports.record.details.widget.SegmentTableColumnType;
import com.oplus.aiunit.vision.SegmentItem;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.lxh;
import com.oplus.aiunit.vision.nk8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportRecordViewModel$calculateSegmentData$1", f = "SportRecordViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportRecordViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel$calculateSegmentData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,709:1\n1869#2:710\n774#2:711\n865#2,2:712\n1870#2:714\n*S KotlinDebug\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel$calculateSegmentData$1\n*L\n414#1:710\n453#1:711\n453#1:712,2\n414#1:714\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordViewModel$calculateSegmentData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OneTimeSport $oneTimeSport;
    int label;
    final /* synthetic */ SportRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordViewModel$calculateSegmentData$1(OneTimeSport oneTimeSport, SportRecordViewModel sportRecordViewModel, Continuation<? super SportRecordViewModel$calculateSegmentData$1> continuation) {
        super(2, continuation);
        this.$oneTimeSport = oneTimeSport;
        this.this$0 = sportRecordViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$7(Map.Entry entry) {
        return entry.getKey() + "(" + ((List) entry.getValue()).size() + "):" + CollectionsKt.joinToString$default((Iterable) entry.getValue(), null, null, null, 0, null, new Function1() { // from class: com.heytap.sports.record.details.vm.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportRecordViewModel$calculateSegmentData$1.invokeSuspend$lambda$7$lambda$6((List) obj);
            }
        }, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$7$lambda$6(List list) {
        return String.valueOf(list.size());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordViewModel$calculateSegmentData$1(this.$oneTimeSport, this.this$0, continuation);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ba, code lost:
    
        if (r4 != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
    
        r24 = r13;
        r13 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        if (r4 != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        r24 = r13;
        r13 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ca, code lost:
    
        r24 = r13;
        r13 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0103, code lost:
    
        if (r4 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0106, code lost:
    
        if (r4 == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0109, code lost:
    
        if (r4 == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016f A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        String metaData;
        Iterator it;
        boolean z;
        int i;
        int i2;
        int i3;
        List arrayList;
        List<List<SegmentItem>> listA0;
        String runExtra;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("SportRecordViewModel", "calculateSegmentData start!");
        OneTimeSport oneTimeSport = this.$oneTimeSport;
        if (oneTimeSport == null || (metaData = oneTimeSport.getMetaData()) == null) {
            metaData = "";
        }
        SportMetaData sportMetaData = (SportMetaData) nk8.a(metaData, SportMetaData.class);
        List<List<SegmentItem>> listA02 = null;
        RunExtra runExtra2 = (sportMetaData == null || (runExtra = sportMetaData.getRunExtra()) == null) ? null : (RunExtra) nk8.a(runExtra, RunExtra.class);
        boolean zL = fwk.L();
        boolean z2 = !zL;
        OneTimeSport oneTimeSport2 = this.$oneTimeSport;
        int sportMode = oneTimeSport2 != null ? oneTimeSport2.getSportMode() : -1;
        List<SegmentTableColumnType> listY = lxh.Y(sportMode);
        if (this.$oneTimeSport == null || runExtra2 == null || listY.isEmpty()) {
            this.this$0.T().setValue(MapsKt.emptyMap());
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<Integer, Map<String, List<Integer>>> mapM = SportChartDataUtils.a.m(this.$oneTimeSport.getData());
            this.this$0.D(mapM);
            int subType = runExtra2.getSubType();
            boolean z3 = false;
            int i4 = 7;
            int i5 = 1;
            if (subType != 1) {
                int i6 = 2;
                if (subType == 2) {
                    Set<Map.Entry<Integer, Map<String, List<Integer>>>> setEntrySet = mapM.entrySet();
                    SportRecordViewModel sportRecordViewModel = this.this$0;
                    OneTimeSport oneTimeSport3 = this.$oneTimeSport;
                    Iterator it2 = setEntrySet.iterator();
                    List<List<SegmentItem>> listA03 = null;
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        switch (((Number) entry.getKey()).intValue()) {
                            case 1:
                                break;
                            case 2:
                                break;
                            case 3:
                                break;
                            case 4:
                                listA02 = lxh.a0(listY, sportRecordViewModel.F(sportRecordViewModel.H((Map) entry.getValue()), sportMode), z3, z2);
                                it = it2;
                                z = zL;
                                i = i4;
                                i2 = i6;
                                break;
                            case 5:
                                listA03 = lxh.a0(listY, sportRecordViewModel.F(sportRecordViewModel.H((Map) entry.getValue()), sportMode), z3, z2);
                                it = it2;
                                z = zL;
                                i = i4;
                                i2 = i6;
                                break;
                            case 6:
                                i2 = i6;
                                i3 = 3;
                                if (oneTimeSport3.getSportMode() == i4 && i3 == i4) {
                                    i = i4;
                                    arrayList = new ArrayList();
                                    for (Object obj2 : listY) {
                                        Iterator it3 = it2;
                                        boolean z4 = zL;
                                        if (((SegmentTableColumnType) obj2) != SegmentTableColumnType.GROUP) {
                                            arrayList.add(obj2);
                                        }
                                        it2 = it3;
                                        zL = z4;
                                    }
                                    it = it2;
                                    z = zL;
                                } else {
                                    it = it2;
                                    z = zL;
                                    i = i4;
                                    arrayList = listY;
                                }
                                listA0 = lxh.a0(arrayList, sportRecordViewModel.F(sportRecordViewModel.H((Map) entry.getValue()), sportMode), false, z2);
                                if (listA0.isEmpty()) {
                                    linkedHashMap.put(Boxing.boxInt(i3), listA0);
                                    break;
                                } else {
                                    break;
                                }
                            case 7:
                            default:
                                it = it2;
                                z = zL;
                                i = i4;
                                i2 = i6;
                                break;
                            case 8:
                                break;
                            case 9:
                                break;
                            case 10:
                                break;
                            case 11:
                                i2 = i6;
                                i3 = i5;
                                if (oneTimeSport3.getSportMode() == i4) {
                                    it = it2;
                                    z = zL;
                                    i = i4;
                                    arrayList = listY;
                                    listA0 = lxh.a0(arrayList, sportRecordViewModel.F(sportRecordViewModel.H((Map) entry.getValue()), sportMode), false, z2);
                                    if (listA0.isEmpty()) {
                                    }
                                }
                                break;
                            case 12:
                                i2 = i6;
                                i3 = i4;
                                if (oneTimeSport3.getSportMode() == i4) {
                                }
                                break;
                        }
                        i6 = i2;
                        i4 = i;
                        it2 = it;
                        zL = z;
                        z3 = false;
                        i5 = 1;
                    }
                    int i7 = i6;
                    Collection collection = (Collection) linkedHashMap.get(Boxing.boxInt(3));
                    if (collection == null || collection.isEmpty()) {
                        List<List<SegmentItem>> list = listA02;
                        if (list == null || list.isEmpty()) {
                            List<List<SegmentItem>> list2 = listA03;
                            if (list2 != null && !list2.isEmpty()) {
                                Integer numBoxInt = Boxing.boxInt(i7);
                                Intrinsics.checkNotNull(listA03);
                                linkedHashMap.put(numBoxInt, listA03);
                            }
                        } else {
                            Integer numBoxInt2 = Boxing.boxInt(i7);
                            Intrinsics.checkNotNull(listA02);
                            linkedHashMap.put(numBoxInt2, listA02);
                        }
                    }
                }
            } else {
                Map<String, List<Integer>> map = mapM.get(Boxing.boxInt(7));
                if (map != null) {
                    SportRecordViewModel sportRecordViewModel2 = this.this$0;
                    linkedHashMap.put(Boxing.boxInt(0), lxh.a0(listY, sportRecordViewModel2.F(sportRecordViewModel2.H(map), sportMode), true, z2));
                }
            }
            f2b.o("SportRecordViewModel", "calculateSegmentData end!" + CollectionsKt.joinToString$default(linkedHashMap.entrySet(), null, null, null, 0, null, new Function1() { // from class: com.heytap.sports.record.details.vm.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return SportRecordViewModel$calculateSegmentData$1.invokeSuspend$lambda$7((Map.Entry) obj3);
                }
            }, 31, null));
            this.this$0.T().setValue(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordViewModel$calculateSegmentData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
