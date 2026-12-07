package com.heytap.sports.record.vo2max;

import android.content.Intent;
import android.os.IBinder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseService;
import com.heytap.health.vo2.para.Output;
import com.heytap.sports.record.vo2max.Vo2MaxService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bpo;
import com.oplus.aiunit.vision.cpo;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.yv0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J+\u0010*\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\r2\u0006\u0010/\u001a\u00020\"2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J-\u00106\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\"2\b\u00105\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b6\u00107J\u001b\u00109\u001a\u0004\u0018\u0001082\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010\u0003J)\u0010=\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010\u0003R\u0018\u0010B\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010GR\u0018\u0010N\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010GR\u0016\u0010P\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010AR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\"0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lcom/heytap/sports/record/vo2max/Vo2MaxService;", "Lcom/heytap/health/base/base/BaseService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "startId", "", "B", "(Landroid/content/Intent;I)Z", "", IDeviceEvent.FLAG_MAC, "", "P", "(Ljava/lang/String;)V", "recordId", "Lcom/heytap/health/vo2/para/Output;", "data", "L", "(Ljava/lang/String;Lcom/heytap/health/vo2/para/Output;)V", "key", UserInfo.SEX_FEMALE, "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "Lkotlin/Function0;", "onSuccess", "R", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/databaseengine/model/OneTimeSport;", "checksumStr", "z", "(Lcom/heytap/databaseengine/model/OneTimeSport;Ljava/lang/String;)Lcom/heytap/health/vo2/para/Output;", "", "lastRecordTime", "H", "(IJ)V", "", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "list", "finishCal", "y", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "oneTimeSport", "G", "(Lcom/heytap/databaseengine/model/OneTimeSport;)Z", "newRecordTime", "", "newVo2Max", "Q", "(JF)V", "time", "vo2Max", "M", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Float;)V", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "onCreate", "flags", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "mSsoId", "j", "Ljava/lang/Long;", "mBirthday", "k", "Ljava/lang/Integer;", "mGender", CmcdData.STREAM_TYPE_LIVE, "mWeight", CmcdData.OBJECT_TYPE_MANIFEST, "mHeight", "n", "mRestHR", "o", "mChecksumStr", "", TtmlNode.TAG_P, "Ljava/util/Map;", "mLastRecordTime", "q", "Z", "mVo2maxCalculating", "Lkotlinx/coroutines/CoroutineScope;", "r", "Lkotlinx/coroutines/CoroutineScope;", "mCoroutineScope", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Vo2MaxService extends BaseService {
    public static final int t = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String mSsoId;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Long mBirthday;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Integer mGender;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Integer mWeight;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Integer mHeight;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Integer mRestHR;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean mVo2maxCalculating;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String mChecksumStr = "";

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Long> mLastRecordTime = new LinkedHashMap();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope mCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName("vo2max-cal")));

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public final /* synthetic */ String i;
        public final /* synthetic */ Vo2MaxService j;

        public b(String str, Vo2MaxService vo2MaxService) {
            this.i = str;
            this.j = vo2MaxService;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long apply(Integer num) throws NumberFormatException {
            String strT;
            long jCurrentTimeMillis;
            Intrinsics.checkNotNullParameter(num, "<unused var>");
            String str = this.i;
            if (str != null) {
                Vo2MaxService vo2MaxService = this.j;
                strT = hnh.m("com.heytap.health.sport.vo2max.calculate.service").t(vo2MaxService.mSsoId + str);
            } else {
                strT = null;
            }
            try {
                bpo bpoVar = bpo.a;
                bpoVar.b("Vo2MaxService", "vo2maxData:" + (strT != null ? StringsKt.split$default((CharSequence) strT, new String[]{"--vo2--"}, false, 0, 6, (Object) null) : null));
                Intrinsics.checkNotNull(strT);
                List listSplit$default = StringsKt.split$default((CharSequence) strT, new String[]{"--vo2--"}, false, 0, 6, (Object) null);
                this.j.mChecksumStr = (String) listSplit$default.get(3);
                bpoVar.b("Vo2MaxService", "COMMAND_RECORD_SYNC checksumStr:" + this.j.mChecksumStr);
                jCurrentTimeMillis = Long.parseLong((String) listSplit$default.get(0));
            } catch (Exception unused) {
                jCurrentTimeMillis = System.currentTimeMillis() - 31536000000L;
            }
            return Long.valueOf(jCurrentTimeMillis);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxService$c", "Lcom/oplus/aiunit/vision/yv0;", "", "result", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<Long> {
        public final /* synthetic */ int j;

        public c(int i) {
            this.j = i;
        }

        public void a(long result) {
            Vo2MaxService.this.H(this.j, result);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public /* bridge */ /* synthetic */ void next(Long l) {
            a(l.longValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T, R> implements g98 {
        public final /* synthetic */ String j;

        public d(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> apply(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String strT = hnh.m("com.heytap.health.sport.vo2max.calculate.service").t(Vo2MaxService.this.mSsoId + this.j);
            if (strT == null || Vo2MaxService.this.mSsoId == null) {
                return CollectionsKt.emptyList();
            }
            bpo.a.b("Vo2MaxService", "vo2maxData:" + strT);
            return StringsKt.split$default((CharSequence) strT, new String[]{"--vo2--"}, false, 0, 6, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/sports/record/vo2max/Vo2MaxService$e", "Lcom/oplus/aiunit/vision/yv0;", "", "", "dataList", "", "d", "(Ljava/util/List;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends yv0<List<? extends String>> {
        public final /* synthetic */ String j;

        public e(String str) {
            this.j = str;
        }

        public static final Unit e(final String str, long j, float f, final Vo2MaxService vo2MaxService, boolean z) {
            if (z) {
                Vo2MaxUtil.a.O(str, j, f, new Function1() { // from class: com.oplus.aiunit.vision.spo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Vo2MaxService.e.f(vo2MaxService, str, (String) obj);
                    }
                }, new Function1() { // from class: com.oplus.aiunit.vision.tpo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Vo2MaxService.e.g((String) obj);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        public static final Unit f(Vo2MaxService vo2MaxService, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
            String str2 = vo2MaxService.mSsoId;
            Intrinsics.checkNotNull(str2);
            vo2MaxUtil.L(str2, str, false);
            return Unit.INSTANCE;
        }

        public static final Unit g(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            bpo.a.b("Vo2MaxService", "同步失败");
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void next(List<String> dataList) throws NumberFormatException {
            float f;
            long j;
            List<String> list = dataList;
            if (list == null || list.isEmpty()) {
                return;
            }
            try {
                f = Float.parseFloat(dataList.get(1));
            } catch (Exception unused) {
                f = -1.0f;
            }
            final float f2 = f;
            try {
                j = Long.parseLong(dataList.get(2));
            } catch (Exception unused2) {
                j = 0;
            }
            final long j2 = j;
            Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
            String str = Vo2MaxService.this.mSsoId;
            Intrinsics.checkNotNull(str);
            final String str2 = this.j;
            final Vo2MaxService vo2MaxService = Vo2MaxService.this;
            vo2MaxUtil.i(str, str2, new Function1() { // from class: com.oplus.aiunit.vision.rpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxService.e.e(str2, j2, f2, vo2MaxService, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public static final Unit C(String str, Vo2MaxService vo2MaxService, int i) {
        ocd.d0(0).e0(new b(str, vo2MaxService)).D0(mqh.d()).subscribe(vo2MaxService.new c(i));
        return Unit.INSTANCE;
    }

    public static final Unit D(Vo2MaxService vo2MaxService, String str, int i) {
        BuildersKt__Builders_commonKt.launch$default(vo2MaxService.mCoroutineScope, null, null, new Vo2MaxService$dealCommand$2$1(str, vo2MaxService, i, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit E(Vo2MaxService vo2MaxService, String str) {
        vo2MaxService.P(str);
        return Unit.INSTANCE;
    }

    public static final Unit I(final Vo2MaxService vo2MaxService, String str, final int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TrackMetadataStat trackMetadataStat = (TrackMetadataStat) it.next();
                if (trackMetadataStat.getClientDataId() != null && Vo2MaxUtil.a.w(trackMetadataStat.getDeviceUniqueId())) {
                    arrayList.add(trackMetadataStat);
                }
            }
            if (!arrayList.isEmpty()) {
                vo2MaxService.mLastRecordTime.put(str, Long.valueOf(((TrackMetadataStat) list.get(list.size() - 1)).getStartTimestamp()));
                vo2MaxService.y(arrayList, new Function0() { // from class: com.oplus.aiunit.vision.hpo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Vo2MaxService.J(this.i, i);
                    }
                });
            }
        }
        if (arrayList.isEmpty()) {
            vo2MaxService.mVo2maxCalculating = false;
            vo2MaxService.stopSelf(i);
        }
        return Unit.INSTANCE;
    }

    public static final Unit J(Vo2MaxService vo2MaxService, int i) {
        vo2MaxService.mVo2maxCalculating = false;
        vo2MaxService.stopSelf(i);
        return Unit.INSTANCE;
    }

    public static final Unit K(Vo2MaxService vo2MaxService, int i) {
        bpo.a.b("Vo2MaxService", "queryRunningRecord failure");
        vo2MaxService.mVo2maxCalculating = false;
        vo2MaxService.stopSelf(i);
        return Unit.INSTANCE;
    }

    public static final Unit N(Vo2MaxService vo2MaxService, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bpo.a.b("Vo2MaxService", "sync vo2max to device success");
        Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
        String str = vo2MaxService.mSsoId;
        if (str == null) {
            return Unit.INSTANCE;
        }
        vo2MaxUtil.L(str, it, false);
        return Unit.INSTANCE;
    }

    public static final Unit O(Vo2MaxService vo2MaxService, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        bpo.a.b("Vo2MaxService", "sync vo2max to device failure");
        Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
        String str = vo2MaxService.mSsoId;
        if (str == null) {
            return Unit.INSTANCE;
        }
        vo2MaxUtil.L(str, it, true);
        lo4.devicePrimary.nodeApi.h(cpo.i);
        return Unit.INSTANCE;
    }

    public static final Unit S(Vo2MaxService vo2MaxService) {
        vo2MaxService.mSsoId = bm.a().getSsoid();
        return Unit.INSTANCE;
    }

    public static final boolean T(Vo2MaxService vo2MaxService, String str) {
        Long lM = Vo2MaxUtil.a.m(str);
        vo2MaxService.mBirthday = lM;
        return lM != null;
    }

    public static final boolean U(Vo2MaxService vo2MaxService, String str) {
        Integer numO = Vo2MaxUtil.a.o(str);
        vo2MaxService.mGender = numO;
        return numO != null;
    }

    public static final boolean V(Vo2MaxService vo2MaxService, String str) {
        Integer numT = Vo2MaxUtil.a.t(str);
        vo2MaxService.mWeight = numT;
        return numT != null;
    }

    public static final boolean W(Vo2MaxService vo2MaxService, String str) {
        Integer numP = Vo2MaxUtil.a.p(str);
        vo2MaxService.mHeight = numP;
        return numP != null;
    }

    public static final Unit X(Vo2MaxService vo2MaxService, int i) {
        vo2MaxService.mRestHR = Integer.valueOf(i);
        return Unit.INSTANCE;
    }

    public final boolean A() {
        String str = this.mSsoId;
        return str == null || str.length() == 0 || !Intrinsics.areEqual(this.mSsoId, bm.a().getSsoid());
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B(Intent intent, final int startId) {
        String strF = F(intent, "VO2MAX_SERVICE_COMMAND");
        if (strF == null) {
            bpo.a.b("Vo2MaxService", "command undefined:" + strF);
        } else {
            int iHashCode = strF.hashCode();
            if (iHashCode != -1784342827) {
                if (iHashCode != -588825900) {
                    if (iHashCode == 824782486 && strF.equals("command_single_record_vo2max")) {
                        final String strF2 = F(intent, "record_id");
                        if (strF2 != null && strF2.length() != 0) {
                            R(new Function0() { // from class: com.oplus.aiunit.vision.ipo
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Vo2MaxService.D(this.i, strF2, startId);
                                }
                            });
                            return true;
                        }
                        bpo.a.b("Vo2MaxService", "record id isNullOrEmpty");
                    }
                } else if (strF.equals("command_device_connected")) {
                    bpo.a.b("Vo2MaxService", "设备连接");
                    final String stringExtra = intent != null ? intent.getStringExtra("device_mac") : null;
                    if (stringExtra != null && Vo2MaxUtil.a.w(stringExtra)) {
                        R(new Function0() { // from class: com.oplus.aiunit.vision.jpo
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Vo2MaxService.E(this.i, stringExtra);
                            }
                        });
                        return true;
                    }
                }
            } else if (strF.equals("command_record_sync")) {
                bpo bpoVar = bpo.a;
                bpoVar.b("Vo2MaxService", "dealCommand COMMAND_RECORD_SYNC");
                if (this.mVo2maxCalculating) {
                    bpoVar.b("Vo2MaxService", "vo2max calculating---");
                    return false;
                }
                Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
                final String strR = vo2MaxUtil.r();
                if (vo2MaxUtil.w(strR)) {
                    R(new Function0() { // from class: com.oplus.aiunit.vision.dpo
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Vo2MaxService.C(strR, this, startId);
                        }
                    });
                    return true;
                }
            }
        }
        return false;
    }

    public final String F(Intent intent, String key) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getStringExtra(key);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean G(OneTimeSport oneTimeSport) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(oneTimeSport.getMetaData());
            if (!jSONObject.has("vo2MaxExtra")) {
                bpo.a.b("Vo2MaxService", "metaData has no key name vo2MaxExtra");
                return false;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("vo2MaxExtra");
            String string = jSONObject2.getString("checksumStr");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                this.mChecksumStr = string;
                bpo.a.b("Vo2MaxService", "checksumStr update from record:" + string);
            }
            bpo.a.b("Vo2MaxService", "vo2MaxExtra:" + jSONObject2);
            return true;
        } catch (Exception e2) {
            bpo.a.b("Vo2MaxService", "hasVo2Max err:" + e2.getMessage());
            return false;
        }
    }

    public final void H(final int startId, long lastRecordTime) {
        bpo bpoVar = bpo.a;
        bpoVar.b("Vo2MaxService", "查询记录开始 " + lastRecordTime);
        Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
        final String strR = vo2MaxUtil.r();
        if (strR == null || strR.length() == 0) {
            bpoVar.b("Vo2MaxService", "no connected device");
            stopSelf(startId);
        } else {
            this.mVo2maxCalculating = true;
            vo2MaxUtil.J(lastRecordTime, System.currentTimeMillis(), new Function1() { // from class: com.oplus.aiunit.vision.mpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxService.I(this.i, strR, startId, (List) obj);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.npo
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Vo2MaxService.K(this.i, startId);
                }
            });
        }
    }

    public final void L(String recordId, Output data) {
        Intent intent = new Intent("com.heytap.health.vo2max.calculate_result");
        intent.putExtra("record_id", recordId);
        intent.putExtra("record_vo2max", data.vo2max);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    public final void M(String mac, Long time, Float vo2Max) {
        bpo.a.b("Vo2MaxService", "sync vo2max to device " + mac + " " + time + " " + vo2Max);
        if (mac == null || time == null || vo2Max == null) {
            return;
        }
        Vo2MaxUtil.a.O(mac, time.longValue(), vo2Max.floatValue(), new Function1() { // from class: com.oplus.aiunit.vision.kpo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Vo2MaxService.N(this.i, (String) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.lpo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Vo2MaxService.O(this.i, (String) obj);
            }
        });
    }

    public final void P(String mac) {
        ocd.d0(0).D0(mqh.d()).h0(oc0.b()).e0(new d(mac)).subscribe(new e(mac));
    }

    public final void Q(long newRecordTime, float newVo2Max) {
        String strT;
        String str;
        String strR;
        Map<String, Long> map = this.mLastRecordTime;
        Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
        String str2 = map.get(vo2MaxUtil.r()) + "--vo2--" + newVo2Max + "--vo2--" + newRecordTime + "--vo2--" + this.mChecksumStr;
        String strR2 = vo2MaxUtil.r();
        List listSplit$default = null;
        if (strR2 != null) {
            strT = hnh.m("com.heytap.health.sport.vo2max.calculate.service").t(this.mSsoId + strR2);
        } else {
            strT = null;
        }
        bpo bpoVar = bpo.a;
        List listSplit$default2 = StringsKt.split$default((CharSequence) str2, new String[]{"--vo2--"}, false, 0, 6, (Object) null);
        if (strT != null) {
            str = strT;
            listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"--vo2--"}, false, 0, 6, (Object) null);
        } else {
            str = strT;
        }
        bpoVar.b("Vo2MaxService", "vo2maxData:" + listSplit$default2 + " ,vo2maxDataSP:" + listSplit$default);
        if (Intrinsics.areEqual(str2, str) || (strR = vo2MaxUtil.r()) == null) {
            return;
        }
        hnh.m("com.heytap.health.sport.vo2max.calculate.service").B(this.mSsoId + strR, str2);
    }

    public final void R(Function0<Unit> onSuccess) {
        if (A()) {
            Vo2MaxUtil.a.K(new Function0() { // from class: com.oplus.aiunit.vision.opo
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Vo2MaxService.S(this.i);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.ppo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Vo2MaxService.T(this.i, (String) obj));
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.qpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Vo2MaxService.U(this.i, (String) obj));
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.epo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Vo2MaxService.V(this.i, (String) obj));
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.fpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(Vo2MaxService.W(this.i, (String) obj));
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.gpo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Vo2MaxService.X(this.i, ((Integer) obj).intValue());
                }
            }, onSuccess);
        } else {
            onSuccess.invoke();
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        bpo.a.b("Vo2MaxService", "onCreate()");
        Vo2MaxUtil.a.u();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        bpo.a.b("Vo2MaxService", "onDestroy()");
    }

    @Override // com.heytap.health.base.base.BaseService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        if (!B(intent, startId)) {
            stopSelf(startId);
        }
        return super.onStartCommand(intent, flags, startId);
    }

    public final void y(List<? extends TrackMetadataStat> list, Function0<Unit> finishCal) {
        BuildersKt__Builders_commonKt.launch$default(this.mCoroutineScope, null, null, new Vo2MaxService$calSportsVo2Max$1(list, this, new Ref.ObjectRef(), new Ref.ObjectRef(), new Ref.ObjectRef(), finishCal, null), 3, null);
    }

    public final Output z(OneTimeSport data, String checksumStr) {
        if (data == null) {
            bpo.a.b("Vo2MaxService", "calculate -> data is null");
            return null;
        }
        Vo2MaxUtil vo2MaxUtil = Vo2MaxUtil.a;
        com.heytap.health.vo2.para.UserInfo userInfoS = vo2MaxUtil.s(data.getStartTimestamp(), this.mBirthday, this.mGender, this.mWeight, this.mHeight, this.mRestHR);
        if (userInfoS != null) {
            return vo2MaxUtil.h(data, userInfoS, checksumStr);
        }
        bpo.a.b("Vo2MaxService", "calculate -> userInfo is null");
        return null;
    }
}
