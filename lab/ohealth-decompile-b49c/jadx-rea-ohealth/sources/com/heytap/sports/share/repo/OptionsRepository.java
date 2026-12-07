package com.heytap.sports.share.repo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.format.DateUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sporthealth.blib.weiget.share.vb.PicType;
import com.heytap.sporthealth.blib.weiget.share.vb.Sticker;
import com.heytap.sports.map.base.utils.SportRecordDataFormatUtils;
import com.heytap.sports.map.model.TrackPoint;
import com.heytap.sports.record.list.helper.DataHelper;
import com.heytap.sports.share.repo.OptionsRepository;
import com.oplus.aiunit.vision.CloudImgs;
import com.oplus.aiunit.vision.a9b;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pf0;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001 B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0087@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0017\u0010\u0016J+\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010&\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/heytap/sports/share/repo/OptionsRepository;", "", "Lcom/oplus/aiunit/vision/pf0;", "dataSource", "<init>", "(Lcom/oplus/aiunit/vision/pf0;)V", "", "pageCode", "cardCode", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/PicType;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "sportMode", "Lcom/heytap/sporthealth/blib/weiget/share/vb/Sticker;", CmcdData.OBJECT_TYPE_MANIFEST, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lkotlin/Pair;", "e", "(ILcom/heytap/databaseengine/model/OneTimeSport;)Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "f", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/pf0;", "b", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "c", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionsRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionsRepository.kt\ncom/heytap/sports/share/repo/OptionsRepository\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n351#2,9:322\n360#2,2:341\n51#3,10:331\n51#3,10:343\n51#3,10:357\n1563#4:353\n1634#4,3:354\n*S KotlinDebug\n*F\n+ 1 OptionsRepository.kt\ncom/heytap/sports/share/repo/OptionsRepository\n*L\n164#1:322,9\n164#1:341,2\n170#1:331,10\n103#1:343,10\n184#1:357,10\n110#1:353\n110#1:354,3\n*E\n"})
/* loaded from: classes7.dex */
public class OptionsRepository {
    public static final int d = 8;

    @NotNull
    public static Map<String, Long> e = new LinkedHashMap();
    public static long f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final pf0 dataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    public OptionsRepository(@NotNull pf0 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.dataSource = dataSource;
        this.tag = "share_repo";
    }

