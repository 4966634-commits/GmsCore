package com.heytap.health.devicepair.manager;

import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.renderer.SmartXAxisRenderer;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.c6e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0003\u000f/0B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u001fR\"\u0010'\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001c\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u001fR\"\u0010+\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b!\u0010\n\"\u0004\b)\u0010*R\"\u0010.\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010(\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010*¨\u00061"}, d2 = {"Lcom/heytap/health/devicepair/manager/ResultData;", "", "", "code", "Lcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;", "pairExpandBean", "<init>", "(ILcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;)V", "", "b", "()Z", "c", "()I", "changeCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "I", "Lcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;", "f", "()Lcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;", "Ljava/lang/String;", "getSsoid", "j", "(Ljava/lang/String;)V", "ssoid", "d", "getAccountName", "setAccountName", AcOpenGetTokenExecutor.ACCOUNT_NAME_KEY, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "number", "Z", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "needPause", "g", "k", "systemIsCon", "PairFailType", "PairExpandBean", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class ResultData {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public int code;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PairExpandBean pairExpandBean;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String accountName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String number;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean needPause;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean systemIsCon;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Keep
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicepair/manager/ResultData$PairFailType;", "", "<init>", "(Ljava/lang/String;I)V", "BT_CONNECT_FAIL", "PB", "CLOUND", "NORMAL", "OTHER", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PairFailType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PairFailType[] $VALUES;
        public static final PairFailType BT_CONNECT_FAIL = new PairFailType("BT_CONNECT_FAIL", 0);
        public static final PairFailType PB = new PairFailType("PB", 1);
        public static final PairFailType CLOUND = new PairFailType("CLOUND", 2);
        public static final PairFailType NORMAL = new PairFailType("NORMAL", 3);
        public static final PairFailType OTHER = new PairFailType("OTHER", 4);

        private static final /* synthetic */ PairFailType[] $values() {
            return new PairFailType[]{BT_CONNECT_FAIL, PB, CLOUND, NORMAL, OTHER};
        }

        static {
            PairFailType[] pairFailTypeArr$values = $values();
            $VALUES = pairFailTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(pairFailTypeArr$values);
        }

        private PairFailType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<PairFailType> getEntries() {
            return $ENTRIES;
        }

        public static PairFailType valueOf(String str) {
            return (PairFailType) Enum.valueOf(PairFailType.class, str);
        }

        public static PairFailType[] values() {
            return (PairFailType[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/devicepair/manager/ResultData$a;", "", "<init>", "()V", "", "code", "Lcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;", "pairExpandBean", "Lcom/heytap/health/devicepair/manager/ResultData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;)Lcom/heytap/health/devicepair/manager/ResultData;", "", NotificationCompat.CATEGORY_MESSAGE, "c", "(ILjava/lang/String;)Lcom/heytap/health/devicepair/manager/ResultData;", "NORMAL_CODE", "I", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.devicepair.manager.ResultData$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ResultData b(Companion companion, int i, PairExpandBean pairExpandBean, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                pairExpandBean = new PairExpandBean(PairFailType.OTHER, "");
            }
            return companion.a(i, pairExpandBean);
        }

        public static /* synthetic */ ResultData d(Companion companion, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                str = "";
            }
            return companion.c(i, str);
        }

        @NotNull
        public final ResultData a(int code, @NotNull PairExpandBean pairExpandBean) {
            Intrinsics.checkNotNullParameter(pairExpandBean, "pairExpandBean");
            c6e c6eVar = c6e.a;
            return new ResultData(c6eVar.e(code, c6eVar.b()), pairExpandBean, null);
        }

        @NotNull
        public final ResultData c(int code, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            c6e c6eVar = c6e.a;
            return new ResultData(c6eVar.e(code, c6eVar.c()), new PairExpandBean(PairFailType.NORMAL, msg), null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ ResultData(int i, PairExpandBean pairExpandBean, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, pairExpandBean);
    }

    public final void a(int changeCode) {
        c6e c6eVar = c6e.a;
        this.code = c6eVar.e(changeCode, c6eVar.d(this.code));
    }

    public final boolean b() {
        c6e c6eVar = c6e.a;
        return c6eVar.d(this.code) == c6eVar.c();
    }

    public final int c() {
        return c6e.a.a(this.code);
    }

    /* renamed from: d, reason: from getter */
    public final boolean getNeedPause() {
        return this.needPause;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResultData)) {
            return false;
        }
        ResultData resultData = (ResultData) other;
        return this.code == resultData.code && Intrinsics.areEqual(this.pairExpandBean, resultData.pairExpandBean);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PairExpandBean getPairExpandBean() {
        return this.pairExpandBean;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSystemIsCon() {
        return this.systemIsCon;
    }

    public final void h(boolean z) {
        this.needPause = z;
    }

    public int hashCode() {
        return (Integer.hashCode(this.code) * 31) + this.pairExpandBean.hashCode();
    }

    public final void i(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.number = str;
    }

    public final void j(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ssoid = str;
    }

    public final void k(boolean z) {
        this.systemIsCon = z;
    }

    @NotNull
    public String toString() {
        return "ResultData(code=" + c() + ", pairExpandBean='" + this.pairExpandBean + "', needPause='" + this.needPause + "')";
    }

    public ResultData(int i, PairExpandBean pairExpandBean) {
        this.code = i;
        this.pairExpandBean = pairExpandBean;
        this.ssoid = "";
        this.accountName = "";
        this.number = "";
    }

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/devicepair/manager/ResultData$PairExpandBean;", "", "type", "Lcom/heytap/health/devicepair/manager/ResultData$PairFailType;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Lcom/heytap/health/devicepair/manager/ResultData$PairFailType;Ljava/lang/String;)V", "getType", "()Lcom/heytap/health/devicepair/manager/ResultData$PairFailType;", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "toString", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairExpandBean {

        @NotNull
        private String msg;

        /* renamed from: type, reason: from kotlin metadata and from toString */
        @NotNull
        private final PairFailType PairExpandBean_type;

        public PairExpandBean(@NotNull PairFailType type, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.PairExpandBean_type = type;
            this.msg = msg;
        }

        public static /* synthetic */ PairExpandBean copy$default(PairExpandBean pairExpandBean, PairFailType pairFailType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                pairFailType = pairExpandBean.PairExpandBean_type;
            }
            if ((i & 2) != 0) {
                str = pairExpandBean.msg;
            }
            return pairExpandBean.copy(pairFailType, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final PairFailType getPairExpandBean_type() {
            return this.PairExpandBean_type;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final PairExpandBean copy(@NotNull PairFailType type, @NotNull String msg) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new PairExpandBean(type, msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairExpandBean)) {
                return false;
            }
            PairExpandBean pairExpandBean = (PairExpandBean) other;
            return this.PairExpandBean_type == pairExpandBean.PairExpandBean_type && Intrinsics.areEqual(this.msg, pairExpandBean.msg);
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final PairFailType getType() {
            return this.PairExpandBean_type;
        }

        public int hashCode() {
            return (this.PairExpandBean_type.hashCode() * 31) + this.msg.hashCode();
        }

        public final void setMsg(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.msg = str;
        }

        @NotNull
        public String toString() {
            return "PairExpandBean_type=" + this.PairExpandBean_type + "&PairExpandBean_msg=" + this.msg + SmartXAxisRenderer.STR;
        }

        public /* synthetic */ PairExpandBean(PairFailType pairFailType, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(pairFailType, (i & 2) != 0 ? "" : str);
        }
    }
}
