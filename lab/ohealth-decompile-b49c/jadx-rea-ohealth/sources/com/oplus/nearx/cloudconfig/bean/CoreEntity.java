package com.oplus.nearx.cloudconfig.bean;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b0\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b3\b\u0087\b\u0018\u0000 j2\u00020\u0001:\u0001kBÙ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010\u001eJ\u0010\u0010$\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001eJ\u0010\u0010%\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u001eJ\u0010\u0010(\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010\u001eJ\u0010\u0010,\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b,\u0010\u001eJ\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010\u001eJ\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00100\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ\u0010\u00101\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b1\u0010\u001eJâ\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b:\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010?R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010\u001e\"\u0004\bB\u0010CR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010@\u001a\u0004\bD\u0010\u001e\"\u0004\bE\u0010CR\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010@\u001a\u0004\bF\u0010\u001e\"\u0004\bG\u0010CR\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010@\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010CR\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010@\u001a\u0004\bJ\u0010\u001e\"\u0004\bK\u0010CR\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010@\u001a\u0004\bL\u0010\u001e\"\u0004\bM\u0010CR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010@\u001a\u0004\bN\u0010\u001e\"\u0004\bO\u0010CR\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010@\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u0010CR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010@\u001a\u0004\bR\u0010\u001e\"\u0004\bS\u0010CR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010@\u001a\u0004\bT\u0010\u001e\"\u0004\bU\u0010CR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010@\u001a\u0004\bV\u0010\u001e\"\u0004\bW\u0010CR\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010@\u001a\u0004\bX\u0010\u001e\"\u0004\bY\u0010CR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010@\u001a\u0004\bZ\u0010\u001e\"\u0004\b[\u0010CR\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010@\u001a\u0004\b\\\u0010\u001e\"\u0004\b]\u0010CR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010@\u001a\u0004\b^\u0010\u001e\"\u0004\b_\u0010CR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010@\u001a\u0004\b`\u0010\u001e\"\u0004\ba\u0010CR\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010@\u001a\u0004\bb\u0010\u001e\"\u0004\bc\u0010CR\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010@\u001a\u0004\bd\u0010\u001e\"\u0004\be\u0010CR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010@\u001a\u0004\bf\u0010\u001e\"\u0004\bg\u0010CR\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010@\u001a\u0004\bh\u0010\u001e\"\u0004\bi\u0010C¨\u0006l"}, d2 = {"Lcom/oplus/nearx/cloudconfig/bean/CoreEntity;", "", "", "_id", "", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data11", "data12", "data13", "data14", "data15", "data16", "data17", "data18", "data19", "data20", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/oplus/nearx/cloudconfig/bean/CoreEntity;", "toString", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "J", "get_id", "set_id", "(J)V", "Ljava/lang/String;", "getData1", "setData1", "(Ljava/lang/String;)V", "getData2", "setData2", "getData3", "setData3", "getData4", "setData4", "getData5", "setData5", "getData6", "setData6", "getData7", "setData7", "getData8", "setData8", "getData9", "setData9", "getData10", "setData10", "getData11", "setData11", "getData12", "setData12", "getData13", "setData13", "getData14", "setData14", "getData15", "setData15", "getData16", "setData16", "getData17", "setData17", "getData18", "setData18", "getData19", "setData19", "getData20", "setData20", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final /* data */ class CoreEntity {

    @NotNull
    public static final String TABLE = "hey_config";
    private long _id;

    @NotNull
    private String data1;

    @NotNull
    private String data10;

    @NotNull
    private String data11;

    @NotNull
    private String data12;

    @NotNull
    private String data13;

    @NotNull
    private String data14;

    @NotNull
    private String data15;

    @NotNull
    private String data16;

    @NotNull
    private String data17;

    @NotNull
    private String data18;

    @NotNull
    private String data19;

    @NotNull
    private String data2;

    @NotNull
    private String data20;

    @NotNull
    private String data3;

    @NotNull
    private String data4;

    @NotNull
    private String data5;

    @NotNull
    private String data6;

    @NotNull
    private String data7;

    @NotNull
    private String data8;

    @NotNull
    private String data9;

    public CoreEntity() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public static /* synthetic */ CoreEntity copy$default(CoreEntity coreEntity, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, Object obj) {
        String str21;
        String str22;
        long j2 = (i & 1) != 0 ? coreEntity._id : j;
        String str23 = (i & 2) != 0 ? coreEntity.data1 : str;
        String str24 = (i & 4) != 0 ? coreEntity.data2 : str2;
        String str25 = (i & 8) != 0 ? coreEntity.data3 : str3;
        String str26 = (i & 16) != 0 ? coreEntity.data4 : str4;
        String str27 = (i & 32) != 0 ? coreEntity.data5 : str5;
        String str28 = (i & 64) != 0 ? coreEntity.data6 : str6;
        String str29 = (i & 128) != 0 ? coreEntity.data7 : str7;
        String str30 = (i & 256) != 0 ? coreEntity.data8 : str8;
        String str31 = (i & 512) != 0 ? coreEntity.data9 : str9;
        String str32 = (i & 1024) != 0 ? coreEntity.data10 : str10;
        String str33 = (i & 2048) != 0 ? coreEntity.data11 : str11;
        String str34 = (i & 4096) != 0 ? coreEntity.data12 : str12;
        long j3 = j2;
        String str35 = (i & 8192) != 0 ? coreEntity.data13 : str13;
        String str36 = (i & 16384) != 0 ? coreEntity.data14 : str14;
        String str37 = (i & 32768) != 0 ? coreEntity.data15 : str15;
        String str38 = (i & 65536) != 0 ? coreEntity.data16 : str16;
        String str39 = (i & 131072) != 0 ? coreEntity.data17 : str17;
        String str40 = (i & 262144) != 0 ? coreEntity.data18 : str18;
        String str41 = (i & 524288) != 0 ? coreEntity.data19 : str19;
        if ((i & 1048576) != 0) {
            str22 = str41;
            str21 = coreEntity.data20;
        } else {
            str21 = str20;
            str22 = str41;
        }
        return coreEntity.copy(j3, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str22, str21);
    }

    /* renamed from: component1, reason: from getter */
    public final long get_id() {
        return this._id;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getData9() {
        return this.data9;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getData10() {
        return this.data10;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getData11() {
        return this.data11;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getData12() {
        return this.data12;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getData13() {
        return this.data13;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getData14() {
        return this.data14;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getData15() {
        return this.data15;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final String getData16() {
        return this.data16;
    }

    @NotNull
    /* renamed from: component18, reason: from getter */
    public final String getData17() {
        return this.data17;
    }

    @NotNull
    /* renamed from: component19, reason: from getter */
    public final String getData18() {
        return this.data18;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getData1() {
        return this.data1;
    }

    @NotNull
    /* renamed from: component20, reason: from getter */
    public final String getData19() {
        return this.data19;
    }

    @NotNull
    /* renamed from: component21, reason: from getter */
    public final String getData20() {
        return this.data20;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getData2() {
        return this.data2;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getData3() {
        return this.data3;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getData4() {
        return this.data4;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getData5() {
        return this.data5;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getData6() {
        return this.data6;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getData7() {
        return this.data7;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getData8() {
        return this.data8;
    }

    @NotNull
    public final CoreEntity copy(long _id, @NotNull String data1, @NotNull String data2, @NotNull String data3, @NotNull String data4, @NotNull String data5, @NotNull String data6, @NotNull String data7, @NotNull String data8, @NotNull String data9, @NotNull String data10, @NotNull String data11, @NotNull String data12, @NotNull String data13, @NotNull String data14, @NotNull String data15, @NotNull String data16, @NotNull String data17, @NotNull String data18, @NotNull String data19, @NotNull String data20) {
        Intrinsics.checkParameterIsNotNull(data1, "data1");
        Intrinsics.checkParameterIsNotNull(data2, "data2");
        Intrinsics.checkParameterIsNotNull(data3, "data3");
        Intrinsics.checkParameterIsNotNull(data4, "data4");
        Intrinsics.checkParameterIsNotNull(data5, "data5");
        Intrinsics.checkParameterIsNotNull(data6, "data6");
        Intrinsics.checkParameterIsNotNull(data7, "data7");
        Intrinsics.checkParameterIsNotNull(data8, "data8");
        Intrinsics.checkParameterIsNotNull(data9, "data9");
        Intrinsics.checkParameterIsNotNull(data10, "data10");
        Intrinsics.checkParameterIsNotNull(data11, "data11");
        Intrinsics.checkParameterIsNotNull(data12, "data12");
        Intrinsics.checkParameterIsNotNull(data13, "data13");
        Intrinsics.checkParameterIsNotNull(data14, "data14");
        Intrinsics.checkParameterIsNotNull(data15, "data15");
        Intrinsics.checkParameterIsNotNull(data16, "data16");
        Intrinsics.checkParameterIsNotNull(data17, "data17");
        Intrinsics.checkParameterIsNotNull(data18, "data18");
        Intrinsics.checkParameterIsNotNull(data19, "data19");
        Intrinsics.checkParameterIsNotNull(data20, "data20");
        return new CoreEntity(_id, data1, data2, data3, data4, data5, data6, data7, data8, data9, data10, data11, data12, data13, data14, data15, data16, data17, data18, data19, data20);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoreEntity)) {
            return false;
        }
        CoreEntity coreEntity = (CoreEntity) other;
        return this._id == coreEntity._id && Intrinsics.areEqual(this.data1, coreEntity.data1) && Intrinsics.areEqual(this.data2, coreEntity.data2) && Intrinsics.areEqual(this.data3, coreEntity.data3) && Intrinsics.areEqual(this.data4, coreEntity.data4) && Intrinsics.areEqual(this.data5, coreEntity.data5) && Intrinsics.areEqual(this.data6, coreEntity.data6) && Intrinsics.areEqual(this.data7, coreEntity.data7) && Intrinsics.areEqual(this.data8, coreEntity.data8) && Intrinsics.areEqual(this.data9, coreEntity.data9) && Intrinsics.areEqual(this.data10, coreEntity.data10) && Intrinsics.areEqual(this.data11, coreEntity.data11) && Intrinsics.areEqual(this.data12, coreEntity.data12) && Intrinsics.areEqual(this.data13, coreEntity.data13) && Intrinsics.areEqual(this.data14, coreEntity.data14) && Intrinsics.areEqual(this.data15, coreEntity.data15) && Intrinsics.areEqual(this.data16, coreEntity.data16) && Intrinsics.areEqual(this.data17, coreEntity.data17) && Intrinsics.areEqual(this.data18, coreEntity.data18) && Intrinsics.areEqual(this.data19, coreEntity.data19) && Intrinsics.areEqual(this.data20, coreEntity.data20);
    }

    @NotNull
    public final String getData1() {
        return this.data1;
    }

    @NotNull
    public final String getData10() {
        return this.data10;
    }

    @NotNull
    public final String getData11() {
        return this.data11;
    }

    @NotNull
    public final String getData12() {
        return this.data12;
    }

    @NotNull
    public final String getData13() {
        return this.data13;
    }

    @NotNull
    public final String getData14() {
        return this.data14;
    }

    @NotNull
    public final String getData15() {
        return this.data15;
    }

    @NotNull
    public final String getData16() {
        return this.data16;
    }

    @NotNull
    public final String getData17() {
        return this.data17;
    }

    @NotNull
    public final String getData18() {
        return this.data18;
    }

    @NotNull
    public final String getData19() {
        return this.data19;
    }

    @NotNull
    public final String getData2() {
        return this.data2;
    }

    @NotNull
    public final String getData20() {
        return this.data20;
    }

    @NotNull
    public final String getData3() {
        return this.data3;
    }

    @NotNull
    public final String getData4() {
        return this.data4;
    }

    @NotNull
    public final String getData5() {
        return this.data5;
    }

    @NotNull
    public final String getData6() {
        return this.data6;
    }

    @NotNull
    public final String getData7() {
        return this.data7;
    }

    @NotNull
    public final String getData8() {
        return this.data8;
    }

    @NotNull
    public final String getData9() {
        return this.data9;
    }

    public final long get_id() {
        return this._id;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this._id) * 31;
        String str = this.data1;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.data2;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.data3;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.data4;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.data5;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.data6;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.data7;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.data8;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.data9;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.data10;
        int iHashCode11 = (iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.data11;
        int iHashCode12 = (iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.data12;
        int iHashCode13 = (iHashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.data13;
        int iHashCode14 = (iHashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.data14;
        int iHashCode15 = (iHashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.data15;
        int iHashCode16 = (iHashCode15 + (str15 != null ? str15.hashCode() : 0)) * 31;
        String str16 = this.data16;
        int iHashCode17 = (iHashCode16 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.data17;
        int iHashCode18 = (iHashCode17 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.data18;
        int iHashCode19 = (iHashCode18 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.data19;
        int iHashCode20 = (iHashCode19 + (str19 != null ? str19.hashCode() : 0)) * 31;
        String str20 = this.data20;
        return iHashCode20 + (str20 != null ? str20.hashCode() : 0);
    }

    public final void setData1(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data1 = str;
    }

    public final void setData10(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data10 = str;
    }

    public final void setData11(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data11 = str;
    }

    public final void setData12(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data12 = str;
    }

    public final void setData13(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data13 = str;
    }

    public final void setData14(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data14 = str;
    }

    public final void setData15(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data15 = str;
    }

    public final void setData16(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data16 = str;
    }

    public final void setData17(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data17 = str;
    }

    public final void setData18(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data18 = str;
    }

    public final void setData19(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data19 = str;
    }

    public final void setData2(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data2 = str;
    }

    public final void setData20(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data20 = str;
    }

    public final void setData3(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data3 = str;
    }

    public final void setData4(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data4 = str;
    }

    public final void setData5(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data5 = str;
    }

    public final void setData6(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data6 = str;
    }

    public final void setData7(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data7 = str;
    }

    public final void setData8(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data8 = str;
    }

    public final void setData9(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data9 = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    @NotNull
    public String toString() {
        return "CoreEntity(_id=" + this._id + ", data1=" + this.data1 + ", data2=" + this.data2 + ", data3=" + this.data3 + ", data4=" + this.data4 + ", data5=" + this.data5 + ", data6=" + this.data6 + ", data7=" + this.data7 + ", data8=" + this.data8 + ", data9=" + this.data9 + ", data10=" + this.data10 + ", data11=" + this.data11 + ", data12=" + this.data12 + ", data13=" + this.data13 + ", data14=" + this.data14 + ", data15=" + this.data15 + ", data16=" + this.data16 + ", data17=" + this.data17 + ", data18=" + this.data18 + ", data19=" + this.data19 + ", data20=" + this.data20 + ")";
    }

    public CoreEntity(long j, @NotNull String data1, @NotNull String data2, @NotNull String data3, @NotNull String data4, @NotNull String data5, @NotNull String data6, @NotNull String data7, @NotNull String data8, @NotNull String data9, @NotNull String data10, @NotNull String data11, @NotNull String data12, @NotNull String data13, @NotNull String data14, @NotNull String data15, @NotNull String data16, @NotNull String data17, @NotNull String data18, @NotNull String data19, @NotNull String data20) {
        Intrinsics.checkParameterIsNotNull(data1, "data1");
        Intrinsics.checkParameterIsNotNull(data2, "data2");
        Intrinsics.checkParameterIsNotNull(data3, "data3");
        Intrinsics.checkParameterIsNotNull(data4, "data4");
        Intrinsics.checkParameterIsNotNull(data5, "data5");
        Intrinsics.checkParameterIsNotNull(data6, "data6");
        Intrinsics.checkParameterIsNotNull(data7, "data7");
        Intrinsics.checkParameterIsNotNull(data8, "data8");
        Intrinsics.checkParameterIsNotNull(data9, "data9");
        Intrinsics.checkParameterIsNotNull(data10, "data10");
        Intrinsics.checkParameterIsNotNull(data11, "data11");
        Intrinsics.checkParameterIsNotNull(data12, "data12");
        Intrinsics.checkParameterIsNotNull(data13, "data13");
        Intrinsics.checkParameterIsNotNull(data14, "data14");
        Intrinsics.checkParameterIsNotNull(data15, "data15");
        Intrinsics.checkParameterIsNotNull(data16, "data16");
        Intrinsics.checkParameterIsNotNull(data17, "data17");
        Intrinsics.checkParameterIsNotNull(data18, "data18");
        Intrinsics.checkParameterIsNotNull(data19, "data19");
        Intrinsics.checkParameterIsNotNull(data20, "data20");
        this._id = j;
        this.data1 = data1;
        this.data2 = data2;
        this.data3 = data3;
        this.data4 = data4;
        this.data5 = data5;
        this.data6 = data6;
        this.data7 = data7;
        this.data8 = data8;
        this.data9 = data9;
        this.data10 = data10;
        this.data11 = data11;
        this.data12 = data12;
        this.data13 = data13;
        this.data14 = data14;
        this.data15 = data15;
        this.data16 = data16;
        this.data17 = data17;
        this.data18 = data18;
        this.data19 = data19;
        this.data20 = data20;
    }

    public /* synthetic */ CoreEntity(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? "" : str10, (i & 2048) != 0 ? "" : str11, (i & 4096) != 0 ? "" : str12, (i & 8192) != 0 ? "" : str13, (i & 16384) != 0 ? "" : str14, (i & 32768) != 0 ? "" : str15, (i & 65536) != 0 ? "" : str16, (i & 131072) != 0 ? "" : str17, (i & 262144) != 0 ? "" : str18, (i & 524288) != 0 ? "" : str19, (i & 1048576) != 0 ? "" : str20);
    }
}