    public static final void i(String str, OptionsRepository optionsRepository, List<PicType> list, NetResult<List<CloudImgs>> netResult) {
        e.put(str, Long.valueOf(System.currentTimeMillis()));
        List<CloudImgs> body = netResult.body;
        Intrinsics.checkNotNullExpressionValue(body, "body");
        List<CloudImgs> list2 = body;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((CloudImgs) it.next()).a());
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        String strB = ExpandKt.b(listFlatten);
        hnh.m(optionsRepository.tag).B(str, strB);
        list.clear();
        list.addAll(listFlatten);
        iha.a("   queryCloudImgList succeed " + strB);
    }

    public static final void j(OptionsRepository optionsRepository, String str, List<PicType> list) {
        String strU = hnh.m(optionsRepository.tag).u(str, "");
        Intrinsics.checkNotNullExpressionValue(strU, "getString(...)");
        List list2 = null;
        try {
            if (strU.length() != 0) {
                list2 = (List) new Gson().fromJson(strU, new TypeToken<List<? extends PicType>>() { // from class: com.heytap.sports.share.repo.OptionsRepository$queryCloudImgList$inflateCache$$inlined$toListObj$1
                }.getType());
            }
        } catch (JsonSyntaxException e2) {
            iha.c("toListObj error " + e2.getMessage() + " > " + strU);
        }
        if (list2 != null) {
            list.addAll(list2);
        }
    }

    public static final void k(OptionsRepository optionsRepository, String str, String str2, String str3, List list) {
        try {
            NetResult<List<CloudImgs>> netResultA = optionsRepository.dataSource.c(MapsKt.mapOf(TuplesKt.to("pageCode", Objects.toString(str)), TuplesKt.to("cardCode", Objects.toString(str2)), TuplesKt.to("mobileUniqueId", xim.i()))).execute().a();
            if (netResultA != null) {
                i(str3, optionsRepository, list, netResultA);
            }
        } catch (Exception unused) {
        }
    }

    public static final List<Sticker> n(List<Sticker> list, int i, String str) {
        if (str == null || str.length() == 0) {
            return list;
        }
        String strOptString = new JSONObject(str).optString(String.valueOf(i), "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        List<Sticker> list2 = null;
        try {
            if (strOptString.length() != 0) {
                list2 = (List) new Gson().fromJson(strOptString, new TypeToken<List<? extends Sticker>>() { // from class: com.heytap.sports.share.repo.OptionsRepository$queryStickersList$parseData$$inlined$toListObj$1
                }.getType());
            }
        } catch (JsonSyntaxException e2) {
            iha.c("toListObj error " + e2.getMessage() + " > " + strOptString);
        }
        return list2 == null ? list : list2;
    }

    public final Pair<String, Integer> e(int sportMode, OneTimeSport oneTimeSport) {
        if (bfk.j(sportMode)) {
            return new Pair<>(w0h.j(R$string.lib_core_his_record_titles_run), 100);
        }
        if (bfk.d(sportMode)) {
            return new Pair<>(w0h.j(R$string.lib_core_his_record_titles_fit), 103);
        }
        SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(oneTimeSport.getMetaData(), SportMetaData.class);
        TrackMetadataStat trackMetadataStat = new TrackMetadataStat();
        trackMetadataStat.setSportMode(oneTimeSport.getSportMode());
        trackMetadataStat.setSportName(sportMetaData.getSportName());
        trackMetadataStat.setDeviceCategory(oneTimeSport.getDeviceType());
        trackMetadataStat.setRunExtra(sportMetaData.getRunExtra());
        DataHelper dataHelper = DataHelper.a;
        Context contextD = w0h.d();
        Intrinsics.checkNotNullExpressionValue(contextD, "getContext(...)");
        return new Pair<>(dataHelper.g(contextD, trackMetadataStat).component1(), Integer.valueOf(sportMode));
    }

    public final Bitmap f(OneTimeSport oneTimeSport) {
        try {
            List<TrackPoint> listF = SportRecordDataFormatUtils.f(oneTimeSport);
            iha.a("getMapTrace traceSize=" + listF.size());
            if (listF.isEmpty()) {
                return null;
            }
            a9b a9bVar = new a9b();
            if (!a9bVar.d(listF)) {
                return null;
            }
            int iA = oth.a(w0h.d(), 240.0f);
            return a9bVar.c(iA, iA, oth.a(w0h.d(), 8.0f), Color.parseColor("#FFFFFF"));
        } catch (Exception e2) {
            iha.g("getMapTrace", e2);
            return null;
        }
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public final Object g(@Nullable String str, @NotNull Continuation<? super List<DataType>> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        iha.a("==============parse DataTypeList==============");
        if (str == null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Collections.EMPTY_LIST));
        } else {
            List listEmptyList = null;
            try {
                if (str.length() != 0) {
                    listEmptyList = (List) new Gson().fromJson(str, new TypeToken<List<? extends DataType>>() { // from class: com.heytap.sports.share.repo.OptionsRepository$parseDataTypeList$lambda$4$$inlined$toListObj$1
                    }.getType());
                }
            } catch (JsonSyntaxException e2) {
                iha.c("toListObj error " + e2.getMessage() + " > " + str);
            }
            Result.Companion companion2 = Result.INSTANCE;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(listEmptyList));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x011f A[Catch: Exception -> 0x0123, TryCatch #1 {Exception -> 0x0123, blocks: (B:35:0x0117, B:37:0x011f, B:41:0x0126), top: B:49:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126 A[Catch: Exception -> 0x0123, TRY_LEAVE, TryCatch #1 {Exception -> 0x0123, blocks: (B:35:0x0117, B:37:0x011f, B:41:0x0126), top: B:49:0x0117 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @ExperimentalCoroutinesApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(@Nullable final String str, @Nullable final String str2, @NotNull Continuation<? super List<PicType>> continuation) {
        OptionsRepository$queryCloudImgList$1 optionsRepository$queryCloudImgList$1;
        OptionsRepository optionsRepository;
        Exception exc;
        String str3;
        List list;
        NetResult netResult;
        if (continuation instanceof OptionsRepository$queryCloudImgList$1) {
            optionsRepository$queryCloudImgList$1 = (OptionsRepository$queryCloudImgList$1) continuation;
            int i = optionsRepository$queryCloudImgList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                optionsRepository$queryCloudImgList$1.label = i - Integer.MIN_VALUE;
            } else {
                optionsRepository$queryCloudImgList$1 = new OptionsRepository$queryCloudImgList$1(this, continuation);
            }
        }
        Object objB = optionsRepository$queryCloudImgList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = optionsRepository$queryCloudImgList$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            iha.a("=============queryCloudImgList===============");
            iha.a("pageCode=" + str + ", cardCode=" + str2);
            final String str4 = "queryCloudImgList_403-" + str + "-" + str2;
            final ArrayList arrayList = new ArrayList();
            j(this, str4, arrayList);
            if (arrayList.size() > 0) {
                Long l = e.get(str4);
                if (DateUtils.isToday(l != null ? l.longValue() : 0L)) {
                    iha.a("queryCloudImgList isToday");
                    return arrayList;
                }
                ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.rpd
                    @Override // java.lang.Runnable
                    public final void run() {
                        OptionsRepository.k(this.i, str, str2, str4, arrayList);
                    }
                });
                iha.a("queryCloudImgList use cache and update in background");
                return arrayList;
            }
            optionsRepository = this;
            try {
                pf0 pf0Var = optionsRepository.dataSource;
                Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("pageCode", Objects.toString(str)), TuplesKt.to("cardCode", Objects.toString(str2)), TuplesKt.to("mobileUniqueId", xim.i()));
                optionsRepository$queryCloudImgList$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                optionsRepository$queryCloudImgList$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                optionsRepository$queryCloudImgList$1.L$2 = str4;
                optionsRepository$queryCloudImgList$1.L$3 = arrayList;
                optionsRepository$queryCloudImgList$1.label = 1;
                objB = pf0Var.b(mapMapOf, optionsRepository$queryCloudImgList$1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = str4;
                list = arrayList;
                netResult = (NetResult) objB;
                if (!netResult.isSucceed()) {
                }
            } catch (Exception e2) {
                exc = e2;
                str3 = str4;
                list = arrayList;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) optionsRepository$queryCloudImgList$1.L$3;
            str3 = (String) optionsRepository$queryCloudImgList$1.L$2;
            try {
                ResultKt.throwOnFailure(objB);
                optionsRepository = this;
                try {
                    netResult = (NetResult) objB;
                    if (!netResult.isSucceed()) {
                        i(str3, optionsRepository, list, netResult);
                        return list;
                    }
                    j(optionsRepository, str3, list);
                    iha.a("   queryCloudImgList error " + netResult);
                    return list;
                } catch (Exception e3) {
                    exc = e3;
                }
            } catch (Exception e4) {
                exc = e4;
                optionsRepository = this;
            }
        }
        j(optionsRepository, str3, list);
        iha.c(" ==> queryCloudImgList error " + exc.getMessage());
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(int i, Continuation<? super Integer> continuation) {
        OptionsRepository$querySportDays$1 optionsRepository$querySportDays$1;
        int size;
        if (continuation instanceof OptionsRepository$querySportDays$1) {
            optionsRepository$querySportDays$1 = (OptionsRepository$querySportDays$1) continuation;
            int i2 = optionsRepository$querySportDays$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                optionsRepository$querySportDays$1.label = i2 - Integer.MIN_VALUE;
            } else {
                optionsRepository$querySportDays$1 = new OptionsRepository$querySportDays$1(this, continuation);
            }
        }
        Object objC = optionsRepository$querySportDays$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = optionsRepository$querySportDays$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            LocalDate localDateOf = LocalDate.of(2019, 1, 1);
            Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
            long jX = z45.x(localDateOf);
            long jCurrentTimeMillis = System.currentTimeMillis();
            DataReadOptionV2 dataReadOptionV2 = new DataReadOptionV2();
            dataReadOptionV2.setStartTime(jX);
            dataReadOptionV2.setEndTime(jCurrentTimeMillis);
            dataReadOptionV2.setSsoid(bm.a().getSsoid());
            dataReadOptionV2.setDataTable(1041);
            dataReadOptionV2.setReadSportMode(i);
            dataReadOptionV2.setGroupUnitType(4);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOptionV2);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            optionsRepository$querySportDays$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOptionV2);
            optionsRepository$querySportDays$1.I$0 = i;
            optionsRepository$querySportDays$1.J$0 = jX;
            optionsRepository$querySportDays$1.J$1 = jCurrentTimeMillis;
            optionsRepository$querySportDays$1.label = 1;
            objC = qeh.c(sportHealthData, optionsRepository$querySportDays$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        CommonBackBean commonBackBean = (CommonBackBean) objC;
        if (commonBackBean.getErrorCode() == 0 && (commonBackBean.getObj() instanceof List)) {
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            size = ((List) obj).size();
        } else {
            size = 0;
        }
        return Boxing.boxInt(size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @ExperimentalCoroutinesApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(int i, @NotNull Continuation<? super List<Sticker>> continuation) {
        OptionsRepository$queryStickersList$1 optionsRepository$queryStickersList$1;
        List list;
        String str;
        if (continuation instanceof OptionsRepository$queryStickersList$1) {
            optionsRepository$queryStickersList$1 = (OptionsRepository$queryStickersList$1) continuation;
            int i2 = optionsRepository$queryStickersList$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                optionsRepository$queryStickersList$1.label = i2 - Integer.MIN_VALUE;
            } else {
                optionsRepository$queryStickersList$1 = new OptionsRepository$queryStickersList$1(this, continuation);
            }
        }
        Object obj = optionsRepository$queryStickersList$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = optionsRepository$queryStickersList$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            iha.a("===============queryStickersList > " + i + " =============");
            List list2 = Collections.EMPTY_LIST;
            try {
                if (DateUtils.isToday(f)) {
                    List<Sticker> listN = n(list2, i, hnh.m(this.tag).u("queryStickersList", ""));
                    Intrinsics.checkNotNullExpressionValue(listN, "queryStickersList$parseData(...)");
                    return listN;
                }
                pf0 pf0Var = this.dataSource;
                Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("switchType", "11"));
                optionsRepository$queryStickersList$1.L$0 = list2;
                optionsRepository$queryStickersList$1.L$1 = "queryStickersList";
                optionsRepository$queryStickersList$1.I$0 = i;
                optionsRepository$queryStickersList$1.label = 1;
                Object objA = pf0Var.a(mapMapOf, optionsRepository$queryStickersList$1);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = list2;
                obj = objA;
                str = "queryStickersList";
            } catch (Exception e2) {
                e = e2;
                list = list2;
                iha.c(" ==> queryStickersList error " + e.getMessage());
                Intrinsics.checkNotNull(list);
                return list;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = optionsRepository$queryStickersList$1.I$0;
            str = (String) optionsRepository$queryStickersList$1.L$1;
            list = (List) optionsRepository$queryStickersList$1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e3) {
                e = e3;
                iha.c(" ==> queryStickersList error " + e.getMessage());
                Intrinsics.checkNotNull(list);
                return list;
            }
        }
        NetResult netResult = (NetResult) obj;
        if (netResult.isSucceed()) {
            f = System.currentTimeMillis();
            hnh.m(this.tag).B(str, ((StickerData) netResult.body).getConfig());
        } else {
            iha.a("   queryCloudImgList error " + netResult);
        }
        List<Sticker> listN2 = n(list, i, ((StickerData) netResult.body).getConfig());
        Intrinsics.checkNotNullExpressionValue(listN2, "queryStickersList$parseData(...)");
        return listN2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionsRepository(pf0 pf0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            Object objB = k3h.b(pf0.class);
            Intrinsics.checkNotNullExpressionValue(objB, "getCommApi(...)");
            pf0Var = (pf0) objB;
        }
        this(pf0Var);
    }
}
