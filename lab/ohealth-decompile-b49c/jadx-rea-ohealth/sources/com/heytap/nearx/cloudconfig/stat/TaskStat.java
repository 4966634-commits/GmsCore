package com.heytap.nearx.cloudconfig.stat;

import android.content.Context;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.oplus.aiunit.vision.eq9;
import com.oplus.aiunit.vision.o17;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b7\b\u0086\b\u0018\u0000 Y2\u00020\u0001:\u00011B©\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0016\b\u0002\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010+R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u0010+R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u00105\u001a\u0004\b9\u0010+R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010:\u001a\u0004\b;\u0010-R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010:\u001a\u0004\b<\u0010-R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u00105\u001a\u0004\bC\u0010+R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010:\u001a\u0004\b7\u0010-\"\u0004\b?\u0010ER#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b4\u0010PR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR%\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X¨\u0006Z"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "", "", "report", "", "productId", "packageName", "configId", "", "configType", "version", "netType", "", "timeStamp", "clientVersion", "taskStep", "", "condition", "Lcom/oplus/aiunit/vision/o17;", "exceptionHandler", "", "errorMessage", "Lcom/oplus/aiunit/vision/eq9;", "stateListener", "Lkotlin/Function1;", "", "logAction", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;JLjava/lang/String;ILjava/util/Map;Lcom/oplus/aiunit/vision/o17;Ljava/util/List;Lcom/oplus/aiunit/vision/eq9;Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;)Ljava/util/Map;", "d", "()Z", "", "e", "(Ljava/lang/Throwable;)V", "step", "obj", "f", "(ILjava/lang/Object;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getReport", "b", "Ljava/lang/String;", "getProductId", "c", "getPackageName", "getConfigId", "I", "getConfigType", "getVersion", "g", "getNetType", CmcdData.STREAMING_FORMAT_HLS, "J", "getTimeStamp", "()J", "getClientVersion", "j", "(I)V", "k", "Ljava/util/Map;", "getCondition", "()Ljava/util/Map;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/o17;", "getExceptionHandler", "()Lcom/oplus/aiunit/vision/o17;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "()Ljava/util/List;", "n", "Lcom/oplus/aiunit/vision/eq9;", "getStateListener", "()Lcom/oplus/aiunit/vision/eq9;", "o", "Lkotlin/jvm/functions/Function1;", "getLogAction", "()Lkotlin/jvm/functions/Function1;", "q", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final /* data */ class TaskStat {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean report;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String productId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packageName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String configId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int configType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int version;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String netType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final long timeStamp;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String clientVersion;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public int taskStep;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> condition;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final o17 exceptionHandler;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> errorMessage;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final eq9 stateListener;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function1<String, Unit> logAction;

    /* renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy p = LazyKt.lazy(new Function0<SecureRandom>() { // from class: com.heytap.nearx.cloudconfig.stat.TaskStat$Companion$sampleRandom$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SecureRandom invoke() {
            return new SecureRandom();
        }
    });

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/stat/TaskStat$a;", "", "<init>", "()V", "", "sampleRatio", "", "productId", "configId", "configType", "version", "packageName", "", "condition", "Lcom/oplus/aiunit/vision/o17;", "exceptionHandler", "Lcom/oplus/aiunit/vision/eq9;", "stateListener", "Lkotlin/Function1;", "", "logAction", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "b", "(ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/util/Map;Lcom/oplus/aiunit/vision/o17;Lcom/oplus/aiunit/vision/eq9;Lkotlin/jvm/functions/Function1;)Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "Ljava/security/SecureRandom;", "sampleRandom$delegate", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/security/SecureRandom;", "sampleRandom", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.stat.TaskStat$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public final SecureRandom a() {
            return (SecureRandom) TaskStat.p.getValue();
        }

        @NotNull
        public final TaskStat b(int sampleRatio, @NotNull String productId, @NotNull String configId, int configType, int version, @NotNull String packageName, @NotNull Map<String, String> condition, @NotNull o17 exceptionHandler, @NotNull eq9 stateListener, @Nullable Function1<? super String, Unit> logAction) {
            Intrinsics.checkParameterIsNotNull(productId, "productId");
            Intrinsics.checkParameterIsNotNull(configId, "configId");
            Intrinsics.checkParameterIsNotNull(packageName, "packageName");
            Intrinsics.checkParameterIsNotNull(condition, "condition");
            Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
            Intrinsics.checkParameterIsNotNull(stateListener, "stateListener");
            return new TaskStat(a().nextInt(100) + 1 <= sampleRatio, productId, packageName, configId, configType, version, "", System.currentTimeMillis(), "2.4.2.9", 0, condition, exceptionHandler, new CopyOnWriteArrayList(), stateListener, logAction);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskStat(boolean z, @NotNull String productId, @NotNull String packageName, @NotNull String configId, int i, int i2, @NotNull String netType, long j, @NotNull String clientVersion, int i3, @NotNull Map<String, String> condition, @NotNull o17 exceptionHandler, @NotNull List<String> errorMessage, @NotNull eq9 stateListener, @Nullable Function1<? super String, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Intrinsics.checkParameterIsNotNull(packageName, "packageName");
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(netType, "netType");
        Intrinsics.checkParameterIsNotNull(clientVersion, "clientVersion");
        Intrinsics.checkParameterIsNotNull(condition, "condition");
        Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
        Intrinsics.checkParameterIsNotNull(errorMessage, "errorMessage");
        Intrinsics.checkParameterIsNotNull(stateListener, "stateListener");
        this.report = z;
        this.productId = productId;
        this.packageName = packageName;
        this.configId = configId;
        this.configType = i;
        this.version = i2;
        this.netType = netType;
        this.timeStamp = j;
        this.clientVersion = clientVersion;
        this.taskStep = i3;
        this.condition = condition;
        this.exceptionHandler = exceptionHandler;
        this.errorMessage = errorMessage;
        this.stateListener = stateListener;
        this.logAction = function1;
    }

    public static /* synthetic */ void g(TaskStat taskStat, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            obj = null;
        }
        taskStat.f(i, obj);
    }

    @NotNull
    public final List<String> b() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final int getTaskStep() {
        return this.taskStep;
    }

    public final boolean d() {
        return this.taskStep >= 4;
    }

    public final void e(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        String message = e.getMessage();
        if (message == null) {
            message = e.toString();
        }
        this.errorMessage.add(message);
        Function1<String, Unit> function1 = this.logAction;
        if (function1 != null) {
            function1.invoke(String.valueOf(e));
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaskStat)) {
            return false;
        }
        TaskStat taskStat = (TaskStat) other;
        return this.report == taskStat.report && Intrinsics.areEqual(this.productId, taskStat.productId) && Intrinsics.areEqual(this.packageName, taskStat.packageName) && Intrinsics.areEqual(this.configId, taskStat.configId) && this.configType == taskStat.configType && this.version == taskStat.version && Intrinsics.areEqual(this.netType, taskStat.netType) && this.timeStamp == taskStat.timeStamp && Intrinsics.areEqual(this.clientVersion, taskStat.clientVersion) && this.taskStep == taskStat.taskStep && Intrinsics.areEqual(this.condition, taskStat.condition) && Intrinsics.areEqual(this.exceptionHandler, taskStat.exceptionHandler) && Intrinsics.areEqual(this.errorMessage, taskStat.errorMessage) && Intrinsics.areEqual(this.stateListener, taskStat.stateListener) && Intrinsics.areEqual(this.logAction, taskStat.logAction);
    }

    public final void f(int step, @Nullable Object obj) {
        String string;
        this.taskStep = step;
        if (step < 4) {
            this.stateListener.a(this.configType, this.configId, step);
            return;
        }
        eq9 eq9Var = this.stateListener;
        int i = this.configType;
        String str = this.configId;
        int i2 = this.version;
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        eq9Var.h(i, str, i2, string);
    }

    public final void h(int i) {
        this.taskStep = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    public int hashCode() {
        boolean z = this.report;
        ?? r02 = z;
        if (z) {
            r02 = 1;
        }
        int i = r02 * 31;
        String str = this.productId;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.packageName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.configId;
        int iHashCode3 = (((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.configType)) * 31) + Integer.hashCode(this.version)) * 31;
        String str4 = this.netType;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.timeStamp)) * 31;
        String str5 = this.clientVersion;
        int iHashCode5 = (((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.taskStep)) * 31;
        Map<String, String> map = this.condition;
        int iHashCode6 = (iHashCode5 + (map != null ? map.hashCode() : 0)) * 31;
        o17 o17Var = this.exceptionHandler;
        int iHashCode7 = (iHashCode6 + (o17Var != null ? o17Var.hashCode() : 0)) * 31;
        List<String> list = this.errorMessage;
        int iHashCode8 = (iHashCode7 + (list != null ? list.hashCode() : 0)) * 31;
        eq9 eq9Var = this.stateListener;
        int iHashCode9 = (iHashCode8 + (eq9Var != null ? eq9Var.hashCode() : 0)) * 31;
        Function1<String, Unit> function1 = this.logAction;
        return iHashCode9 + (function1 != null ? function1.hashCode() : 0);
    }

    @Nullable
    public final Map<String, String> i(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!this.report) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put(DBTableConstants.DisturbSleep.PACKAGE_NAME, this.packageName);
        concurrentHashMap.put("productId", this.productId);
        concurrentHashMap.put("configId", this.configId);
        concurrentHashMap.put("configType", String.valueOf(this.configType));
        concurrentHashMap.put("configVersion", String.valueOf(this.version));
        concurrentHashMap.put("net_type", this.taskStep <= 0 ? DeviceInfo.INSTANCE.b(context) : this.netType);
        concurrentHashMap.put("time_stamp", String.valueOf(this.timeStamp));
        concurrentHashMap.put("client_version", this.clientVersion);
        concurrentHashMap.put("cost_time", String.valueOf(System.currentTimeMillis() - this.timeStamp));
        concurrentHashMap.put("step", String.valueOf(this.taskStep));
        concurrentHashMap.put("is_success", String.valueOf(this.taskStep >= 4));
        concurrentHashMap.put("error_message", CollectionsKt.joinToString$default(this.errorMessage, ";", null, null, 0, null, null, 62, null));
        concurrentHashMap.putAll(this.condition);
        return concurrentHashMap;
    }

    @NotNull
    public String toString() {
        return "TaskStat(report=" + this.report + ", productId=" + this.productId + ", packageName=" + this.packageName + ", configId=" + this.configId + ", configType=" + this.configType + ", version=" + this.version + ", netType=" + this.netType + ", timeStamp=" + this.timeStamp + ", clientVersion=" + this.clientVersion + ", taskStep=" + this.taskStep + ", condition=" + this.condition + ", exceptionHandler=" + this.exceptionHandler + ", errorMessage=" + this.errorMessage + ", stateListener=" + this.stateListener + ", logAction=" + this.logAction + ")";
    }
}
