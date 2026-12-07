package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0#¢\u0006\u0004\b$\u0010%J\u0096\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\t2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b0\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u0010)R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010+R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010/\u001a\u0004\b>\u0010)R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u00104R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010/\u001a\u0004\b;\u0010)R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010/\u001a\u0004\b9\u0010)R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\bC\u0010)R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010/\u001a\u0004\b5\u0010)R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010/\u001a\u0004\bD\u0010)R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u00102\u001a\u0004\bE\u00104R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010/\u001a\u0004\bF\u0010)R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\bG\u0010)R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bH\u00104R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u00102\u001a\u0004\bB\u00104R\u0017\u0010\u0017\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b?\u0010+R\u0017\u0010\u0018\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bG\u0010<\u001a\u0004\bI\u0010+R\u0017\u0010\u0019\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bF\u0010<\u001a\u0004\b7\u0010+R\u0017\u0010\u001a\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bJ\u0010<\u001a\u0004\bA\u0010+R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b0\u0010K\u001a\u0004\bL\u0010%R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b8\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010/\u001a\u0004\bJ\u0010)¨\u0006P"}, d2 = {"Lcom/oplus/aiunit/vision/u9k;", "", "", "sportName", "", "showSportInfo", "showBestRecord", "submodeDesc", "mainValue", "", "mainValueTextSizeSp", "mainUnit", "showArrow", "endTime", ServiceNodeBundleKeys.DEVICE_NAME, "nickname", DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "volumeDesc", "showSkiField", "skiFieldName", "skiFieldIcon", "showSpeedTips", "fatMode", "fatBurning", "totalCal", "avgFatBurningRate", "fatBurningEfficiency", "", "Lcom/oplus/aiunit/vision/eqk;", "summaryList", "Landroidx/compose/ui/unit/TextUnit;", "summeryDataFontSize", "sourceStr", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZIIIILjava/util/List;JLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "g", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZZIIIILjava/util/List;JLjava/lang/String;)Lcom/oplus/aiunit/vision/u9k;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "w", "b", "Z", CmcdData.STREAMING_FORMAT_SS, "()Z", "c", TtmlNode.TAG_P, "d", "x", "e", CmcdData.STREAM_TYPE_LIVE, "f", "I", CmcdData.OBJECT_TYPE_MANIFEST, "k", CmcdData.STREAMING_FORMAT_HLS, "o", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "n", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "q", "u", "t", "r", "z", "v", "Ljava/util/List;", "y", "J", "getSummeryDataFontSize-XSAIIZE", "()J", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.u9k, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SportHeadCardMainDataState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showSportInfo;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean showBestRecord;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String submodeDesc;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mainValue;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int mainValueTextSizeSp;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mainUnit;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean showArrow;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endTime;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceName;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nickname;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String avatar;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String volumeDesc;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean showSkiField;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String skiFieldName;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String skiFieldIcon;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final boolean showSpeedTips;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final boolean fatMode;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final int fatBurning;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final int totalCal;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final int avgFatBurningRate;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final int fatBurningEfficiency;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SportSummaryBean> summaryList;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final long summeryDataFontSize;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    @Nullable
    public final String sourceStr;

    public /* synthetic */ SportHeadCardMainDataState(String str, boolean z, boolean z2, String str2, String str3, int i, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, boolean z4, String str10, String str11, boolean z5, boolean z6, int i2, int i3, int i4, int i5, List list, long j, String str12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, z2, str2, str3, i, str4, z3, str5, str6, str7, str8, str9, z4, str10, str11, z5, z6, i2, i3, i4, i5, list, j, str12);
    }

    public static /* synthetic */ SportHeadCardMainDataState b(SportHeadCardMainDataState sportHeadCardMainDataState, String str, boolean z, boolean z2, String str2, String str3, int i, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, boolean z4, String str10, String str11, boolean z5, boolean z6, int i2, int i3, int i4, int i5, List list, long j, String str12, int i6, Object obj) {
        String str13;
        long j2;
        String str14 = (i6 & 1) != 0 ? sportHeadCardMainDataState.sportName : str;
        boolean z7 = (i6 & 2) != 0 ? sportHeadCardMainDataState.showSportInfo : z;
        boolean z8 = (i6 & 4) != 0 ? sportHeadCardMainDataState.showBestRecord : z2;
        String str15 = (i6 & 8) != 0 ? sportHeadCardMainDataState.submodeDesc : str2;
        String str16 = (i6 & 16) != 0 ? sportHeadCardMainDataState.mainValue : str3;
        int i7 = (i6 & 32) != 0 ? sportHeadCardMainDataState.mainValueTextSizeSp : i;
        String str17 = (i6 & 64) != 0 ? sportHeadCardMainDataState.mainUnit : str4;
        boolean z9 = (i6 & 128) != 0 ? sportHeadCardMainDataState.showArrow : z3;
        String str18 = (i6 & 256) != 0 ? sportHeadCardMainDataState.endTime : str5;
        String str19 = (i6 & 512) != 0 ? sportHeadCardMainDataState.deviceName : str6;
        String str20 = (i6 & 1024) != 0 ? sportHeadCardMainDataState.nickname : str7;
        String str21 = (i6 & 2048) != 0 ? sportHeadCardMainDataState.avatar : str8;
        String str22 = (i6 & 4096) != 0 ? sportHeadCardMainDataState.volumeDesc : str9;
        boolean z10 = (i6 & 8192) != 0 ? sportHeadCardMainDataState.showSkiField : z4;
        String str23 = str14;
        String str24 = (i6 & 16384) != 0 ? sportHeadCardMainDataState.skiFieldName : str10;
        String str25 = (i6 & 32768) != 0 ? sportHeadCardMainDataState.skiFieldIcon : str11;
        boolean z11 = (i6 & 65536) != 0 ? sportHeadCardMainDataState.showSpeedTips : z5;
        boolean z12 = (i6 & 131072) != 0 ? sportHeadCardMainDataState.fatMode : z6;
        int i8 = (i6 & 262144) != 0 ? sportHeadCardMainDataState.fatBurning : i2;
        int i9 = (i6 & 524288) != 0 ? sportHeadCardMainDataState.totalCal : i3;
        int i10 = (i6 & 1048576) != 0 ? sportHeadCardMainDataState.avgFatBurningRate : i4;
        int i11 = (i6 & 2097152) != 0 ? sportHeadCardMainDataState.fatBurningEfficiency : i5;
        List list2 = (i6 & 4194304) != 0 ? sportHeadCardMainDataState.summaryList : list;
        String str26 = str24;
        long j3 = (i6 & 8388608) != 0 ? sportHeadCardMainDataState.summeryDataFontSize : j;
        if ((i6 & 16777216) != 0) {
            j2 = j3;
            str13 = sportHeadCardMainDataState.sourceStr;
        } else {
            str13 = str12;
            j2 = j3;
        }
        return sportHeadCardMainDataState.a(str23, z7, z8, str15, str16, i7, str17, z9, str18, str19, str20, str21, str22, z10, str26, str25, z11, z12, i8, i9, i10, i11, list2, j2, str13);
    }

    @Nullable
    /* renamed from: A, reason: from getter */
    public final String getVolumeDesc() {
        return this.volumeDesc;
    }

    @NotNull
    public final SportHeadCardMainDataState a(@NotNull String sportName, boolean showSportInfo, boolean showBestRecord, @Nullable String submodeDesc, @NotNull String mainValue, int mainValueTextSizeSp, @NotNull String mainUnit, boolean showArrow, @NotNull String endTime, @NotNull String deviceName, @NotNull String nickname, @NotNull String avatar, @Nullable String volumeDesc, boolean showSkiField, @NotNull String skiFieldName, @NotNull String skiFieldIcon, boolean showSpeedTips, boolean fatMode, int fatBurning, int totalCal, int avgFatBurningRate, int fatBurningEfficiency, @NotNull List<SportSummaryBean> summaryList, long summeryDataFontSize, @Nullable String sourceStr) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(mainValue, "mainValue");
        Intrinsics.checkNotNullParameter(mainUnit, "mainUnit");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(skiFieldName, "skiFieldName");
        Intrinsics.checkNotNullParameter(skiFieldIcon, "skiFieldIcon");
        Intrinsics.checkNotNullParameter(summaryList, "summaryList");
        return new SportHeadCardMainDataState(sportName, showSportInfo, showBestRecord, submodeDesc, mainValue, mainValueTextSizeSp, mainUnit, showArrow, endTime, deviceName, nickname, avatar, volumeDesc, showSkiField, skiFieldName, skiFieldIcon, showSpeedTips, fatMode, fatBurning, totalCal, avgFatBurningRate, fatBurningEfficiency, summaryList, summeryDataFontSize, sourceStr, null);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* renamed from: d, reason: from getter */
    public final int getAvgFatBurningRate() {
        return this.avgFatBurningRate;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportHeadCardMainDataState)) {
            return false;
        }
        SportHeadCardMainDataState sportHeadCardMainDataState = (SportHeadCardMainDataState) other;
        return Intrinsics.areEqual(this.sportName, sportHeadCardMainDataState.sportName) && this.showSportInfo == sportHeadCardMainDataState.showSportInfo && this.showBestRecord == sportHeadCardMainDataState.showBestRecord && Intrinsics.areEqual(this.submodeDesc, sportHeadCardMainDataState.submodeDesc) && Intrinsics.areEqual(this.mainValue, sportHeadCardMainDataState.mainValue) && this.mainValueTextSizeSp == sportHeadCardMainDataState.mainValueTextSizeSp && Intrinsics.areEqual(this.mainUnit, sportHeadCardMainDataState.mainUnit) && this.showArrow == sportHeadCardMainDataState.showArrow && Intrinsics.areEqual(this.endTime, sportHeadCardMainDataState.endTime) && Intrinsics.areEqual(this.deviceName, sportHeadCardMainDataState.deviceName) && Intrinsics.areEqual(this.nickname, sportHeadCardMainDataState.nickname) && Intrinsics.areEqual(this.avatar, sportHeadCardMainDataState.avatar) && Intrinsics.areEqual(this.volumeDesc, sportHeadCardMainDataState.volumeDesc) && this.showSkiField == sportHeadCardMainDataState.showSkiField && Intrinsics.areEqual(this.skiFieldName, sportHeadCardMainDataState.skiFieldName) && Intrinsics.areEqual(this.skiFieldIcon, sportHeadCardMainDataState.skiFieldIcon) && this.showSpeedTips == sportHeadCardMainDataState.showSpeedTips && this.fatMode == sportHeadCardMainDataState.fatMode && this.fatBurning == sportHeadCardMainDataState.fatBurning && this.totalCal == sportHeadCardMainDataState.totalCal && this.avgFatBurningRate == sportHeadCardMainDataState.avgFatBurningRate && this.fatBurningEfficiency == sportHeadCardMainDataState.fatBurningEfficiency && Intrinsics.areEqual(this.summaryList, sportHeadCardMainDataState.summaryList) && TextUnit.m4558equalsimpl0(this.summeryDataFontSize, sportHeadCardMainDataState.summeryDataFontSize) && Intrinsics.areEqual(this.sourceStr, sportHeadCardMainDataState.sourceStr);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final List<Integer> g() {
        ArrayList arrayList = new ArrayList();
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{500, 1000, 1500, 2000, 3000, 4500, 6000, 8000});
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(((Number) CollectionsKt.first(listListOf)).intValue() / 2));
        int size = listListOf.size();
        for (int i = 1; i < size; i++) {
            arrayList2.add(Integer.valueOf((((Number) listListOf.get(i)).intValue() + ((Number) listListOf.get(i - 1)).intValue()) / 2));
        }
        List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_1), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_2), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_3), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_4), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_5), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_6), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_7), Integer.valueOf(com.heytap.sports.R$drawable.sports_fat_max_equivalent_foot_8)});
        int iIntValue = this.fatBurning;
        while (iIntValue >= ((Number) CollectionsKt.first((List) arrayList2)).intValue()) {
            if (iIntValue <= ((Number) CollectionsKt.last(listListOf)).intValue()) {
                int size2 = arrayList2.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i2 = size2 - 1;
                        if (iIntValue >= ((Number) arrayList2.get(size2)).intValue()) {
                            arrayList.add(listListOf2.get(size2));
                            break;
                        }
                        if (i2 < 0) {
                            break;
                        }
                        size2 = i2;
                    }
                }
            } else if (iIntValue >= ((Number) CollectionsKt.last(listListOf)).intValue() * 2) {
                int iIntValue2 = iIntValue / ((Number) CollectionsKt.last(listListOf)).intValue();
                if (iIntValue % ((Number) CollectionsKt.last(listListOf)).intValue() >= ((Number) CollectionsKt.last(listListOf)).intValue() / 2) {
                    iIntValue2++;
                }
                while (iIntValue2 > 0) {
                    arrayList.add(CollectionsKt.last(listListOf2));
                    iIntValue2--;
                }
            } else {
                int size3 = arrayList2.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i3 = size3 - 1;
                        if (iIntValue >= ((Number) arrayList2.get(size3)).intValue()) {
                            arrayList.add(listListOf2.get(size3));
                            iIntValue -= ((Number) listListOf.get(size3)).intValue();
                            break;
                        }
                        if (i3 < 0) {
                            break;
                        }
                        size3 = i3;
                    }
                }
            }
            iIntValue = -1;
        }
        CollectionsKt.reverse(arrayList);
        if (arrayList.isEmpty()) {
            arrayList.add(CollectionsKt.first(listListOf2));
        }
        return arrayList;
    }

    /* renamed from: h, reason: from getter */
    public final int getFatBurning() {
        return this.fatBurning;
    }

    public int hashCode() {
        int iHashCode = ((((this.sportName.hashCode() * 31) + Boolean.hashCode(this.showSportInfo)) * 31) + Boolean.hashCode(this.showBestRecord)) * 31;
        String str = this.submodeDesc;
        int iHashCode2 = (((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.mainValue.hashCode()) * 31) + Integer.hashCode(this.mainValueTextSizeSp)) * 31) + this.mainUnit.hashCode()) * 31) + Boolean.hashCode(this.showArrow)) * 31) + this.endTime.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.nickname.hashCode()) * 31) + this.avatar.hashCode()) * 31;
        String str2 = this.volumeDesc;
        int iHashCode3 = (((((((((((((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.showSkiField)) * 31) + this.skiFieldName.hashCode()) * 31) + this.skiFieldIcon.hashCode()) * 31) + Boolean.hashCode(this.showSpeedTips)) * 31) + Boolean.hashCode(this.fatMode)) * 31) + Integer.hashCode(this.fatBurning)) * 31) + Integer.hashCode(this.totalCal)) * 31) + Integer.hashCode(this.avgFatBurningRate)) * 31) + Integer.hashCode(this.fatBurningEfficiency)) * 31) + this.summaryList.hashCode()) * 31) + TextUnit.m4562hashCodeimpl(this.summeryDataFontSize)) * 31;
        String str3 = this.sourceStr;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getFatBurningEfficiency() {
        return this.fatBurningEfficiency;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getFatMode() {
        return this.fatMode;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getMainUnit() {
        return this.mainUnit;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getMainValue() {
        return this.mainValue;
    }

    /* renamed from: m, reason: from getter */
    public final int getMainValueTextSizeSp() {
        return this.mainValueTextSizeSp;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getShowArrow() {
        return this.showArrow;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getShowBestRecord() {
        return this.showBestRecord;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getShowSkiField() {
        return this.showSkiField;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getShowSpeedTips() {
        return this.showSpeedTips;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getShowSportInfo() {
        return this.showSportInfo;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getSkiFieldIcon() {
        return this.skiFieldIcon;
    }

    @NotNull
    public String toString() {
        return "SportHeadCardMainDataState(sportName=" + this.sportName + ", showSportInfo=" + this.showSportInfo + ", showBestRecord=" + this.showBestRecord + ", submodeDesc=" + this.submodeDesc + ", mainValue=" + this.mainValue + ", mainValueTextSizeSp=" + this.mainValueTextSizeSp + ", mainUnit=" + this.mainUnit + ", showArrow=" + this.showArrow + ", endTime=" + this.endTime + ", deviceName=" + this.deviceName + ", nickname=" + this.nickname + ", avatar=" + this.avatar + ", volumeDesc=" + this.volumeDesc + ", showSkiField=" + this.showSkiField + ", skiFieldName=" + this.skiFieldName + ", skiFieldIcon=" + this.skiFieldIcon + ", showSpeedTips=" + this.showSpeedTips + ", fatMode=" + this.fatMode + ", fatBurning=" + this.fatBurning + ", totalCal=" + this.totalCal + ", avgFatBurningRate=" + this.avgFatBurningRate + ", fatBurningEfficiency=" + this.fatBurningEfficiency + ", summaryList=" + this.summaryList + ", summeryDataFontSize=" + TextUnit.m4568toStringimpl(this.summeryDataFontSize) + ", sourceStr=" + this.sourceStr + ")";
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getSkiFieldName() {
        return this.skiFieldName;
    }

    @Nullable
    /* renamed from: v, reason: from getter */
    public final String getSourceStr() {
        return this.sourceStr;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final String getSportName() {
        return this.sportName;
    }

    @Nullable
    /* renamed from: x, reason: from getter */
    public final String getSubmodeDesc() {
        return this.submodeDesc;
    }

    @NotNull
    public final List<SportSummaryBean> y() {
        return this.summaryList;
    }

    /* renamed from: z, reason: from getter */
    public final int getTotalCal() {
        return this.totalCal;
    }

    public SportHeadCardMainDataState(String sportName, boolean z, boolean z2, String str, String mainValue, int i, String mainUnit, boolean z3, String endTime, String deviceName, String nickname, String avatar, String str2, boolean z4, String skiFieldName, String skiFieldIcon, boolean z5, boolean z6, int i2, int i3, int i4, int i5, List<SportSummaryBean> summaryList, long j, String str3) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(mainValue, "mainValue");
        Intrinsics.checkNotNullParameter(mainUnit, "mainUnit");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(skiFieldName, "skiFieldName");
        Intrinsics.checkNotNullParameter(skiFieldIcon, "skiFieldIcon");
        Intrinsics.checkNotNullParameter(summaryList, "summaryList");
        this.sportName = sportName;
        this.showSportInfo = z;
        this.showBestRecord = z2;
        this.submodeDesc = str;
        this.mainValue = mainValue;
        this.mainValueTextSizeSp = i;
        this.mainUnit = mainUnit;
        this.showArrow = z3;
        this.endTime = endTime;
        this.deviceName = deviceName;
        this.nickname = nickname;
        this.avatar = avatar;
        this.volumeDesc = str2;
        this.showSkiField = z4;
        this.skiFieldName = skiFieldName;
        this.skiFieldIcon = skiFieldIcon;
        this.showSpeedTips = z5;
        this.fatMode = z6;
        this.fatBurning = i2;
        this.totalCal = i3;
        this.avgFatBurningRate = i4;
        this.fatBurningEfficiency = i5;
        this.summaryList = summaryList;
        this.summeryDataFontSize = j;
        this.sourceStr = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SportHeadCardMainDataState(String str, boolean z, boolean z2, String str2, String str3, int i, String str4, boolean z3, String str5, String str6, String str7, String str8, String str9, boolean z4, String str10, String str11, boolean z5, boolean z6, int i2, int i3, int i4, int i5, List list, long j, String str12, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        String str13 = (i6 & 1) != 0 ? "" : str;
        boolean z7 = (i6 & 2) != 0 ? false : z;
        boolean z8 = (i6 & 4) != 0 ? false : z2;
        String str14 = (i6 & 8) != 0 ? null : str2;
        String str15 = (i6 & 16) != 0 ? "" : str3;
        int i7 = (i6 & 32) != 0 ? 48 : i;
        String str16 = (i6 & 64) != 0 ? "" : str4;
        boolean z9 = (i6 & 128) != 0 ? false : z3;
        String str17 = (i6 & 256) != 0 ? "" : str5;
        String str18 = (i6 & 512) != 0 ? "" : str6;
        String str19 = (i6 & 1024) != 0 ? "" : str7;
        String str20 = (i6 & 2048) != 0 ? "" : str8;
        String str21 = (i6 & 4096) != 0 ? null : str9;
        boolean z10 = (i6 & 8192) != 0 ? false : z4;
        String str22 = str13;
        String str23 = (i6 & 16384) != 0 ? "" : str10;
        boolean z11 = z8;
        String str24 = str14;
        String str25 = str15;
        int i8 = i7;
        String str26 = str16;
        boolean z12 = z9;
        String str27 = str17;
        String str28 = str18;
        String str29 = str19;
        String str30 = str20;
        this(str22, z7, z11, str24, str25, i8, str26, z12, str27, str28, str29, str30, str21, z10, str23, (i6 & 32768) == 0 ? str11 : "", (i6 & 65536) != 0 ? false : z5, (i6 & 131072) != 0 ? false : z6, (i6 & 262144) != 0 ? 0 : i2, (i6 & 524288) != 0 ? 0 : i3, (i6 & 1048576) != 0 ? 0 : i4, (i6 & 2097152) != 0 ? 0 : i5, (i6 & 4194304) != 0 ? CollectionsKt.emptyList() : list, (i6 & 8388608) != 0 ? TextUnitKt.getSp(24) : j, (i6 & 16777216) != 0 ? null : str12, null);
    }
}
