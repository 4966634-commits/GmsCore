package com.heytap.sports.record.vo2max;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.cloud.sdk.cloudstorage.common.ErrorInfo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.track.quality.QualityTrack;
import com.heytap.health.base.track.quality.Scenes;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.workout.WorkoutProto$Vo2MaxData;
import com.heytap.health.vo2.jni.MyVo2;
import com.heytap.health.vo2.jni.Vo2LogListener;
import com.heytap.health.vo2.para.Input;
import com.heytap.health.vo2.para.Output;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.heytap.sports.record.vo2max.Vo2MaxUtil;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bpo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.v2b;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u00172\n\u0010\u001c\u001a\u00060\u001aj\u0002`\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"JO\u0010-\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020,\u0018\u00010+2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010&\u001a\u00020$2\u001a\u0010*\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020)0(\u0018\u00010'H\u0002¢\u0006\u0004\b-\u0010.J1\u00100\u001a\u00020/2\u0018\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020)0(0'2\u0006\u0010\u0011\u001a\u00020)H\u0002¢\u0006\u0004\b0\u00101J9\u00102\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020)0(\u0018\u00010'2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u00010(H\u0002¢\u0006\u0004\b2\u00103J#\u00104\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0(2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020/2\b\u00108\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0017¢\u0006\u0004\b;\u0010\u0003JE\u0010C\u001a\u00020\u00172\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)2\u0018\u0010@\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0'\u0012\u0004\u0012\u00020\u00170>2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170A¢\u0006\u0004\bC\u0010DJ\u001c\u0010F\u001a\u0004\u0018\u00010\u001f2\b\u0010E\u001a\u0004\u0018\u00010$H\u0086@¢\u0006\u0004\bF\u0010GJà\u0001\u0010V\u001a\u00020\u00172\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00170A2#\u0010L\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020/0>2#\u0010N\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020/0>2#\u0010P\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(O\u0012\u0004\u0012\u00020/0>2#\u0010R\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(Q\u0012\u0004\u0012\u00020/0>2!\u0010T\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020\u00170>2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00170A¢\u0006\u0004\bV\u0010WJ\u0019\u0010X\u001a\u0004\u0018\u00010)2\b\u0010K\u001a\u0004\u0018\u00010$¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00052\b\u0010M\u001a\u0004\u0018\u00010$¢\u0006\u0004\bZ\u0010[J\u0019\u0010\\\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\\\u0010[J\u0019\u0010]\u001a\u0004\u0018\u00010\u00052\b\u0010Q\u001a\u0004\u0018\u00010$¢\u0006\u0004\b]\u0010[J+\u0010_\u001a\u0004\u0018\u00010\u000e2\u0006\u0010%\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010^\u001a\u0004\u0018\u00010$¢\u0006\u0004\b_\u0010`JG\u0010c\u001a\u00020\b2\u0006\u0010a\u001a\u00020)2\b\u0010K\u001a\u0004\u0018\u00010)2\b\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010\u00052\b\u0010Q\u001a\u0004\u0018\u00010\u00052\b\u0010b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020/2\b\u00108\u001a\u0004\u0018\u00010$¢\u0006\u0004\be\u0010:J\u000f\u0010f\u001a\u0004\u0018\u00010$¢\u0006\u0004\bf\u0010gJm\u0010m\u001a\u00020/2\b\u00108\u001a\u0004\u0018\u00010$2\u0006\u0010h\u001a\u00020)2\u0006\u0010j\u001a\u00020i2!\u0010k\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u00170>2!\u0010l\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020\u00170>¢\u0006\u0004\bm\u0010nJ'\u0010q\u001a\u00020\u00172\u0006\u0010o\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010$2\u0006\u0010p\u001a\u00020/¢\u0006\u0004\bq\u0010rJB\u0010u\u001a\u00020\u00172\u0006\u0010o\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u00010$2!\u0010t\u001a\u001d\u0012\u0013\u0012\u00110/¢\u0006\f\bI\u0012\b\bJ\u0012\u0004\b\b(s\u0012\u0004\u0012\u00020\u00170>¢\u0006\u0004\bu\u0010vJ$\u0010x\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010w\u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010~\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R*\u0010\u0083\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020/0\u007f0'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, d2 = {"Lcom/heytap/sports/record/vo2max/Vo2MaxUtil;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "", "I", "()Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/vo2/para/UserInfo;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/vo2/para/UserInfo;)Lcom/heytap/health/vo2/para/UserInfo;", "Lcom/heytap/health/vo2/para/Input;", "j", "(Lcom/heytap/health/vo2/para/Input;)Lcom/heytap/health/vo2/para/Input;", "Lcom/heytap/health/vo2/para/Output;", "k", "(Lcom/heytap/health/vo2/para/Output;)Lcom/heytap/health/vo2/para/Output;", "time", "userInfo", "input", "", "res", "out", "", "y", "(ILcom/heytap/health/vo2/para/UserInfo;Lcom/heytap/health/vo2/para/Input;SLcom/heytap/health/vo2/para/Output;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "N", "(Ljava/lang/StringBuilder;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "sportRecord", "q", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Lcom/heytap/health/vo2/para/Input;", "", "", "data", "key", "", "", "", "pauseTimeList", "", "", "n", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/Map;", "", "v", "(Ljava/util/List;J)Z", "G", "(Ljava/util/Map;)Ljava/util/List;", UserInfo.SEX_FEMALE, "(Ljava/lang/String;)Ljava/util/Map;", "P", "(Ljava/lang/String;)[Ljava/lang/String;", IDeviceEvent.FLAG_MAC, "D", "(Ljava/lang/String;)Z", "u", "lastUpdateTime", "currentTimeMillis", "Lkotlin/Function1;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "onSuccess", "Lkotlin/Function0;", "onFailure", "J", "(JJLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "sportRecordId", "H", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSSOID", "Lkotlin/ParameterName;", "name", DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, "setBirthday", "gender", "setGender", "weight", "setWeight", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "setHeight", "hr", "setRestHr", "updateSuccess", "K", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)Ljava/lang/Long;", "o", "(Ljava/lang/String;)Ljava/lang/Integer;", "t", TtmlNode.TAG_P, "checksumStr", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/heytap/health/vo2/para/UserInfo;Ljava/lang/String;)Lcom/heytap/health/vo2/para/Output;", "startTimestamp", "hrRest", CmcdData.STREAMING_FORMAT_SS, "(JLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/heytap/health/vo2/para/UserInfo;", "w", "r", "()Ljava/lang/String;", "endTime", "", "vo2max", "success", StravaActivity.ERROR, UserInfo.SEX_OTHER, "(Ljava/lang/String;JFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "ssoid", "send", "L", "(Ljava/lang/String;Ljava/lang/String;Z)V", "needSync", "callback", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "oneTimeSport", "M", "(Lcom/heytap/health/vo2/para/Output;Lcom/heytap/databaseengine/model/OneTimeSport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Z", "sIsDebug", "c", "logInited", "Lkotlin/reflect/KFunction1;", "Lcom/oplus/aiunit/vision/uv5;", "d", "Ljava/util/List;", "supportSyncVo2Max", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVo2MaxUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vo2MaxUtil.kt\ncom/heytap/sports/record/vo2max/Vo2MaxUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,835:1\n37#2:836\n36#2,3:837\n37#2:840\n36#2,3:841\n1869#3,2:844\n*S KotlinDebug\n*F\n+ 1 Vo2MaxUtil.kt\ncom/heytap/sports/record/vo2max/Vo2MaxUtil\n*L\n642#1:836\n642#1:837,3\n684#1:840\n684#1:841,3\n712#1:844,2\n*E\n"})
/* loaded from: classes7.dex */
public final class Vo2MaxUtil {

