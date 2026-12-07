package com.heytap.health.browser.executors;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.Entry;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.browser.executors.EcgInterfaceForH5;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.EcgActiveStateBean;
import com.heytap.health.health.HealthService;
import com.heytap.health.operation.ecg.ECGService;
import com.heytap.health.operation.ecg.helper.EcgRegionController;
import com.op.proto.ECGMeasureType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mq6;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.qya;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yp6;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 O2\u00020\u0001:\u0003CPQB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0081\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042f\u0010\u0011\u001ab\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014¢\u0006\u0004\b\u001d\u0010\u001eJh\u0010$\u001a\u00020\u00102M\u0010\"\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u001f2\b\u0010#\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010*Jf\u0010,\u001a\u00020\u00102M\u0010\"\u001aI\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u001f2\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010%J:\u00100\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\r2!\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00100.H\u0002¢\u0006\u0004\b0\u00101JG\u0010:\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u000202H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0014H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010A\u001a\u00020\u000b2\b\u0010@\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bA\u0010BR\u001a\u0010G\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR#\u0010N\u001a\n I*\u0004\u0018\u00010H0H8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006R"}, d2 = {"Lcom/heytap/health/browser/executors/EcgInterfaceForH5;", "", "<init>", "()V", "Lcom/google/gson/JsonObject;", "paramJsonObject", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "isSuccess", "Lcom/google/gson/JsonElement;", "result", "", "type", "message", "", "handleOnAppCallBack", TtmlNode.TAG_P, "(Lcom/google/gson/JsonObject;Lkotlin/jvm/functions/Function4;)Lcom/google/gson/JsonElement;", "", "Lcom/heytap/databaseengine/model/ECGRecord;", "ecgRecords", "w", "(Ljava/util/List;)V", "ecgRecord", "Lcom/github/mikephil/charting/data/Entry;", "explainData", "Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgDetail;", "z", "(Lcom/heytap/databaseengine/model/ECGRecord;Ljava/util/List;)Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgDetail;", "Lkotlin/Function3;", "data", "success", "handleData", "h5Version", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lkotlin/jvm/functions/Function3;Ljava/lang/String;)V", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgStatData;", "x", "(Lcom/heytap/databaseengine/model/ECGRecord;)Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgStatData;", "ecgItemId", "B", "dataId", "Lkotlin/Function1;", "handleResult", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "highWarnHeartRate", "lowWarnHeartRate", "testModeOpen", "lowFreqSwitch", "powerFreqFilter50", "powerFreqFilter60", "measureDuration", "C", "(IIZZZZI)Z", "n", "()Lcom/google/gson/JsonObject;", "y", "(Ljava/util/List;)Lcom/google/gson/JsonElement;", "source", "D", "(Ljava/lang/String;)Lcom/google/gson/JsonElement;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "o", "()Ljava/lang/String;", "TAG", "Lcom/heytap/health/core/router/providers/IECGService;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/core/router/providers/IECGService;", "ecgService", "c", "EcgStatData", "EcgDetail", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgInterfaceForH5.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgInterfaceForH5.kt\ncom/heytap/health/browser/executors/EcgInterfaceForH5\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,575:1\n1869#2,2:576\n1491#2:578\n1516#2,3:579\n1519#2,3:589\n382#3,7:582\n216#4,2:592\n*S KotlinDebug\n*F\n+ 1 EcgInterfaceForH5.kt\ncom/heytap/health/browser/executors/EcgInterfaceForH5\n*L\n287#1:576,2\n448#1:578\n448#1:579,3\n448#1:589,3\n448#1:582,7\n449#1:592,2\n*E\n"})
/* loaded from: classes8.dex */
public final class EcgInterfaceForH5 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static String d = "";

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "EcgInterfaceForH5";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy ecgService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.uq6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EcgInterfaceForH5.l();
        }
    });

    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bY\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010S\u001a\u00020\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010V\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010W\u001a\u00020\tHÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010$J\t\u0010Y\u001a\u00020\tHÆ\u0003J\t\u0010Z\u001a\u00020\tHÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u00105J\t\u0010`\u001a\u00020\tHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0080\u0002\u0010h\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010iJ\u0013\u0010j\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010m\u001a\u00020\tHÖ\u0001J\t\u0010n\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R\u001e\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001e\"\u0004\b<\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0010\n\u0002\u00108\u001a\u0004\bA\u00105\"\u0004\bB\u00107R\u001a\u0010\u0013\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010+\"\u0004\bD\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u001e\"\u0004\bF\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u001e\"\u0004\bH\u0010 R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u001e\"\u0004\bJ\u0010 R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001e\"\u0004\bP\u0010 R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@¨\u0006o"}, d2 = {"Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgDetail;", "", "clientDataId", "", "deviceUniqueId", "startTimeStamp", "", "endTimeStamp", DBTableConstants.ECGRecordTable.HAND, "", "ecgStartTimeStamp", "version", "avgHeartRate", "expertState", "reportId", "serviceApplyId", "personState", "Lcom/google/gson/JsonElement;", "deviceVersion", "syncStatus", "ecgAppVersion", "appVersion", "ecgResultId", "userInfo", "ecgResultName", "symptoms", "explainData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "getClientDataId", "()Ljava/lang/String;", "setClientDataId", "(Ljava/lang/String;)V", "getDeviceUniqueId", "setDeviceUniqueId", "getStartTimeStamp", "()Ljava/lang/Long;", "setStartTimeStamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getEndTimeStamp", "setEndTimeStamp", "getHand", "()I", "setHand", "(I)V", "getEcgStartTimeStamp", "setEcgStartTimeStamp", "getVersion", "setVersion", "getAvgHeartRate", "setAvgHeartRate", "getExpertState", "()Ljava/lang/Integer;", "setExpertState", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getReportId", "setReportId", "getServiceApplyId", "setServiceApplyId", "getPersonState", "()Lcom/google/gson/JsonElement;", "setPersonState", "(Lcom/google/gson/JsonElement;)V", "getDeviceVersion", "setDeviceVersion", "getSyncStatus", "setSyncStatus", "getEcgAppVersion", "setEcgAppVersion", "getAppVersion", "setAppVersion", "getEcgResultId", "setEcgResultId", "getUserInfo", "setUserInfo", "getEcgResultName", "setEcgResultName", "getSymptoms", "setSymptoms", "getExplainData", "setExplainData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgDetail;", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EcgDetail {

        @Nullable
        private String appVersion;
        private int avgHeartRate;

        @NotNull
        private String clientDataId;

        @Nullable
        private String deviceUniqueId;

        @Nullable
        private Integer deviceVersion;

        @Nullable
        private String ecgAppVersion;

        @Nullable
        private String ecgResultId;

        @Nullable
        private String ecgResultName;

        @Nullable
        private Long ecgStartTimeStamp;

        @Nullable
        private Long endTimeStamp;

        @Nullable
        private Integer expertState;

        @Nullable
        private JsonElement explainData;
        private int hand;

        @Nullable
        private JsonElement personState;

        @Nullable
        private String reportId;

        @Nullable
        private String serviceApplyId;

        @Nullable
        private Long startTimeStamp;

        @Nullable
        private String symptoms;
        private int syncStatus;

        @Nullable
        private JsonElement userInfo;
        private int version;

        public EcgDetail(@NotNull String clientDataId, @Nullable String str, @Nullable Long l, @Nullable Long l2, int i, @Nullable Long l3, int i2, int i3, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @Nullable JsonElement jsonElement, @Nullable Integer num2, int i4, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable JsonElement jsonElement2, @Nullable String str7, @Nullable String str8, @Nullable JsonElement jsonElement3) {
            Intrinsics.checkNotNullParameter(clientDataId, "clientDataId");
            this.clientDataId = clientDataId;
            this.deviceUniqueId = str;
            this.startTimeStamp = l;
            this.endTimeStamp = l2;
            this.hand = i;
            this.ecgStartTimeStamp = l3;
            this.version = i2;
            this.avgHeartRate = i3;
            this.expertState = num;
            this.reportId = str2;
            this.serviceApplyId = str3;
            this.personState = jsonElement;
            this.deviceVersion = num2;
            this.syncStatus = i4;
            this.ecgAppVersion = str4;
            this.appVersion = str5;
            this.ecgResultId = str6;
            this.userInfo = jsonElement2;
            this.ecgResultName = str7;
            this.symptoms = str8;
            this.explainData = jsonElement3;
        }

        public static /* synthetic */ EcgDetail copy$default(EcgDetail ecgDetail, String str, String str2, Long l, Long l2, int i, Long l3, int i2, int i3, Integer num, String str3, String str4, JsonElement jsonElement, Integer num2, int i4, String str5, String str6, String str7, JsonElement jsonElement2, String str8, String str9, JsonElement jsonElement3, int i5, Object obj) {
            JsonElement jsonElement4;
            String str10;
            String str11 = (i5 & 1) != 0 ? ecgDetail.clientDataId : str;
            String str12 = (i5 & 2) != 0 ? ecgDetail.deviceUniqueId : str2;
            Long l4 = (i5 & 4) != 0 ? ecgDetail.startTimeStamp : l;
            Long l5 = (i5 & 8) != 0 ? ecgDetail.endTimeStamp : l2;
            int i6 = (i5 & 16) != 0 ? ecgDetail.hand : i;
            Long l6 = (i5 & 32) != 0 ? ecgDetail.ecgStartTimeStamp : l3;
            int i7 = (i5 & 64) != 0 ? ecgDetail.version : i2;
            int i8 = (i5 & 128) != 0 ? ecgDetail.avgHeartRate : i3;
            Integer num3 = (i5 & 256) != 0 ? ecgDetail.expertState : num;
            String str13 = (i5 & 512) != 0 ? ecgDetail.reportId : str3;
            String str14 = (i5 & 1024) != 0 ? ecgDetail.serviceApplyId : str4;
            JsonElement jsonElement5 = (i5 & 2048) != 0 ? ecgDetail.personState : jsonElement;
            Integer num4 = (i5 & 4096) != 0 ? ecgDetail.deviceVersion : num2;
            int i9 = (i5 & 8192) != 0 ? ecgDetail.syncStatus : i4;
            String str15 = str11;
            String str16 = (i5 & 16384) != 0 ? ecgDetail.ecgAppVersion : str5;
            String str17 = (i5 & 32768) != 0 ? ecgDetail.appVersion : str6;
            String str18 = (i5 & 65536) != 0 ? ecgDetail.ecgResultId : str7;
            JsonElement jsonElement6 = (i5 & 131072) != 0 ? ecgDetail.userInfo : jsonElement2;
            String str19 = (i5 & 262144) != 0 ? ecgDetail.ecgResultName : str8;
            String str20 = (i5 & 524288) != 0 ? ecgDetail.symptoms : str9;
            if ((i5 & 1048576) != 0) {
                str10 = str20;
                jsonElement4 = ecgDetail.explainData;
            } else {
                jsonElement4 = jsonElement3;
                str10 = str20;
            }
            return ecgDetail.copy(str15, str12, l4, l5, i6, l6, i7, i8, num3, str13, str14, jsonElement5, num4, i9, str16, str17, str18, jsonElement6, str19, str10, jsonElement4);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getClientDataId() {
            return this.clientDataId;
        }

        @Nullable
        /* renamed from: component10, reason: from getter */
        public final String getReportId() {
            return this.reportId;
        }

        @Nullable
        /* renamed from: component11, reason: from getter */
        public final String getServiceApplyId() {
            return this.serviceApplyId;
        }

        @Nullable
        /* renamed from: component12, reason: from getter */
        public final JsonElement getPersonState() {
            return this.personState;
        }

        @Nullable
        /* renamed from: component13, reason: from getter */
        public final Integer getDeviceVersion() {
            return this.deviceVersion;
        }

        /* renamed from: component14, reason: from getter */
        public final int getSyncStatus() {
            return this.syncStatus;
        }

        @Nullable
        /* renamed from: component15, reason: from getter */
        public final String getEcgAppVersion() {
            return this.ecgAppVersion;
        }

        @Nullable
        /* renamed from: component16, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        @Nullable
        /* renamed from: component17, reason: from getter */
        public final String getEcgResultId() {
            return this.ecgResultId;
        }

        @Nullable
        /* renamed from: component18, reason: from getter */
        public final JsonElement getUserInfo() {
            return this.userInfo;
        }

        @Nullable
        /* renamed from: component19, reason: from getter */
        public final String getEcgResultName() {
            return this.ecgResultName;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getDeviceUniqueId() {
            return this.deviceUniqueId;
        }

        @Nullable
        /* renamed from: component20, reason: from getter */
        public final String getSymptoms() {
            return this.symptoms;
        }

        @Nullable
        /* renamed from: component21, reason: from getter */
        public final JsonElement getExplainData() {
            return this.explainData;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final Long getEndTimeStamp() {
            return this.endTimeStamp;
        }

        /* renamed from: component5, reason: from getter */
        public final int getHand() {
            return this.hand;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final Long getEcgStartTimeStamp() {
            return this.ecgStartTimeStamp;
        }

        /* renamed from: component7, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        /* renamed from: component8, reason: from getter */
        public final int getAvgHeartRate() {
            return this.avgHeartRate;
        }

        @Nullable
        /* renamed from: component9, reason: from getter */
        public final Integer getExpertState() {
            return this.expertState;
        }

        @NotNull
        public final EcgDetail copy(@NotNull String clientDataId, @Nullable String deviceUniqueId, @Nullable Long startTimeStamp, @Nullable Long endTimeStamp, int hand, @Nullable Long ecgStartTimeStamp, int version, int avgHeartRate, @Nullable Integer expertState, @Nullable String reportId, @Nullable String serviceApplyId, @Nullable JsonElement personState, @Nullable Integer deviceVersion, int syncStatus, @Nullable String ecgAppVersion, @Nullable String appVersion, @Nullable String ecgResultId, @Nullable JsonElement userInfo, @Nullable String ecgResultName, @Nullable String symptoms, @Nullable JsonElement explainData) {
            Intrinsics.checkNotNullParameter(clientDataId, "clientDataId");
            return new EcgDetail(clientDataId, deviceUniqueId, startTimeStamp, endTimeStamp, hand, ecgStartTimeStamp, version, avgHeartRate, expertState, reportId, serviceApplyId, personState, deviceVersion, syncStatus, ecgAppVersion, appVersion, ecgResultId, userInfo, ecgResultName, symptoms, explainData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EcgDetail)) {
                return false;
            }
            EcgDetail ecgDetail = (EcgDetail) other;
            return Intrinsics.areEqual(this.clientDataId, ecgDetail.clientDataId) && Intrinsics.areEqual(this.deviceUniqueId, ecgDetail.deviceUniqueId) && Intrinsics.areEqual(this.startTimeStamp, ecgDetail.startTimeStamp) && Intrinsics.areEqual(this.endTimeStamp, ecgDetail.endTimeStamp) && this.hand == ecgDetail.hand && Intrinsics.areEqual(this.ecgStartTimeStamp, ecgDetail.ecgStartTimeStamp) && this.version == ecgDetail.version && this.avgHeartRate == ecgDetail.avgHeartRate && Intrinsics.areEqual(this.expertState, ecgDetail.expertState) && Intrinsics.areEqual(this.reportId, ecgDetail.reportId) && Intrinsics.areEqual(this.serviceApplyId, ecgDetail.serviceApplyId) && Intrinsics.areEqual(this.personState, ecgDetail.personState) && Intrinsics.areEqual(this.deviceVersion, ecgDetail.deviceVersion) && this.syncStatus == ecgDetail.syncStatus && Intrinsics.areEqual(this.ecgAppVersion, ecgDetail.ecgAppVersion) && Intrinsics.areEqual(this.appVersion, ecgDetail.appVersion) && Intrinsics.areEqual(this.ecgResultId, ecgDetail.ecgResultId) && Intrinsics.areEqual(this.userInfo, ecgDetail.userInfo) && Intrinsics.areEqual(this.ecgResultName, ecgDetail.ecgResultName) && Intrinsics.areEqual(this.symptoms, ecgDetail.symptoms) && Intrinsics.areEqual(this.explainData, ecgDetail.explainData);
        }

        @Nullable
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final int getAvgHeartRate() {
            return this.avgHeartRate;
        }

        @NotNull
        public final String getClientDataId() {
            return this.clientDataId;
        }

        @Nullable
        public final String getDeviceUniqueId() {
            return this.deviceUniqueId;
        }

        @Nullable
        public final Integer getDeviceVersion() {
            return this.deviceVersion;
        }

        @Nullable
        public final String getEcgAppVersion() {
            return this.ecgAppVersion;
        }

        @Nullable
        public final String getEcgResultId() {
            return this.ecgResultId;
        }

        @Nullable
        public final String getEcgResultName() {
            return this.ecgResultName;
        }

        @Nullable
        public final Long getEcgStartTimeStamp() {
            return this.ecgStartTimeStamp;
        }

        @Nullable
        public final Long getEndTimeStamp() {
            return this.endTimeStamp;
        }

        @Nullable
        public final Integer getExpertState() {
            return this.expertState;
        }

        @Nullable
        public final JsonElement getExplainData() {
            return this.explainData;
        }

        public final int getHand() {
            return this.hand;
        }

        @Nullable
        public final JsonElement getPersonState() {
            return this.personState;
        }

        @Nullable
        public final String getReportId() {
            return this.reportId;
        }

        @Nullable
        public final String getServiceApplyId() {
            return this.serviceApplyId;
        }

        @Nullable
        public final Long getStartTimeStamp() {
            return this.startTimeStamp;
        }

        @Nullable
        public final String getSymptoms() {
            return this.symptoms;
        }

        public final int getSyncStatus() {
            return this.syncStatus;
        }

        @Nullable
        public final JsonElement getUserInfo() {
            return this.userInfo;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            int iHashCode = this.clientDataId.hashCode() * 31;
            String str = this.deviceUniqueId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.startTimeStamp;
            int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.endTimeStamp;
            int iHashCode4 = (((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31) + Integer.hashCode(this.hand)) * 31;
            Long l3 = this.ecgStartTimeStamp;
            int iHashCode5 = (((((iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31) + Integer.hashCode(this.version)) * 31) + Integer.hashCode(this.avgHeartRate)) * 31;
            Integer num = this.expertState;
            int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.reportId;
            int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.serviceApplyId;
            int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
            JsonElement jsonElement = this.personState;
            int iHashCode9 = (iHashCode8 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
            Integer num2 = this.deviceVersion;
            int iHashCode10 = (((iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.syncStatus)) * 31;
            String str4 = this.ecgAppVersion;
            int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.appVersion;
            int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.ecgResultId;
            int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
            JsonElement jsonElement2 = this.userInfo;
            int iHashCode14 = (iHashCode13 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
            String str7 = this.ecgResultName;
            int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.symptoms;
            int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
            JsonElement jsonElement3 = this.explainData;
            return iHashCode16 + (jsonElement3 != null ? jsonElement3.hashCode() : 0);
        }

        public final void setAppVersion(@Nullable String str) {
            this.appVersion = str;
        }

        public final void setAvgHeartRate(int i) {
            this.avgHeartRate = i;
        }

        public final void setClientDataId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.clientDataId = str;
        }

        public final void setDeviceUniqueId(@Nullable String str) {
            this.deviceUniqueId = str;
        }

        public final void setDeviceVersion(@Nullable Integer num) {
            this.deviceVersion = num;
        }

        public final void setEcgAppVersion(@Nullable String str) {
            this.ecgAppVersion = str;
        }

        public final void setEcgResultId(@Nullable String str) {
            this.ecgResultId = str;
        }

        public final void setEcgResultName(@Nullable String str) {
            this.ecgResultName = str;
        }

        public final void setEcgStartTimeStamp(@Nullable Long l) {
            this.ecgStartTimeStamp = l;
        }

        public final void setEndTimeStamp(@Nullable Long l) {
            this.endTimeStamp = l;
        }

        public final void setExpertState(@Nullable Integer num) {
            this.expertState = num;
        }

        public final void setExplainData(@Nullable JsonElement jsonElement) {
            this.explainData = jsonElement;
        }

        public final void setHand(int i) {
            this.hand = i;
        }

        public final void setPersonState(@Nullable JsonElement jsonElement) {
            this.personState = jsonElement;
        }

        public final void setReportId(@Nullable String str) {
            this.reportId = str;
        }

        public final void setServiceApplyId(@Nullable String str) {
            this.serviceApplyId = str;
        }

        public final void setStartTimeStamp(@Nullable Long l) {
            this.startTimeStamp = l;
        }

        public final void setSymptoms(@Nullable String str) {
            this.symptoms = str;
        }

        public final void setSyncStatus(int i) {
            this.syncStatus = i;
        }

        public final void setUserInfo(@Nullable JsonElement jsonElement) {
            this.userInfo = jsonElement;
        }

        public final void setVersion(int i) {
            this.version = i;
        }

        @NotNull
        public String toString() {
            return "EcgDetail(clientDataId=" + this.clientDataId + ", deviceUniqueId=" + this.deviceUniqueId + ", startTimeStamp=" + this.startTimeStamp + ", endTimeStamp=" + this.endTimeStamp + ", hand=" + this.hand + ", ecgStartTimeStamp=" + this.ecgStartTimeStamp + ", version=" + this.version + ", avgHeartRate=" + this.avgHeartRate + ", expertState=" + this.expertState + ", reportId=" + this.reportId + ", serviceApplyId=" + this.serviceApplyId + ", personState=" + this.personState + ", deviceVersion=" + this.deviceVersion + ", syncStatus=" + this.syncStatus + ", ecgAppVersion=" + this.ecgAppVersion + ", appVersion=" + this.appVersion + ", ecgResultId=" + this.ecgResultId + ", userInfo=" + this.userInfo + ", ecgResultName=" + this.ecgResultName + ", symptoms=" + this.symptoms + ", explainData=" + this.explainData + ")";
        }
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0005HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0010\"\u0004\b\"\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012¨\u00063"}, d2 = {"Lcom/heytap/health/browser/executors/EcgInterfaceForH5$EcgStatData;", "", "dataId", "", "avgHeartRate", "", "createTime", "", "ecgAppVersion", "appVersion", "ecgResultId", "ecgResultName", "symptoms", "<init>", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDataId", "()Ljava/lang/String;", "setDataId", "(Ljava/lang/String;)V", "getAvgHeartRate", "()I", "setAvgHeartRate", "(I)V", "getCreateTime", "()J", "setCreateTime", "(J)V", "getEcgAppVersion", "setEcgAppVersion", "getAppVersion", "setAppVersion", "getEcgResultId", "setEcgResultId", "getEcgResultName", "setEcgResultName", "getSymptoms", "setSymptoms", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class EcgStatData {

        @Nullable
        private String appVersion;
        private int avgHeartRate;
        private long createTime;

        @NotNull
        private String dataId;

        @Nullable
        private String ecgAppVersion;

        @Nullable
        private String ecgResultId;

        @Nullable
        private String ecgResultName;

        @Nullable
        private String symptoms;

        public EcgStatData(@NotNull String dataId, int i, long j, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            Intrinsics.checkNotNullParameter(dataId, "dataId");
            this.dataId = dataId;
            this.avgHeartRate = i;
            this.createTime = j;
            this.ecgAppVersion = str;
            this.appVersion = str2;
            this.ecgResultId = str3;
            this.ecgResultName = str4;
            this.symptoms = str5;
        }

        public static /* synthetic */ EcgStatData copy$default(EcgStatData ecgStatData, String str, int i, long j, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = ecgStatData.dataId;
            }
            if ((i2 & 2) != 0) {
                i = ecgStatData.avgHeartRate;
            }
            if ((i2 & 4) != 0) {
                j = ecgStatData.createTime;
            }
            if ((i2 & 8) != 0) {
                str2 = ecgStatData.ecgAppVersion;
            }
            if ((i2 & 16) != 0) {
                str3 = ecgStatData.appVersion;
            }
            if ((i2 & 32) != 0) {
                str4 = ecgStatData.ecgResultId;
            }
            if ((i2 & 64) != 0) {
                str5 = ecgStatData.ecgResultName;
            }
            if ((i2 & 128) != 0) {
                str6 = ecgStatData.symptoms;
            }
            String str7 = str6;
            String str8 = str4;
            String str9 = str2;
            long j2 = j;
            return ecgStatData.copy(str, i, j2, str9, str3, str8, str5, str7);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDataId() {
            return this.dataId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getAvgHeartRate() {
            return this.avgHeartRate;
        }

        /* renamed from: component3, reason: from getter */
        public final long getCreateTime() {
            return this.createTime;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getEcgAppVersion() {
            return this.ecgAppVersion;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getEcgResultId() {
            return this.ecgResultId;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final String getEcgResultName() {
            return this.ecgResultName;
        }

        @Nullable
        /* renamed from: component8, reason: from getter */
        public final String getSymptoms() {
            return this.symptoms;
        }

        @NotNull
        public final EcgStatData copy(@NotNull String dataId, int avgHeartRate, long createTime, @Nullable String ecgAppVersion, @Nullable String appVersion, @Nullable String ecgResultId, @Nullable String ecgResultName, @Nullable String symptoms) {
            Intrinsics.checkNotNullParameter(dataId, "dataId");
            return new EcgStatData(dataId, avgHeartRate, createTime, ecgAppVersion, appVersion, ecgResultId, ecgResultName, symptoms);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EcgStatData)) {
                return false;
            }
            EcgStatData ecgStatData = (EcgStatData) other;
            return Intrinsics.areEqual(this.dataId, ecgStatData.dataId) && this.avgHeartRate == ecgStatData.avgHeartRate && this.createTime == ecgStatData.createTime && Intrinsics.areEqual(this.ecgAppVersion, ecgStatData.ecgAppVersion) && Intrinsics.areEqual(this.appVersion, ecgStatData.appVersion) && Intrinsics.areEqual(this.ecgResultId, ecgStatData.ecgResultId) && Intrinsics.areEqual(this.ecgResultName, ecgStatData.ecgResultName) && Intrinsics.areEqual(this.symptoms, ecgStatData.symptoms);
        }

        @Nullable
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final int getAvgHeartRate() {
            return this.avgHeartRate;
        }

        public final long getCreateTime() {
            return this.createTime;
        }

        @NotNull
        public final String getDataId() {
            return this.dataId;
        }

        @Nullable
        public final String getEcgAppVersion() {
            return this.ecgAppVersion;
        }

        @Nullable
        public final String getEcgResultId() {
            return this.ecgResultId;
        }

        @Nullable
        public final String getEcgResultName() {
            return this.ecgResultName;
        }

        @Nullable
        public final String getSymptoms() {
            return this.symptoms;
        }

        public int hashCode() {
            int iHashCode = ((((this.dataId.hashCode() * 31) + Integer.hashCode(this.avgHeartRate)) * 31) + Long.hashCode(this.createTime)) * 31;
            String str = this.ecgAppVersion;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.appVersion;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ecgResultId;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ecgResultName;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.symptoms;
            return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
        }

        public final void setAppVersion(@Nullable String str) {
            this.appVersion = str;
        }

        public final void setAvgHeartRate(int i) {
            this.avgHeartRate = i;
        }

        public final void setCreateTime(long j) {
            this.createTime = j;
        }

        public final void setDataId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.dataId = str;
        }

        public final void setEcgAppVersion(@Nullable String str) {
            this.ecgAppVersion = str;
        }

        public final void setEcgResultId(@Nullable String str) {
            this.ecgResultId = str;
        }

        public final void setEcgResultName(@Nullable String str) {
            this.ecgResultName = str;
        }

        public final void setSymptoms(@Nullable String str) {
            this.symptoms = str;
        }

        @NotNull
        public String toString() {
            return "EcgStatData(dataId=" + this.dataId + ", avgHeartRate=" + this.avgHeartRate + ", createTime=" + this.createTime + ", ecgAppVersion=" + this.ecgAppVersion + ", appVersion=" + this.appVersion + ", ecgResultId=" + this.ecgResultId + ", ecgResultName=" + this.ecgResultName + ", symptoms=" + this.symptoms + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/heytap/health/browser/executors/EcgInterfaceForH5$a;", "", "<init>", "()V", "", "staticH5Version", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "setStaticH5Version", "(Ljava/lang/String;)V", "ECG_MEASURE_DURATION_KEY", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.browser.executors.EcgInterfaceForH5$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final String a() {
            return EcgInterfaceForH5.d;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/browser/executors/EcgInterfaceForH5$b", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<Boolean, Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super Boolean, Unit> function1) {
            this.j = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            Intrinsics.checkNotNullParameter(result, "result");
            f2b.o(EcgInterfaceForH5.this.getTAG(), "deleteRecord errorCode = " + result.getErrorCode());
            this.j.invoke(Boolean.valueOf(result.getErrorCode() == 0));
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/browser/executors/EcgInterfaceForH5$c", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends yv0<CommonBackBean> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.o(EcgInterfaceForH5.this.getTAG(), "insertFreshDataWithH5Ver insert do error:" + e.getMessage());
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            if (result != null) {
                EcgInterfaceForH5 ecgInterfaceForH5 = EcgInterfaceForH5.this;
                if (result.getErrorCode() == 0) {
                    f2b.o(ecgInterfaceForH5.getTAG(), "insertFreshDataWithH5Ver insert success!");
                    return;
                }
                f2b.o(ecgInterfaceForH5.getTAG(), "insertFreshDataWithH5Ver error:" + result);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"com/heytap/health/browser/executors/EcgInterfaceForH5$d", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEcgInterfaceForH5.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgInterfaceForH5.kt\ncom/heytap/health/browser/executors/EcgInterfaceForH5$queryAllEcgDataAndUpdateH5Version$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,575:1\n774#2:576\n865#2,2:577\n827#2:579\n855#2,2:580\n*S KotlinDebug\n*F\n+ 1 EcgInterfaceForH5.kt\ncom/heytap/health/browser/executors/EcgInterfaceForH5$queryAllEcgDataAndUpdateH5Version$1\n*L\n239#1:576\n239#1:577,2\n239#1:579\n239#1:580,2\n*E\n"})
    public static final class d extends yv0<CommonBackBean> {
        public final /* synthetic */ List<EcgStatData> j;
        public final /* synthetic */ Function3<JsonElement, Boolean, String, Unit> k;
        public final /* synthetic */ String l;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<EcgStatData> list, Function3<? super JsonElement, ? super Boolean, ? super String, Unit> function3, String str) {
            this.j = list;
            this.k = function3;
            this.l = str;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(CommonBackBean t) {
            Intrinsics.checkNotNullParameter(t, "t");
            f2b.o(EcgInterfaceForH5.this.getTAG(), "has called onNext!!!!");
            super.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            f2b.g(EcgInterfaceForH5.this.getTAG(), "fetch ecg data error, msg : " + e.getMessage());
            Function3<JsonElement, Boolean, String, Unit> function3 = this.k;
            Boolean bool = Boolean.FALSE;
            String message = e.getMessage();
            if (message == null) {
                message = "queryAllEcgData error!";
            }
            function3.invoke(null, bool, message);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (!qya.a(commonBackBean)) {
                if (commonBackBean.getObj() == null) {
                    f2b.o(EcgInterfaceForH5.this.getTAG(), "queryAllEcgData fetch success,but ecg size is null");
                    this.k.invoke(null, Boolean.TRUE, "ecg list == null");
                    return;
                }
                return;
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.ECGRecord>");
            List<ECGRecord> list = (List) obj;
            f2b.o(EcgInterfaceForH5.this.getTAG(), "ecgRecord size:" + list.size());
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (mq6.a((ECGRecord) obj2)) {
                    arrayList.add(obj2);
                }
            }
            String str = this.l;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                String appVersion = ((ECGRecord) obj3).getAppVersion();
                if (!(appVersion != null ? appVersion.equals(str) : false)) {
                    arrayList2.add(obj3);
                }
            }
            EcgInterfaceForH5 ecgInterfaceForH5 = EcgInterfaceForH5.this;
            String str2 = this.l;
            f2b.o(ecgInterfaceForH5.getTAG(), "after filter,ecgRecord size:" + arrayList2.size());
            if (arrayList2.size() > 0) {
                ecgInterfaceForH5.E(arrayList2, str2);
                ecgInterfaceForH5.w(arrayList2);
            }
            f2b.o(EcgInterfaceForH5.this.getTAG(), "queryAllEcgRecords：size" + list.size());
            for (ECGRecord eCGRecord : list) {
                f2b.c(EcgInterfaceForH5.this.getTAG(), "origin ecgRecord:" + eCGRecord);
                if (mq6.a(eCGRecord)) {
                    EcgStatData ecgStatDataX = EcgInterfaceForH5.this.x(eCGRecord);
                    f2b.c(EcgInterfaceForH5.this.getTAG(), "after assemble ecgData:" + ecgStatDataX);
                    this.j.add(ecgStatDataX);
                }
            }
            f2b.o(EcgInterfaceForH5.this.getTAG(), "queryAllEcgData fetch success,data size:" + list.size());
            this.k.invoke(new Gson().toJsonTree(this.j), Boolean.TRUE, "queryAllEcgData fetch success");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/browser/executors/EcgInterfaceForH5$e", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "commonBackBean", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e extends yv0<CommonBackBean> {
        public final /* synthetic */ Function3<JsonElement, Boolean, String, Unit> j;
        public final /* synthetic */ String k;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function3<? super JsonElement, ? super Boolean, ? super String, Unit> function3, String str) {
            this.j = function3;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            super.onError(e);
            f2b.g(EcgInterfaceForH5.this.getTAG(), "fetch ecg data error, msg : " + e.getMessage());
            Function3<JsonElement, Boolean, String, Unit> function3 = this.j;
            Boolean bool = Boolean.FALSE;
            String message = e.getMessage();
            if (message == null) {
                message = "queryEcgDetailData error!";
            }
            function3.invoke(null, bool, message);
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.ECGRecord>");
            List list = (List) obj;
            if (list.isEmpty()) {
                f2b.g(EcgInterfaceForH5.this.getTAG(), "queryEcgDetailData ecgRecords for this id is null:" + this.k);
                this.j.invoke(null, Boolean.FALSE, "has no this ecgRecords:" + this.k);
                return;
            }
            f2b.o(EcgInterfaceForH5.this.getTAG(), "queryEcgDetailData fetch data success!");
            ArrayList<Entry> arrayListA1 = ((HealthService) u1.c().g(HealthService.class)).A1((ECGRecord) list.get(0));
            f2b.c(EcgInterfaceForH5.this.getTAG(), "queryEcgDetailData origin ecgRecord:" + list.get(0));
            f2b.c(EcgInterfaceForH5.this.getTAG(), "queryEcgDetailData after handle ecgEntries:" + arrayListA1);
            String appVersion = ((ECGRecord) list.get(0)).getAppVersion();
            if (appVersion == null || appVersion.length() == 0) {
                String tag = EcgInterfaceForH5.this.getTAG();
                Companion companion = EcgInterfaceForH5.INSTANCE;
                f2b.g(tag, "ecgDetailData originVersion is null,refresh by staticH5Version:" + companion.a() + ",id:" + ((ECGRecord) list.get(0)).getClientDataId());
                ((ECGRecord) list.get(0)).setAppVersion(companion.a());
            }
            Function3<JsonElement, Boolean, String, Unit> function3 = this.j;
            Gson gson = new Gson();
            EcgInterfaceForH5 ecgInterfaceForH5 = EcgInterfaceForH5.this;
            ECGRecord eCGRecord = (ECGRecord) list.get(0);
            Intrinsics.checkNotNull(arrayListA1);
            function3.invoke(gson.toJsonTree(ecgInterfaceForH5.z(eCGRecord, arrayListA1)), Boolean.TRUE, "queryEcgDetailData fetch data success");
        }
    }

    public static final IECGService l() {
        return (IECGService) u1.c().g(IECGService.class);
    }

    public static final Unit q(Function4 function4, String str, JsonElement jsonElement, boolean z, String str2) {
        function4.invoke(Boolean.valueOf(z), jsonElement, str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit r(Function4 function4, String str, JsonElement jsonElement, boolean z, String str2) {
        function4.invoke(Boolean.valueOf(z), jsonElement, str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit s(Function4 function4, String str, boolean z) {
        function4.invoke(Boolean.valueOf(z), null, str, "delete success:" + z);
        return Unit.INSTANCE;
    }

    public static final Unit t(EcgInterfaceForH5 ecgInterfaceForH5, Function4 function4, String str, EcgActiveStateBean ecgActiveStateBean) {
        String str2;
        if (ecgActiveStateBean == null || (str2 = ecgActiveStateBean.area) == null || str2.length() == 0) {
            f2b.o(ecgInterfaceForH5.TAG, "getActivateCountry activate country is null:" + ecgActiveStateBean);
            function4.invoke(Boolean.TRUE, new JsonPrimitive("US"), str, "getActivateCountry default country");
        } else {
            f2b.o(ecgInterfaceForH5.TAG, "getActivateCountry back:" + ecgActiveStateBean.area);
            function4.invoke(Boolean.TRUE, new JsonPrimitive(ecgActiveStateBean.area), str, "onGetCountry success");
        }
        return Unit.INSTANCE;
    }

    public static final Unit u(EcgInterfaceForH5 ecgInterfaceForH5, Function4 function4, String str, EcgActiveStateBean ecgActiveStateBean) {
        String str2;
        if (ecgActiveStateBean == null || (str2 = ecgActiveStateBean.area) == null || str2.length() == 0) {
            f2b.o(ecgInterfaceForH5.TAG, "needShowManual activate country is null:" + ecgActiveStateBean);
            Boolean bool = Boolean.TRUE;
            function4.invoke(bool, new JsonPrimitive(bool), str, "needShowManual no activate");
        } else {
            boolean zG = new EcgRegionController().g(ecgActiveStateBean);
            String str3 = ecgInterfaceForH5.TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("needShowManual back:");
            sb.append(!zG);
            f2b.o(str3, sb.toString());
            function4.invoke(Boolean.TRUE, new JsonPrimitive(Boolean.valueOf(!zG)), str, "needShowManual success");
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(EcgInterfaceForH5 ecgInterfaceForH5, JsonObject jsonObject, Function4 function4, String str, EcgActiveStateBean ecgActiveStateBean) {
        int i = -1;
        if (ecgActiveStateBean == null) {
            f2b.o(ecgInterfaceForH5.TAG, "queryECGAppDetailAsync activate state is null:" + ecgActiveStateBean);
            if (ECGService.z4(null)) {
                jsonObject.addProperty("ECGActivation", (Number) 0);
            } else {
                jsonObject.addProperty("ECGActivation", (Number) (-1));
            }
            function4.invoke(Boolean.TRUE, jsonObject, str, "queryECGAppDetailAsync no activate");
        } else {
            f2b.o(ecgInterfaceForH5.TAG, "queryECGAppDetailAsync ecg activation state :" + ecgActiveStateBean.isActive);
            boolean z = ecgActiveStateBean.isActive;
            yp6 yp6Var = new yp6();
            String area = ecgActiveStateBean.area;
            Intrinsics.checkNotNullExpressionValue(area, "area");
            int i2 = yp6Var.r(area) ? z ? 1 : 0 : 0;
            if (ECGService.z4(null)) {
                i = i2;
            } else {
                f2b.o(ecgInterfaceForH5.TAG, "need activate ecg device is null");
            }
            jsonObject.addProperty("ECGActivation", Integer.valueOf(i));
            function4.invoke(Boolean.TRUE, jsonObject, str, "queryECGAppDetailAsync success");
        }
        return Unit.INSTANCE;
    }

    public final void A(Function3<? super JsonElement, ? super Boolean, ? super String, Unit> handleData, String h5Version) {
        f2b.o(this.TAG, " ====  queryAllEcgData =====");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setDataTable(1012);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setStartTime(0L);
        f2b.o(this.TAG, "refresh staticH5Version:" + h5Version);
        d = h5Version;
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new d(new ArrayList(), handleData, h5Version));
    }

    public final void B(Function3<? super JsonElement, ? super Boolean, ? super String, Unit> handleData, String ecgItemId) {
        f2b.o(this.TAG, " ====  queryEcgDetailData =====");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setDataTable(1012);
        dataReadOption.setDataId(ecgItemId);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new e(handleData, ecgItemId));
    }

    public final boolean C(int highWarnHeartRate, int lowWarnHeartRate, boolean testModeOpen, boolean lowFreqSwitch, boolean powerFreqFilter50, boolean powerFreqFilter60, int measureDuration) {
        hnh hnhVarM = hnh.m("ecg_setting_table");
        hnhVarM.z("highWarnHeartRate", highWarnHeartRate);
        hnhVarM.z("lowWarnHeartRate", lowWarnHeartRate);
        hnhVarM.D("testModeOpen", testModeOpen);
        hnhVarM.D("lowFreqSwitch", lowFreqSwitch);
        hnhVarM.D("powerFreq50hz", powerFreqFilter50);
        hnhVarM.D("powerFreq60hz", powerFreqFilter60);
        hnhVarM.z("measureDuration", measureDuration);
        hnh.l().z("ecg_measure_type", testModeOpen ? 1 : 0);
        ECGMeasureType.ecg_measure_type_request_set_t.Builder lowestValue = ECGMeasureType.ecg_measure_type_request_set_t.newBuilder().setMeasureType(testModeOpen ? 1 : 0).setMaximumValue(highWarnHeartRate).setLowestValue(lowWarnHeartRate);
        if (!testModeOpen) {
            measureDuration = 0;
        }
        return lo4.devicePrimary.messageApi.b(new MessageEvent(5, 26, lowestValue.setMeasureDuration(measureDuration).build().toByteArray()));
    }

    public final JsonElement D(String source) {
        try {
            f2b.c(this.TAG, "transStrToJsonObject,source:" + source);
            if (source != null && source.length() != 0) {
                if (StringsKt.contains$default((CharSequence) source, (CharSequence) "\\n", false, 2, (Object) null)) {
                    source = StringsKt.replace$default(source, "\\n", "", false, 4, (Object) null);
                }
                Object objFromJson = new Gson().fromJson(source, (Class<Object>) JsonObject.class);
                Intrinsics.checkNotNull(objFromJson);
                return (JsonElement) objFromJson;
            }
            return new JsonPrimitive("");
        } catch (Exception e2) {
            f2b.g(this.TAG, "transStrToJsonObject parse error:" + e2.getMessage());
            return new JsonPrimitive("");
        }
    }

    public final void E(List<? extends ECGRecord> ecgRecords, String h5Version) {
        f2b.o(this.TAG, "updateEcgRecordVersion:" + h5Version);
        if (h5Version == null || h5Version.length() == 0 || ecgRecords == null) {
            return;
        }
        for (ECGRecord eCGRecord : ecgRecords) {
            String appVersion = eCGRecord.getAppVersion();
            if (appVersion == null || appVersion.length() == 0) {
                f2b.o(this.TAG, "updateEcgRecordVersion id:" + eCGRecord.getClientDataId() + " setH5Version:" + h5Version);
                eCGRecord.setAppVersion(h5Version);
            } else {
                f2b.o(this.TAG, "updateEcgRecordVersion record originId:" + eCGRecord.getClientDataId() + ",record version:" + eCGRecord.getAppVersion());
            }
        }
    }

    public final void k(String dataId, Function1<? super Boolean, Unit> handleResult) {
        DataDeleteOption dataDeleteOption = new DataDeleteOption();
        dataDeleteOption.setSsoid(hnh.l().t("user_ssoid"));
        dataDeleteOption.setDataTable(1012);
        dataDeleteOption.setClientDataId(dataId);
        SportHealthDataAPI.getInstance().deleteSportHealthData(dataDeleteOption).subscribe(new b(handleResult));
    }

    public final IECGService m() {
        return (IECGService) this.ecgService.getValue();
    }

    public final JsonObject n() {
        JsonObject jsonObject = new JsonObject();
        hnh hnhVarM = hnh.m("ecg_setting_table");
        jsonObject.addProperty("highWarnHeartRate", Integer.valueOf(hnhVarM.p("highWarnHeartRate", 100)));
        jsonObject.addProperty("lowWarnHeartRate", Integer.valueOf(hnhVarM.p("lowWarnHeartRate", 50)));
        jsonObject.addProperty("testModeOpen", Boolean.valueOf(hnhVarM.h("testModeOpen", false)));
        jsonObject.addProperty("lowFreqSwitch", Boolean.valueOf(hnhVarM.h("lowFreqSwitch", false)));
        jsonObject.addProperty("powerFreq50hz", Boolean.valueOf(hnhVarM.h("powerFreq50hz", false)));
        jsonObject.addProperty("powerFreq60hz", Boolean.valueOf(hnhVarM.h("powerFreq60hz", false)));
        jsonObject.addProperty("measureDuration", Integer.valueOf(hnhVarM.p("measureDuration", 0)));
        return jsonObject;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final JsonElement p(@Nullable JsonObject paramJsonObject, @NotNull final Function4<? super Boolean, ? super JsonElement, ? super String, ? super String, Unit> handleOnAppCallBack) {
        Intrinsics.checkNotNullParameter(handleOnAppCallBack, "handleOnAppCallBack");
        if (paramJsonObject == null) {
            f2b.o(this.TAG, "handleEcgParams param jsonObject == null");
            return null;
        }
        JsonObject asJsonObject = paramJsonObject.get("data").getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        String asString = asJsonObject.get(zzfjs.zzaD).getAsString();
        f2b.o(this.TAG, "handleEcgParams ecgOperation data:" + asJsonObject);
        if (asString != null) {
            switch (asString.hashCode()) {
                case -2124649816:
                    if (asString.equals("deleteEcgData")) {
                        f2b.o(this.TAG, "deleteEcgData has invoke");
                        final String asString2 = paramJsonObject.get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        String asString3 = asJsonObject.get("ecgItemId").getAsString();
                        if (TextUtils.isEmpty(asString3)) {
                            handleOnAppCallBack.invoke(Boolean.FALSE, null, asString2, "ecgItemId == null");
                        }
                        EcgInterfaceForH5 ecgInterfaceForH5 = new EcgInterfaceForH5();
                        Intrinsics.checkNotNull(asString3);
                        ecgInterfaceForH5.k(asString3, new Function1() { // from class: com.oplus.aiunit.vision.xq6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EcgInterfaceForH5.s(handleOnAppCallBack, asString2, ((Boolean) obj).booleanValue());
                            }
                        });
                        return null;
                    }
                    break;
                case -2029644529:
                    if (asString.equals("saveEcgSettings")) {
                        f2b.o(this.TAG, "saveEcgSettings has invoke");
                        try {
                            new EcgInterfaceForH5().C(asJsonObject.get("highWarnHeartRate").getAsInt(), asJsonObject.get("lowWarnHeartRate").getAsInt(), asJsonObject.get("testModeOpen").getAsBoolean(), asJsonObject.get("lowFreqSwitch").getAsBoolean(), asJsonObject.get("powerFreq50hz").getAsBoolean(), asJsonObject.get("powerFreq60hz").getAsBoolean(), asJsonObject.get("measureDuration").getAsInt());
                        } catch (Exception e2) {
                            f2b.g(this.TAG, "saveEcgSettings invoke error:" + e2.getMessage());
                        }
                        return null;
                    }
                    break;
                case -1570083054:
                    if (asString.equals("queryAllEcgRecords")) {
                        f2b.o(this.TAG, "queryAllEcgRecords has invoke");
                        final String asString4 = paramJsonObject.get("type").getAsString();
                        A(new Function3() { // from class: com.oplus.aiunit.vision.vq6
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EcgInterfaceForH5.q(handleOnAppCallBack, asString4, (JsonElement) obj, ((Boolean) obj2).booleanValue(), (String) obj3);
                            }
                        }, asJsonObject.get("h5Version").getAsString());
                        return null;
                    }
                    break;
                case -1353089077:
                    if (asString.equals("queryECGAppDetailAsync")) {
                        final String asString5 = paramJsonObject.get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
                        final JsonObject jsonObject = new JsonObject();
                        new yp6().n(new Function1() { // from class: com.oplus.aiunit.vision.ar6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EcgInterfaceForH5.v(this.i, jsonObject, handleOnAppCallBack, asString5, (EcgActiveStateBean) obj);
                            }
                        });
                        return null;
                    }
                    break;
                case -903162852:
                    if (asString.equals("queryEcgDetailData")) {
                        f2b.o(this.TAG, "queryEcgDetailData has invoke");
                        final String asString6 = paramJsonObject.get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                        String asString7 = asJsonObject.get("ecgItemId").getAsString();
                        if (TextUtils.isEmpty(asString7)) {
                            handleOnAppCallBack.invoke(Boolean.FALSE, null, asString6, "ecgItemId == null");
                        }
                        Function3<? super JsonElement, ? super Boolean, ? super String, Unit> function3 = new Function3() { // from class: com.oplus.aiunit.vision.wq6
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EcgInterfaceForH5.r(handleOnAppCallBack, asString6, (JsonElement) obj, ((Boolean) obj2).booleanValue(), (String) obj3);
                            }
                        };
                        Intrinsics.checkNotNull(asString7);
                        B(function3, asString7);
                        return null;
                    }
                    break;
                case -207692199:
                    if (asString.equals("needShowManual")) {
                        final String asString8 = paramJsonObject.get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString8, "getAsString(...)");
                        new yp6().n(new Function1() { // from class: com.oplus.aiunit.vision.zq6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EcgInterfaceForH5.u(this.i, handleOnAppCallBack, asString8, (EcgActiveStateBean) obj);
                            }
                        });
                        return null;
                    }
                    break;
                case 291329430:
                    if (asString.equals("getEcgSettings")) {
                        return new EcgInterfaceForH5().n();
                    }
                    break;
                case 2095908077:
                    if (asString.equals("getActivateCountry")) {
                        final String asString9 = paramJsonObject.get("type").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString9, "getAsString(...)");
                        new yp6().n(new Function1() { // from class: com.oplus.aiunit.vision.yq6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EcgInterfaceForH5.t(this.i, handleOnAppCallBack, asString9, (EcgActiveStateBean) obj);
                            }
                        });
                        return null;
                    }
                    break;
            }
        }
        f2b.g(this.TAG, "no match method!");
        return null;
    }

    public final void w(@Nullable List<? extends ECGRecord> ecgRecords) {
        f2b.o(this.TAG, "==== insertFreshDataWithH5Ver ecgRecord size:" + (ecgRecords != null ? ecgRecords.size() : 0) + "====");
        if ((ecgRecords != null ? ecgRecords.size() : 0) == 0) {
            f2b.o(this.TAG, "insertFreshDataWithH5Ver ecgRecord size == 0, do nothing!");
            return;
        }
        if (ecgRecords != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : ecgRecords) {
                String deviceUniqueId = ((ECGRecord) obj).getDeviceUniqueId();
                Object arrayList = linkedHashMap.get(deviceUniqueId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(deviceUniqueId, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                f2b.o(this.TAG, "insertFreshDataWithH5Ver value size:" + ((List) entry.getValue()).size());
                DataInsertOption dataInsertOption = new DataInsertOption();
                dataInsertOption.setDataTable(1012);
                dataInsertOption.setDatas((List) entry.getValue());
                SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).h0(mqh.d()).subscribe(new c());
            }
        }
    }

    public final EcgStatData x(ECGRecord ecgRecord) {
        String clientDataId = ecgRecord.getClientDataId();
        Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        return new EcgStatData(clientDataId, ecgRecord.getAvgHeartRate(), ecgRecord.getStartTimestamp(), ecgRecord.getEcgAppVersion(), ecgRecord.getAppVersion(), ecgRecord.getEcgResultId(), m().x1(ecgRecord), ecgRecord.getSymptoms());
    }

    public final JsonElement y(List<? extends Entry> explainData) {
        try {
            JsonArray asJsonArray = new Gson().toJsonTree(explainData, new TypeToken<List<? extends Entry>>() { // from class: com.heytap.health.browser.executors.EcgInterfaceForH5$putEntriesToArray$1
            }.getType()).getAsJsonArray();
            Intrinsics.checkNotNull(asJsonArray);
            return asJsonArray;
        } catch (Exception e2) {
            f2b.g(this.TAG, "putEntriesToArray parse error:" + e2.getMessage());
            return new JsonPrimitive("");
        }
    }

    @NotNull
    public final EcgDetail z(@NotNull ECGRecord ecgRecord, @NotNull List<? extends Entry> explainData) {
        Intrinsics.checkNotNullParameter(ecgRecord, "ecgRecord");
        Intrinsics.checkNotNullParameter(explainData, "explainData");
        f2b.c(this.TAG, "putValueToEcgDetail ecgRecord:" + ecgRecord);
        String clientDataId = ecgRecord.getClientDataId();
        Intrinsics.checkNotNullExpressionValue(clientDataId, "getClientDataId(...)");
        String deviceUniqueId = ecgRecord.getDeviceUniqueId();
        Long lValueOf = Long.valueOf(ecgRecord.getStartTimestamp());
        Long lValueOf2 = Long.valueOf(ecgRecord.getTimestamp());
        int hand = ecgRecord.getHand();
        Long lValueOf3 = Long.valueOf(ecgRecord.getEcgStartTimestamp());
        int version = ecgRecord.getVersion();
        int avgHeartRate = ecgRecord.getAvgHeartRate();
        Integer numValueOf = Integer.valueOf(ecgRecord.getExpertState());
        String reportId = ecgRecord.getReportId();
        String serviceApplyId = ecgRecord.getServiceApplyId();
        JsonElement jsonElementD = D(ecgRecord.getPersonState());
        Integer numValueOf2 = Integer.valueOf(ecgRecord.getDeviceVersion());
        int syncStatus = ecgRecord.getSyncStatus();
        String ecgAppVersion = ecgRecord.getEcgAppVersion();
        String str = ecgAppVersion == null ? "" : ecgAppVersion;
        String appVersion = ecgRecord.getAppVersion();
        String str2 = appVersion == null ? "" : appVersion;
        String ecgResultId = ecgRecord.getEcgResultId();
        String str3 = ecgResultId == null ? "" : ecgResultId;
        JsonElement jsonElementD2 = D(ecgRecord.getUserInfo());
        String ecgResultName = ecgRecord.getEcgResultName();
        String str4 = ecgResultName == null ? "" : ecgResultName;
        String symptoms = ecgRecord.getSymptoms();
        EcgDetail ecgDetail = new EcgDetail(clientDataId, deviceUniqueId, lValueOf, lValueOf2, hand, lValueOf3, version, avgHeartRate, numValueOf, reportId, serviceApplyId, jsonElementD, numValueOf2, syncStatus, str, str2, str3, jsonElementD2, str4, symptoms == null ? "" : symptoms, y(explainData));
        f2b.c(this.TAG, "putValueToEcgDetail after ecgDetail:" + ecgDetail);
        return ecgDetail;
    }
}
