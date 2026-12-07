package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b5\b\u0086\b\u0018\u0000 U2\u00020\u0001:\u0001$BÙ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b$\u0010\u001c\"\u0004\b,\u0010-R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010+\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010-R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010-R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010+\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010-R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010-R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010+\u001a\u0004\b;\u0010\u001c\"\u0004\b<\u0010-R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010-R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010+\u001a\u0004\bA\u0010\u001c\"\u0004\bB\u0010-R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010+\u001a\u0004\bD\u0010\u001c\"\u0004\bE\u0010-R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010+\u001a\u0004\b*\u0010\u001c\"\u0004\bG\u0010-R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b.\u0010\u001c\"\u0004\bH\u0010-R\"\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b1\u0010\u001c\"\u0004\bI\u0010-R\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b4\u0010\u001c\"\u0004\bJ\u0010-R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b7\u0010\u001c\"\u0004\bK\u0010-R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b:\u0010\u001c\"\u0004\bL\u0010-R\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010+\u001a\u0004\b=\u0010\u001c\"\u0004\bM\u0010-R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010+\u001a\u0004\b@\u0010\u001c\"\u0004\bN\u0010-R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010+\u001a\u0004\bC\u0010\u001c\"\u0004\bO\u0010-R\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010+\u001a\u0004\bF\u0010\u001c\"\u0004\bQ\u0010-R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010+\u001a\u0004\bS\u0010\u001c\"\u0004\bT\u0010-¨\u0006V"}, d2 = {"Lcom/oplus/aiunit/vision/c84;", "", "", "_id", "", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data11", "data12", "data13", "data14", "data15", "data16", "data17", "data18", "data19", "data20", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "get_id", "()J", "set_id", "(J)V", "b", "Ljava/lang/String;", "setData1", "(Ljava/lang/String;)V", "c", CmcdData.STREAM_TYPE_LIVE, "setData2", "d", CmcdData.OBJECT_TYPE_MANIFEST, "setData3", "e", "n", "setData4", "f", "o", "setData5", "g", TtmlNode.TAG_P, "setData6", CmcdData.STREAMING_FORMAT_HLS, "q", "setData7", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "r", "setData8", "j", CmcdData.STREAMING_FORMAT_SS, "setData9", "k", "setData10", "setData11", "setData12", "setData13", "setData14", "setData15", "setData16", "setData17", "setData18", "t", "setData19", "u", "getData20", "setData20", "v", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* renamed from: com.oplus.aiunit.vision.c84, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class CoreEntity {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long _id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public String data1;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public String data2;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String data3;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public String data4;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public String data5;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public String data6;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public String data7;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public String data8;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public String data9;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public String data10;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public String data11;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public String data12;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public String data13;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public String data14;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public String data15;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public String data16;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public String data17;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public String data18;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public String data19;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public String data20;

    public CoreEntity() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getData1() {
        return this.data1;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getData10() {
        return this.data10;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getData11() {
        return this.data11;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getData12() {
        return this.data12;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getData13() {
        return this.data13;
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
    /* renamed from: f, reason: from getter */
    public final String getData14() {
        return this.data14;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getData15() {
        return this.data15;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getData16() {
        return this.data16;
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

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getData17() {
        return this.data17;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getData18() {
        return this.data18;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getData19() {
        return this.data19;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getData2() {
        return this.data2;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getData3() {
        return this.data3;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getData4() {
        return this.data4;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getData5() {
        return this.data5;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getData6() {
        return this.data6;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String getData7() {
        return this.data7;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getData8() {
        return this.data8;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getData9() {
        return this.data9;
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