    /* renamed from: c, reason: from kotlin metadata */
    public static boolean logInited;

    @NotNull
    public static final Vo2MaxUtil a = new Vo2MaxUtil();

    /* renamed from: b, reason: from kotlin metadata */
    public static final boolean sIsDebug = ml0.n();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<KFunction<Boolean>> supportSyncVo2Max = CollectionsKt.listOf((Object[]) new KFunction[]{Vo2MaxUtil$supportSyncVo2Max$1.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$2.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$3.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$4.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$5.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$6.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$7.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$8.INSTANCE, Vo2MaxUtil$supportSyncVo2Max$9.INSTANCE});
    public static final int e = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T, R> implements g98 {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public a(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean apply(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String str = this.i;
            if (str == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(hnh.m("com.heytap.health.sport.vo2max.calculate.service").g((this.j + str) + "hasVo2Max"));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxUtil$b", "Lcom/oplus/aiunit/vision/yv0;", "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Z)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<Boolean> {
        public final /* synthetic */ Function1<Boolean, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Boolean, Unit> function1) {
            this.i = function1;
        }

        public void a(boolean result) {
            this.i.invoke(Boolean.valueOf(result));
        }

        @Override // com.oplus.aiunit.vision.yv0
        public /* bridge */ /* synthetic */ void next(Boolean bool) {
            a(bool.booleanValue());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxUtil$c", "Lcom/heytap/health/vo2/jni/Vo2LogListener;", "", "p0", "", "debug", "(Ljava/lang/String;)V", "info", StravaActivity.ERROR, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Vo2LogListener {
        @Override // com.heytap.health.vo2.jni.Vo2LogListener
        public void debug(String p0) {
            bpo.a.b("MyVo2", "MyVo2" + p0);
        }

        @Override // com.heytap.health.vo2.jni.Vo2LogListener
        public void error(String p0) {
            if (Vo2MaxUtil.sIsDebug) {
                bpo.a.a("MyVo2", "MyVo2" + p0);
                return;
            }
            v2b.c("MyVo2", "MyVo2" + p0);
            f2b.g("MyVo2", "MyVo2" + p0);
        }

        @Override // com.heytap.health.vo2.jni.Vo2LogListener
        public void info(String p0) {
            if (Vo2MaxUtil.sIsDebug) {
                bpo.a.b("MyVo2", "MyVo2" + p0);
                return;
            }
            v2b.e("MyVo2", "MyVo2" + p0);
            f2b.o("MyVo2", "MyVo2" + p0);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public static final d<T, R> i = new d<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(CommonBackBean result) {
            int i2;
            Intrinsics.checkNotNullParameter(result, "result");
            bpo bpoVar = bpo.a;
            bpoVar.b("Vo2MaxUtil", "queryRestHr() end: errorCode " + result.getErrorCode());
            if (result.getObj() != null) {
                bpoVar.b("Vo2MaxUtil", "queryRestHr() list is : " + result.getObj());
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                i2 = 0;
                int i3 = 0;
                int restHeartRate = 0;
                for (Object obj2 : (List) obj) {
                    if (obj2 instanceof HeartRateDataStat) {
                        restHeartRate += ((HeartRateDataStat) obj2).getRestHeartRate();
                        i3++;
                    }
                }
                if (i3 > 0) {
                    i2 = restHeartRate / i3;
                }
            } else {
                bpoVar.b("Vo2MaxUtil", "queryRestHr() result.obj != null");
                i2 = -1;
            }
            return Integer.valueOf(i2);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T, R> implements g98 {
        public static final e<T, R> i = new e<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            bpo.a.b("Vo2MaxUtil", "queryRestHr() onErrorReturn");
            return -1;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T, R> implements g98 {
        public static final f<T, R> i = new f<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<TrackMetadataStat> apply(CommonBackBean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getObj() instanceof List) {
                Object obj = it.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof TrackMetadataStat) {
                        arrayList.add(obj2);
                    }
                }
                if (!list.isEmpty()) {
                    return arrayList;
                }
            }
            return CollectionsKt.emptyList();
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxUtil$g", "Lcom/oplus/aiunit/vision/yv0;", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class g extends yv0<List<? extends TrackMetadataStat>> {
        public final /* synthetic */ Function1<List<? extends TrackMetadataStat>, Unit> i;
        public final /* synthetic */ Function0<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super List<? extends TrackMetadataStat>, Unit> function1, Function0<Unit> function0) {
            this.i = function1;
            this.j = function0;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<? extends TrackMetadataStat> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.isEmpty()) {
                this.j.invoke();
            } else {
                this.i.invoke(result);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class h<T1, T2, R> implements mk1 {
        public final /* synthetic */ Function1<String, Boolean> i;
        public final /* synthetic */ Function1<String, Boolean> j;
        public final /* synthetic */ Function1<String, Boolean> k;
        public final /* synthetic */ Function1<String, Boolean> l;
        public final /* synthetic */ Function0<Unit> m;
        public final /* synthetic */ Function1<Integer, Unit> n;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Function1<? super String, Boolean> function1, Function1<? super String, Boolean> function12, Function1<? super String, Boolean> function13, Function1<? super String, Boolean> function14, Function0<Unit> function0, Function1<? super Integer, Unit> function15) {
            this.i = function1;
            this.j = function12;
            this.k = function13;
            this.l = function14;
            this.m = function0;
            this.n = function15;
        }

        @Override // com.oplus.aiunit.vision.mk1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(CommonBackBean userCommonBackBean, Integer restHR) {
            int i;
            Intrinsics.checkNotNullParameter(userCommonBackBean, "userCommonBackBean");
            Intrinsics.checkNotNullParameter(restHR, "restHR");
            if (userCommonBackBean.getErrorCode() == 0) {
                bpo bpoVar = bpo.a;
                bpoVar.b("Vo2MaxUtil", "get User Info Success");
                Object obj = userCommonBackBean.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                i = 0;
                UserInfo userInfo = (UserInfo) ((List) obj).get(0);
                bpoVar.b("Vo2MaxUtil", "get User Info Success:" + (userInfo != null ? userInfo.getBirthday() : null) + " " + (userInfo != null ? userInfo.getSex() : null) + " " + (userInfo != null ? userInfo.getWeight() : null) + " " + (userInfo != null ? userInfo.getHeight() : null));
                if (this.i.invoke(userInfo != null ? userInfo.getBirthday() : null).booleanValue()) {
                    if (this.j.invoke(userInfo != null ? userInfo.getSex() : null).booleanValue()) {
                        if (this.k.invoke(userInfo != null ? userInfo.getWeight() : null).booleanValue()) {
                            if (this.l.invoke(userInfo != null ? userInfo.getHeight() : null).booleanValue()) {
                                this.m.invoke();
                                if (restHR.intValue() > 0) {
                                    this.n.invoke(restHR);
                                } else {
                                    this.n.invoke(Integer.valueOf(Intrinsics.areEqual("M", userInfo != null ? userInfo.getSex() : null) ? 71 : 74));
                                }
                            }
                        }
                    }
                }
            } else {
                bpo.a.a("Vo2MaxUtil", "get User Info error : " + userCommonBackBean.getErrorCode());
                i = -1;
            }
            return Integer.valueOf(i);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxUtil$i", "Lcom/oplus/aiunit/vision/yv0;", "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Integer;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class i extends yv0<Integer> {
        public final /* synthetic */ Function0<Unit> i;

        public i(Function0<Unit> function0) {
            this.i = function0;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Integer result) {
            if (result != null && result.intValue() == 0) {
                this.i.invoke();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class j<T, R> implements g98 {
        public final /* synthetic */ String i;
        public final /* synthetic */ String j;

        public j(String str, String str2) {
            this.i = str;
            this.j = str2;
        }

        public final void a(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            hnh.m("com.heytap.health.sport.vo2max.calculate.service").D((this.i + this.j) + "hasVo2Max", it.booleanValue());
        }

        @Override // com.oplus.aiunit.vision.g98
        public /* bridge */ /* synthetic */ Object apply(Object obj) {
            a((Boolean) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxUtil$k", "Lcom/oplus/aiunit/vision/kp4;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class k implements kp4 {
        public final /* synthetic */ Function1<String, Unit> a;
        public final /* synthetic */ Function1<String, Unit> b;
        public final /* synthetic */ String c;

        /* JADX WARN: Multi-variable type inference failed */
        public k(Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, String str) {
            this.a = function1;
            this.b = function12;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            this.a.invoke(mac);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            bpo.a.b("Vo2MaxUtil", "sendMessageWithCallback:" + throwable.getErrorCode() + " " + throwable.getMessage());
            this.b.invoke(this.c);
        }
    }

    public static final CharSequence A(float f2) {
        return String.valueOf(f2);
    }

    public static final CharSequence B(float f2) {
        return String.valueOf(f2);
    }

    public static final CharSequence C(float f2) {
        return String.valueOf(f2);
    }

    public static final boolean E(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        Iterator<T> it = supportSyncVo2Max.iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Function1) ((KFunction) it.next())).invoke(applyInfo)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean x(String str, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        String strY8 = applyInfo.Y8();
        return (strY8 == null || strY8.length() == 0 || !Intrinsics.areEqual(a.r(), str)) ? false : true;
    }

    public static final CharSequence z(float f2) {
        return String.valueOf(f2);
    }

    public final boolean D(String mac) {
        return ((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.zpo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Vo2MaxUtil.E((uv5) obj));
            }
        })).booleanValue();
    }

    public final Map<String, String> F(String data) {
        try {
            Object objFromJson = new Gson().fromJson(data, new TypeToken<Map<String, ? extends String>>() { // from class: com.heytap.sports.record.vo2max.Vo2MaxUtil$parseData$1
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (Map) objFromJson;
        } catch (Exception e2) {
            bpo.a.a("Vo2MaxUtil", "parseData Exception :" + e2.getMessage());
            return new HashMap();
        }
    }

    public final List<Map<String, Long>> G(Map<String, String> data) throws NumberFormatException {
        if (data == null) {
            return null;
        }
        String str = data.get("state");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intrinsics.checkNotNull(str);
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) str, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 0) {
            return null;
        }
        String str2 = strArr[0];
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        int i2 = Integer.parseInt(str2);
        ArrayList arrayList = new ArrayList();
        int i3 = i2 + 1;
        if (strArr.length <= i3) {
            return null;
        }
        LinkedHashMap linkedHashMap = null;
        while (i3 < strArr.length - 1) {
            String str3 = strArr[i3];
            Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
            long j2 = Long.parseLong(str3);
            String str4 = strArr[i3 + 1];
            Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
            int i4 = Integer.parseInt(str4);
            if (i4 == 0 || i3 == strArr.length - 1) {
                if (linkedHashMap != null) {
                    if (i4 != 0) {
                        j2++;
                    }
                    linkedHashMap.put(TtmlNode.END, Long.valueOf(j2));
                    arrayList.add(linkedHashMap);
                    linkedHashMap = null;
                }
            } else if (i4 == 1 && linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(TtmlNode.START, Long.valueOf(j2));
            }
            i3 += 2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(@Nullable String str, @NotNull Continuation<? super OneTimeSport> continuation) {
        Vo2MaxUtil$queryOneTimeSport$1 vo2MaxUtil$queryOneTimeSport$1;
        if (continuation instanceof Vo2MaxUtil$queryOneTimeSport$1) {
            vo2MaxUtil$queryOneTimeSport$1 = (Vo2MaxUtil$queryOneTimeSport$1) continuation;
            int i2 = vo2MaxUtil$queryOneTimeSport$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vo2MaxUtil$queryOneTimeSport$1.label = i2 - Integer.MIN_VALUE;
            } else {
                vo2MaxUtil$queryOneTimeSport$1 = new Vo2MaxUtil$queryOneTimeSport$1(this, continuation);
            }
        }
        Object objC = vo2MaxUtil$queryOneTimeSport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = vo2MaxUtil$queryOneTimeSport$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            if (str == null || str.length() == 0) {
                bpo.a.a("Vo2MaxUtil", "sport record id is null or empty");
                return null;
            }
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            bpo.a.b("Vo2MaxUtil", "sportRecordId:" + str);
            dataReadOption.setDataTable(1004);
            dataReadOption.setDataId(str);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            vo2MaxUtil$queryOneTimeSport$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            vo2MaxUtil$queryOneTimeSport$1.L$1 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            vo2MaxUtil$queryOneTimeSport$1.label = 1;
            objC = qeh.c(sportHealthData, vo2MaxUtil$queryOneTimeSport$1);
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
        if (commonBackBean.getObj() == null) {
            bpo.a.b("Vo2MaxUtil", "queryOneTimeSport : result.obj(" + (commonBackBean.getObj() == null) + ") is null");
            return null;
        }
        if (commonBackBean.getErrorCode() != 0) {
            bpo.a.b("Vo2MaxUtil", "queryOneTimeSport error:" + commonBackBean.getErrorCode());
            return null;
        }
        Object obj = commonBackBean.getObj();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
        OneTimeSport oneTimeSport = (OneTimeSport) ((List) obj).get(0);
        if (oneTimeSport == null) {
            bpo.a.b("Vo2MaxUtil", "queryOneTimeSport success: oneTimeSport is null ");
            return null;
        }
        bpo.a.b("Vo2MaxUtil", "oneTimeSport : " + oneTimeSport);
        return oneTimeSport;
    }

    public final ocd<Integer> I() {
        long jL = h55.l(System.currentTimeMillis());
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setStartTime((jL - 259200000) + 1);
        dataReadOption.setEndTime(jL);
        dataReadOption.setDataTable(1009);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(0);
        ocd<Integer> ocdVarN0 = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(d.i).n0(e.i);
        Intrinsics.checkNotNullExpressionValue(ocdVarN0, "onErrorReturn(...)");
        return ocdVarN0;
    }

    public final void J(long lastUpdateTime, long currentTimeMillis, @NotNull Function1<? super List<? extends TrackMetadataStat>, Unit> onSuccess, @NotNull Function0<Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setDataTable(1041);
        dataReadOption.setReadSportMode(100);
        dataReadOption.setStartTime(lastUpdateTime);
        dataReadOption.setEndTime(currentTimeMillis);
        dataReadOption.setGroupUnitType(0);
        dataReadOption.setSortOrder(0);
        dataReadOption.setAnchor(0);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(f.i).subscribe(new g(onSuccess, onFailure));
    }

    public final void K(@NotNull Function0<Unit> setSSOID, @NotNull Function1<? super String, Boolean> setBirthday, @NotNull Function1<? super String, Boolean> setGender, @NotNull Function1<? super String, Boolean> setWeight, @NotNull Function1<? super String, Boolean> setHeight, @NotNull Function1<? super Integer, Unit> setRestHr, @NotNull Function0<Unit> updateSuccess) {
        Intrinsics.checkNotNullParameter(setSSOID, "setSSOID");
        Intrinsics.checkNotNullParameter(setBirthday, "setBirthday");
        Intrinsics.checkNotNullParameter(setGender, "setGender");
        Intrinsics.checkNotNullParameter(setWeight, "setWeight");
        Intrinsics.checkNotNullParameter(setHeight, "setHeight");
        Intrinsics.checkNotNullParameter(setRestHr, "setRestHr");
        Intrinsics.checkNotNullParameter(updateSuccess, "updateSuccess");
        ocd.W0(SportHealthDataAPI.getInstance().getUserInfo(bm.a().getSsoid()), I(), new h(setBirthday, setGender, setWeight, setHeight, setSSOID, setRestHr)).h0(oc0.b()).subscribe(new i(updateSuccess));
    }

    public final void L(@NotNull String ssoid, @Nullable String mac, boolean send) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        if (mac == null) {
            return;
        }
        ocd.d0(Boolean.valueOf(send)).D0(mqh.d()).e0(new j(ssoid, mac)).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(@Nullable Output output, @Nullable OneTimeSport oneTimeSport, @NotNull Continuation<? super Unit> continuation) throws JSONException {
        Vo2MaxUtil$saveRecordWithVo2Max$1 vo2MaxUtil$saveRecordWithVo2Max$1;
        if (continuation instanceof Vo2MaxUtil$saveRecordWithVo2Max$1) {
            vo2MaxUtil$saveRecordWithVo2Max$1 = (Vo2MaxUtil$saveRecordWithVo2Max$1) continuation;
            int i2 = vo2MaxUtil$saveRecordWithVo2Max$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vo2MaxUtil$saveRecordWithVo2Max$1.label = i2 - Integer.MIN_VALUE;
            } else {
                vo2MaxUtil$saveRecordWithVo2Max$1 = new Vo2MaxUtil$saveRecordWithVo2Max$1(this, continuation);
            }
        }
        Object objC = vo2MaxUtil$saveRecordWithVo2Max$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = vo2MaxUtil$saveRecordWithVo2Max$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            if (output != null && oneTimeSport != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("createTime", System.currentTimeMillis());
                jSONObject.put("vo2max", Boxing.boxFloat(output.vo2max));
                jSONObject.put("checksumStr", output.checksumStr);
                jSONObject.put("recoveryTime", output.recoveryTime);
                jSONObject.put("aerobicTE", Boxing.boxFloat(output.aerobicTE));
                jSONObject.put("dataCheck", output.dataCheck);
                OneTimeSport oneTimeSportCopyData = oneTimeSport.copyData();
                try {
                    JSONObject jSONObject2 = new JSONObject(oneTimeSportCopyData.getMetaData());
                    jSONObject2.put("vo2MaxExtra", jSONObject);
                    oneTimeSportCopyData.setMetaData(jSONObject2.toString());
                    oneTimeSportCopyData.setSyncStatus(0);
                    bpo bpoVar = bpo.a;
                    bpoVar.b("Vo2MaxUtil", "save oneTimeSport:" + oneTimeSportCopyData);
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(oneTimeSportCopyData);
                    arrayList.add(oneTimeSportCopyData);
                    bpoVar.b("Vo2MaxUtil", "saveTrackData sportList size=" + arrayList.size());
                    DataInsertOption dataInsertOption = new DataInsertOption();
                    dataInsertOption.setDataTable(1004);
                    dataInsertOption.setDatas(arrayList);
                    ocd<CommonBackBean> ocdVarInsertSportHealthData = SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption);
                    Intrinsics.checkNotNullExpressionValue(ocdVarInsertSportHealthData, "insertSportHealthData(...)");
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$0 = SpillingKt.nullOutSpilledVariable(output);
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$1 = SpillingKt.nullOutSpilledVariable(oneTimeSport);
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$2 = SpillingKt.nullOutSpilledVariable(jSONObject);
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$3 = SpillingKt.nullOutSpilledVariable(oneTimeSportCopyData);
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$4 = SpillingKt.nullOutSpilledVariable(arrayList);
                    vo2MaxUtil$saveRecordWithVo2Max$1.L$5 = SpillingKt.nullOutSpilledVariable(dataInsertOption);
                    vo2MaxUtil$saveRecordWithVo2Max$1.label = 1;
                    objC = qeh.c(ocdVarInsertSportHealthData, vo2MaxUtil$saveRecordWithVo2Max$1);
                    if (objC == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e2) {
                    bpo.a.a("Vo2MaxUtil", "saveRecordWithVo2Max exception:" + e2.getMessage());
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objC);
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        bpo.a.b("Vo2MaxUtil", "saveTrackData errorCode:" + ((CommonBackBean) objC).getErrorCode());
        return Unit.INSTANCE;
    }

    public final void N(StringBuilder sb) {
        int length = 800;
        if (sb.length() <= 800) {
            bpo.a.b("Vo2MaxUtil", "vo2-input:" + ((Object) sb));
            return;
        }
        int i2 = 0;
        while (i2 < sb.length()) {
            if (length >= sb.length()) {
                length = sb.length();
            }
            bpo.a.b("Vo2MaxUtil", "vo2-input:" + sb.substring(i2, length));
            int i3 = length;
            length += 800;
            i2 = i3;
        }
    }

    public final boolean O(@Nullable String mac, long endTime, float vo2max, @NotNull Function1<? super String, Unit> success, @NotNull Function1<? super String, Unit> error) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        if (vo2max <= 0.0f) {
            bpo.a.b("Vo2MaxUtil", "vo2max's value <= 0: value is " + vo2max);
            return false;
        }
        if (!D(mac)) {
            bpo.a.b("Vo2MaxUtil", "!needSyncVo2Max:" + mac);
            return false;
        }
        bpo.a.b("Vo2MaxUtil", "needSyncVo2Max:" + mac);
        byte[] byteArray = WorkoutProto$Vo2MaxData.newBuilder().setTimeStamp((int) (endTime / ((long) 1000))).setVo2Max(vo2max).build().toByteArray();
        nn4 nn4Var = lo4.devicePrimary.callApi;
        Intrinsics.checkNotNull(mac);
        nn4.m(nn4Var, mac, new MessageEvent(4, 44, byteArray), new k(success, error, mac), null, 0L, 0, 56, null);
        return true;
    }

    public final String[] P(String data) {
        String[] strArr = (String[]) StringsKt.split$default((CharSequence) data, new String[]{Consistents.CONTACT_DOS}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (strArr.length == 0) {
            return null;
        }
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Output h(@NotNull OneTimeSport data, @Nullable com.heytap.health.vo2.para.UserInfo userInfo, @Nullable String checksumStr) throws Throwable {
        Vo2MaxUtil vo2MaxUtil;
        Throwable th;
        short oppoVo2max;
        short s;
        com.heytap.health.vo2.para.UserInfo userInfoL;
        Input inputJ;
        Output outputK;
        bpo bpoVar;
        Intrinsics.checkNotNullParameter(data, "data");
        if (userInfo == null) {
            return null;
        }
        bpo bpoVar2 = bpo.a;
        bpoVar2.b("Vo2MaxUtil", "calculateVo2Max started");
        int startTimestamp = (int) (data.getStartTimestamp() / 1000);
        Input inputQ = q(data);
        if (inputQ == null) {
            bpoVar2.b("Vo2MaxUtil", "input data null");
            return null;
        }
        Output output = new Output();
        bpoVar2.b("Vo2MaxUtil", "checksum length=" + (checksumStr != null ? Integer.valueOf(checksumStr.length()) : null));
        String strValueOf = (checksumStr != null ? checksumStr.length() : 301) <= 300 ? String.valueOf(checksumStr) : "";
        output.checksumStr = strValueOf;
        bpoVar2.b("Vo2MaxUtil", "calculate before checksumStr:" + strValueOf);
        synchronized (this) {
            try {
                bpoVar2.b("Vo2MaxUtil", "calculateVo2Max start");
                try {
                    oppoVo2max = MyVo2.getOppoVo2max(startTimestamp, true, userInfo, inputQ, output);
                } catch (Exception e2) {
                    bpo.a.a("Vo2MaxUtil", "calculate exception:" + e2.getMessage());
                    oppoVo2max = -1;
                } catch (Throwable th2) {
                    th = th2;
                    vo2MaxUtil = this;
                    throw th;
                }
                s = oppoVo2max;
                Vo2MaxUtil vo2MaxUtil2 = a;
                userInfoL = vo2MaxUtil2.l(userInfo);
                inputJ = vo2MaxUtil2.j(inputQ);
                outputK = vo2MaxUtil2.k(output);
                bpoVar = bpo.a;
                bpoVar.b("Vo2MaxUtil", "calculateVo2Max end");
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                vo2MaxUtil = this;
                th = th3;
            }
        }
        y(startTimestamp, userInfoL, inputJ, s, outputK);
        int i2 = outputK.dataCheck;
        if (i2 != 0) {
            switch (i2) {
                case -103:
                case -102:
                case ErrorInfo.ENV_ERROR_NO_HOST /* -101 */:
                    bpoVar.b("Vo2MaxUtil", "out.vo2max is valid");
                    QualityTrack.a.e(Scenes.VO2_MAX_CALCULATE);
                    break;
                default:
                    bpoVar.b("Vo2MaxUtil", "out.vo2max is NaN");
                    QualityTrack.a.d(Scenes.VO2_MAX_CALCULATE, String.valueOf(outputK.dataCheck));
                    break;
            }
        }
        return outputK;
    }

    public final void i(@NotNull String ssoid, @Nullable String mac, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ocd.d0(0).h0(oc0.b()).D0(mqh.d()).e0(new a(mac, ssoid)).subscribe(new b(callback));
    }

    public final Input j(Input input) {
        Input input2 = new Input();
        input2.tsList = (float[]) input.tsList.clone();
        input2.hrList = (float[]) input.hrList.clone();
        input2.speedList = (float[]) input.speedList.clone();
        input2.altitudeList = (float[]) input.altitudeList.clone();
        input2.vo2List = (float[]) input.vo2List.clone();
        input2.listLen = input.listLen;
        return input2;
    }

    public final Output k(Output output) {
        Output output2 = new Output();
        output2.vo2max = output.vo2max;
        output2.checksumStr = output.checksumStr;
        output2.aerobicTE = output.aerobicTE;
        output2.recoveryTime = output.recoveryTime;
        output2.dataCheck = output.dataCheck;
        return output2;
    }

    public final com.heytap.health.vo2.para.UserInfo l(com.heytap.health.vo2.para.UserInfo userInfo) {
        com.heytap.health.vo2.para.UserInfo userInfo2 = new com.heytap.health.vo2.para.UserInfo();
        userInfo2.age = userInfo.age;
        userInfo2.gender = userInfo.gender;
        userInfo2.heightCm = userInfo.heightCm;
        userInfo2.weightKg = userInfo.weightKg;
        userInfo2.hrMax = userInfo.hrMax;
        userInfo2.hrRest = userInfo.hrRest;
        userInfo2.BMI = userInfo.BMI;
        userInfo2.dataLen = userInfo.dataLen;
        userInfo2.vo2max = userInfo.vo2max;
        return userInfo2;
    }

    @Nullable
    public final Long m(@Nullable String birthday) {
        Date date;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            if (birthday == null || (date = simpleDateFormat.parse(birthday)) == null) {
                return null;
            }
            return Long.valueOf(date.getTime());
        } catch (Exception unused) {
            bpo.a.b("Vo2MaxUtil", "parse birthday err:" + birthday);
            return null;
        }
    }

    public final Map<String, float[]> n(String[] data, String key, List<? extends Map<String, Long>> pauseTimeList) throws NumberFormatException {
        Map<String, float[]> map;
        int i2;
        long j2;
        float f2;
        Map<String, float[]> map2 = null;
        try {
            String str = data[0];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            int i3 = Integer.parseInt(str);
            if (i3 <= 0 || data.length <= i3 + 1) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i4 = 1;
            while (i4 < data.length && i4 <= i3) {
                arrayList3.add(data[i4]);
                i4++;
            }
            if (!arrayList3.contains(key) || !arrayList3.contains("time")) {
                bpo.a.b("Vo2MaxUtil", "keys err: " + arrayList3);
                return null;
            }
            int iIndexOf = arrayList3.indexOf("time");
            int iIndexOf2 = arrayList3.indexOf(key);
            if (data.length <= i4) {
                return null;
            }
            Long lValueOf = null;
            while (true) {
                int i5 = i4 + i3;
                if (i5 >= data.length) {
                    break;
                }
                try {
                    String str2 = data[i4 + iIndexOf];
                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                    map = map2;
                    i2 = i3;
                    try {
                        j2 = Long.parseLong(str2);
                        String str3 = data[i4 + iIndexOf2];
                        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                        f2 = Float.parseFloat(str3);
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    map = map2;
                    i2 = i3;
                }
                if (pauseTimeList != null) {
                    try {
                    } catch (Exception unused3) {
                        bpo.a.b("Vo2MaxUtil", "time or value parse err");
                        i4 = i5;
                        map2 = map;
                        i3 = i2;
                    }
                    if (v(pauseTimeList, j2)) {
                        i4 = i5;
                        map2 = map;
                        i3 = i2;
                    }
                }
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(j2);
                }
                float fLongValue = (j2 - lValueOf.longValue()) / 1000.0f;
                if (arrayList2.size() <= 0 || fLongValue > ((Number) CollectionsKt.last((List) arrayList2)).floatValue()) {
                    arrayList2.add(Float.valueOf(fLongValue));
                    if (f2 == 0.0f) {
                        f2 = 0.0f;
                    } else if (Intrinsics.areEqual("elevation", key)) {
                        f2 /= 10;
                    } else if (Intrinsics.areEqual(RecordCombinedLineChart.KEY_PACE, key)) {
                        f2 = 3600.0f / f2;
                    }
                    arrayList.add(Float.valueOf(f2));
                }
                i4 = i5;
                map2 = map;
                i3 = i2;
            }
            Map<String, float[]> map3 = map2;
            if (arrayList2.size() <= 0) {
                return map3;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("time", CollectionsKt.toFloatArray(arrayList2));
            linkedHashMap.put("values", CollectionsKt.toFloatArray(arrayList));
            return linkedHashMap;
        } catch (Exception unused4) {
            bpo.a.a("Vo2MaxUtil", "parse dataInterval err");
            return null;
        }
    }

    @Nullable
    public final Integer o(@Nullable String gender) {
        if (gender == null) {
            return null;
        }
        if (Intrinsics.areEqual(gender, "M")) {
            return 1;
        }
        return Intrinsics.areEqual(gender, UserInfo.SEX_FEMALE) ? 0 : null;
    }

    @Nullable
    public final Integer p(@Nullable String height) {
        if (height == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(height));
        } catch (Exception unused) {
            return null;
        }
    }

    public final Input q(OneTimeSport sportRecord) throws NumberFormatException {
        String str;
        String[] strArrP;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        String data = sportRecord.getData();
        if (data != null && data.length() != 0) {
            Map<String, String> mapF = F(data);
            List<Map<String, Long>> listG = G(mapF);
            String str2 = mapF.get(RecordCombinedLineChart.KEY_HEART_RATE);
            if (str2 == null || (str = mapF.get(RecordCombinedLineChart.KEY_PACE)) == null) {
                return null;
            }
            String str3 = mapF.get("elevation");
            if (str3 == null) {
                str3 = "";
            }
            String[] strArrP2 = P(str2);
            if (strArrP2 == null || (strArrP = P(str)) == null) {
                return null;
            }
            String[] strArrP3 = P(str3);
            if (strArrP3 == null) {
                strArrP3 = new String[0];
            }
            Input input = new Input();
            Map<String, float[]> mapN = n(strArrP2, RecordCombinedLineChart.KEY_HEART_RATE, listG);
            if (mapN != null && (fArr = mapN.get("time")) != null) {
                input.tsList = fArr;
                float[] fArr4 = mapN.get("values");
                if (fArr4 == null) {
                    return null;
                }
                input.hrList = fArr4;
                Map<String, float[]> mapN2 = n(strArrP, RecordCombinedLineChart.KEY_PACE, listG);
                if (mapN2 != null && (fArr2 = mapN2.get("values")) != null) {
                    input.speedList = fArr2;
                    Map<String, float[]> mapN3 = n(strArrP3, "elevation", listG);
                    if (mapN3 == null || (fArr3 = mapN3.get("values")) == null) {
                        fArr3 = new float[0];
                    }
                    input.altitudeList = fArr3;
                    float[] fArr5 = input.tsList;
                    if (fArr5.length == input.hrList.length && fArr5.length == input.speedList.length) {
                        int length = fArr5.length;
                        input.listLen = length;
                        if (fArr3.length != length) {
                            float[] fArr6 = new float[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                fArr6[i2] = 0.0f;
                            }
                            float[] fArr7 = input.altitudeList;
                            if (fArr7.length > input.listLen) {
                                for (int i3 = 0; i3 < length; i3++) {
                                    fArr6[i3] = input.altitudeList[i3];
                                }
                            } else {
                                int length2 = fArr7.length;
                                for (int i4 = 0; i4 < length2; i4++) {
                                    fArr6[i4] = input.altitudeList[i4];
                                }
                            }
                            input.altitudeList = fArr6;
                        }
                        int i5 = input.listLen;
                        float[] fArr8 = new float[i5];
                        for (int i6 = 0; i6 < i5; i6++) {
                            fArr8[i6] = 0.0f;
                        }
                        input.vo2List = fArr8;
                        return input;
                    }
                }
            }
        }
        return null;
    }

    @Nullable
    public final String r() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        bpo.a.b("Vo2MaxUtil", "connect device mac:" + currentConnectId);
        return currentConnectId;
    }

    @NotNull
    public final com.heytap.health.vo2.para.UserInfo s(long startTimestamp, @Nullable Long birthday, @Nullable Integer gender, @Nullable Integer weight, @Nullable Integer height, @Nullable Integer hrRest) {
        float fLongValue;
        float fIntValue;
        float fIntValue2;
        int iIntValue;
        com.heytap.health.vo2.para.UserInfo userInfo = new com.heytap.health.vo2.para.UserInfo();
        float fIntValue3 = 0.0f;
        if (birthday != null) {
            fLongValue = (startTimestamp - birthday.longValue()) / 3.1536E10f;
        } else {
            bpo.a.b("Vo2MaxUtil", "user info:birthday null");
            fLongValue = 0.0f;
        }
        if (fLongValue < 0.0f) {
            fLongValue = 0.0f;
        }
        userInfo.age = fLongValue;
        if (gender != null) {
            fIntValue = gender.intValue();
        } else {
            bpo.a.b("Vo2MaxUtil", "user info:gender null");
            fIntValue = -1.0f;
        }
        userInfo.gender = fIntValue;
        if (weight != null) {
            fIntValue2 = weight.intValue() / 1000.0f;
        } else {
            bpo.a.b("Vo2MaxUtil", "user info:weight null");
            fIntValue2 = 0.0f;
        }
        userInfo.weightKg = fIntValue2;
        if (height != null) {
            fIntValue3 = height.intValue() / 10.0f;
        } else {
            bpo.a.b("Vo2MaxUtil", "user info:height null");
        }
        userInfo.heightCm = fIntValue3;
        if (hrRest != null) {
            iIntValue = hrRest.intValue();
        } else {
            bpo.a.b("Vo2MaxUtil", "user info:hrRest use default");
            iIntValue = 71;
        }
        userInfo.hrRest = iIntValue;
        return userInfo;
    }

    @Nullable
    public final Integer t(@Nullable String weight) {
        if (weight == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(weight));
        } catch (Exception unused) {
            return null;
        }
    }

    public final void u() {
        if (logInited) {
            return;
        }
        short sInitLog = MyVo2.initLog(new c());
        bpo.a.b("Vo2MaxUtil", "initNdkLog() == " + ((int) sInitLog));
        if (sInitLog == 0) {
            logInited = true;
        }
    }

    public final boolean v(List<? extends Map<String, Long>> pauseTimeList, long time) {
        if (pauseTimeList.isEmpty()) {
            return false;
        }
        for (Map<String, Long> map : pauseTimeList) {
            Long l = map.get(TtmlNode.START);
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = map.get(TtmlNode.END);
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    if (jLongValue <= time && time < jLongValue2) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final boolean w(@Nullable final String mac) {
        return (mac == null || mac.length() == 0 || !((Boolean) ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.ypo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Vo2MaxUtil.x(mac, (uv5) obj));
            }
        })).booleanValue()) ? false : true;
    }

    public final void y(int time, com.heytap.health.vo2.para.UserInfo userInfo, Input input, short res, Output out) {
        if (ml0.n()) {
            bpo bpoVar = bpo.a;
            bpoVar.b("Vo2MaxUtil", "MyVo2.getOppoVo2max after->time:" + time + " ");
            bpoVar.b("Vo2MaxUtil", "userInfo:" + ExpandKt.b(userInfo) + " ");
            bpoVar.b("Vo2MaxUtil", "input:" + input.listLen);
            StringBuilder sb = new StringBuilder();
            float[] tsList = input.tsList;
            Intrinsics.checkNotNullExpressionValue(tsList, "tsList");
            sb.append("tsList:" + ArraysKt.joinToString$default(tsList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.upo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxUtil.z(((Float) obj).floatValue());
                }
            }, 31, (Object) null));
            N(sb);
            StringsKt.clear(sb);
            float[] hrList = input.hrList;
            Intrinsics.checkNotNullExpressionValue(hrList, "hrList");
            sb.append("hrList:" + ArraysKt.joinToString$default(hrList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.vpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxUtil.A(((Float) obj).floatValue());
                }
            }, 31, (Object) null));
            N(sb);
            StringsKt.clear(sb);
            float[] speedList = input.speedList;
            Intrinsics.checkNotNullExpressionValue(speedList, "speedList");
            sb.append("speeds:" + ArraysKt.joinToString$default(speedList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.wpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxUtil.B(((Float) obj).floatValue());
                }
            }, 31, (Object) null));
            N(sb);
            StringsKt.clear(sb);
            float[] altitudeList = input.altitudeList;
            Intrinsics.checkNotNullExpressionValue(altitudeList, "altitudeList");
            sb.append("altitudes:" + ArraysKt.joinToString$default(altitudeList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.xpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxUtil.C(((Float) obj).floatValue());
                }
            }, 31, (Object) null));
            N(sb);
            bpoVar.b("Vo2MaxUtil", "res=" + ((int) res) + " out:" + out);
        }
    }
}
