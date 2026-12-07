package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0013¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\"\"\u0004\b1\u00102R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010/\u001a\u0004\b3\u0010\"\"\u0004\b)\u00102R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b.\u0010\"\"\u0004\b5\u00102R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010/\u001a\u0004\b6\u0010\"\"\u0004\b7\u00102R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b4\u0010:\"\u0004\b;\u0010<R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00109\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b@\u0010B\"\u0004\bC\u0010DR0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010B\"\u0004\bI\u0010DR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00107\u001a\u0004\bJ\u0010$\"\u0004\bK\u0010LR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bG\u0010O\"\u0004\bP\u0010QR*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010N\u001a\u0004\b=\u0010O\"\u0004\bR\u0010QR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010N\u001a\u0004\b(\u0010O\"\u0004\bT\u0010QR*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010N\u001a\u0004\bM\u0010O\"\u0004\bV\u0010QR*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010N\u001a\u0004\b8\u0010O\"\u0004\bX\u0010QR*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010N\u001a\u0004\bU\u0010O\"\u0004\bY\u0010QR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010N\u001a\u0004\bW\u0010O\"\u0004\bZ\u0010QR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bS\u0010O\"\u0004\b9\u0010Q¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/vmn;", "", "", "duration", "", "dataId", "userName", DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "time", "", "distance", RecordCombinedLineChart.KEY_SPEED, "Lkotlin/Pair;", "", TtmlNode.LEFT, "middle", TtmlNode.RIGHT, "", "sportMode", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "paceLine", "Lcom/google/android/gms/maps/model/LatLng;", "latlngs", "altitudeLine", "speedLine", "heartLine", "stepLine", "strideLine", "", "startFlags", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FFLkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "e", "()J", "w", "(J)V", "b", "Ljava/lang/String;", "c", "u", "(Ljava/lang/String;)V", "r", "d", "t", "q", "I", "f", UserInfo.SEX_FEMALE, "()F", "v", "(F)V", "g", "getSpeed", "D", CmcdData.STREAMING_FORMAT_HLS, "Lkotlin/Pair;", "()Lkotlin/Pair;", "z", "(Lkotlin/Pair;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "j", "k", "C", CmcdData.OBJECT_TYPE_MANIFEST, "setSportMode", "(I)V", CmcdData.STREAM_TYPE_LIVE, "Ljava/util/List;", "()Ljava/util/List;", "B", "(Ljava/util/List;)V", "y", "n", CmcdData.STREAMING_FORMAT_SS, "o", ExifInterface.LONGITUDE_EAST, TtmlNode.TAG_P, "x", "G", "H", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class vmn {

    /* renamed from: a, reason: from kotlin metadata */
    public long duration;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String dataId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String userName;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String avatar;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public String time;

    /* renamed from: f, reason: from kotlin metadata */
    public float distance;

    /* renamed from: g, reason: from kotlin metadata */
    public float speed;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Pair<String, ? extends CharSequence> left;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Pair<String, ? extends CharSequence> middle;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Pair<String, ? extends CharSequence> right;

    /* renamed from: k, reason: from kotlin metadata */
    public int sportMode;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> paceLine;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public List<LatLng> latlngs;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> altitudeLine;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> speedLine;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> heartLine;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> stepLine;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public List<? extends TimeStampedData> strideLine;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public List<Boolean> startFlags;

    public vmn() {
        this(0L, null, null, null, null, 0.0f, 0.0f, null, null, null, 0, null, null, null, null, null, null, null, null, 524287, null);
    }

    public final void A(@Nullable Pair<String, ? extends CharSequence> pair) {
        this.middle = pair;
    }

    public final void B(@Nullable List<? extends TimeStampedData> list) {
        this.paceLine = list;
    }

    public final void C(@Nullable Pair<String, ? extends CharSequence> pair) {
        this.right = pair;
    }

    public final void D(float f) {
        this.speed = f;
    }

    public final void E(@Nullable List<? extends TimeStampedData> list) {
        this.speedLine = list;
    }

    public final void F(@NotNull List<Boolean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.startFlags = list;
    }

    public final void G(@Nullable List<? extends TimeStampedData> list) {
        this.stepLine = list;
    }

    public final void H(@Nullable List<? extends TimeStampedData> list) {
        this.strideLine = list;
    }

    public final void I(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.time = str;
    }

    public final void J(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    @Nullable
    public final List<TimeStampedData> a() {
        return this.altitudeLine;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDataId() {
        return this.dataId;
    }

    /* renamed from: d, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    /* renamed from: e, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof vmn)) {
            return false;
        }
        vmn vmnVar = (vmn) other;
        return this.duration == vmnVar.duration && Intrinsics.areEqual(this.dataId, vmnVar.dataId) && Intrinsics.areEqual(this.userName, vmnVar.userName) && Intrinsics.areEqual(this.avatar, vmnVar.avatar) && Intrinsics.areEqual(this.time, vmnVar.time) && Float.compare(this.distance, vmnVar.distance) == 0 && Float.compare(this.speed, vmnVar.speed) == 0 && Intrinsics.areEqual(this.left, vmnVar.left) && Intrinsics.areEqual(this.middle, vmnVar.middle) && Intrinsics.areEqual(this.right, vmnVar.right) && this.sportMode == vmnVar.sportMode && Intrinsics.areEqual(this.paceLine, vmnVar.paceLine) && Intrinsics.areEqual(this.latlngs, vmnVar.latlngs) && Intrinsics.areEqual(this.altitudeLine, vmnVar.altitudeLine) && Intrinsics.areEqual(this.speedLine, vmnVar.speedLine) && Intrinsics.areEqual(this.heartLine, vmnVar.heartLine) && Intrinsics.areEqual(this.stepLine, vmnVar.stepLine) && Intrinsics.areEqual(this.strideLine, vmnVar.strideLine) && Intrinsics.areEqual(this.startFlags, vmnVar.startFlags);
    }

    @Nullable
    public final List<TimeStampedData> f() {
        return this.heartLine;
    }

    @Nullable
    public final List<LatLng> g() {
        return this.latlngs;
    }

    @Nullable
    public final Pair<String, CharSequence> h() {
        return this.left;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.duration) * 31) + this.dataId.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.time.hashCode()) * 31) + Float.hashCode(this.distance)) * 31) + Float.hashCode(this.speed)) * 31;
        Pair<String, ? extends CharSequence> pair = this.left;
        int iHashCode2 = (iHashCode + (pair == null ? 0 : pair.hashCode())) * 31;
        Pair<String, ? extends CharSequence> pair2 = this.middle;
        int iHashCode3 = (iHashCode2 + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        Pair<String, ? extends CharSequence> pair3 = this.right;
        int iHashCode4 = (((iHashCode3 + (pair3 == null ? 0 : pair3.hashCode())) * 31) + Integer.hashCode(this.sportMode)) * 31;
        List<? extends TimeStampedData> list = this.paceLine;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<LatLng> list2 = this.latlngs;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<? extends TimeStampedData> list3 = this.altitudeLine;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<? extends TimeStampedData> list4 = this.speedLine;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<? extends TimeStampedData> list5 = this.heartLine;
        int iHashCode9 = (iHashCode8 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<? extends TimeStampedData> list6 = this.stepLine;
        int iHashCode10 = (iHashCode9 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<? extends TimeStampedData> list7 = this.strideLine;
        return ((iHashCode10 + (list7 != null ? list7.hashCode() : 0)) * 31) + this.startFlags.hashCode();
    }

    @Nullable
    public final Pair<String, CharSequence> i() {
        return this.middle;
    }

    @Nullable
    public final List<TimeStampedData> j() {
        return this.paceLine;
    }

    @Nullable
    public final Pair<String, CharSequence> k() {
        return this.right;
    }

    @Nullable
    public final List<TimeStampedData> l() {
        return this.speedLine;
    }

    /* renamed from: m, reason: from getter */
    public final int getSportMode() {
        return this.sportMode;
    }

    @NotNull
    public final List<Boolean> n() {
        return this.startFlags;
    }

    @Nullable
    public final List<TimeStampedData> o() {
        return this.stepLine;
    }

    @Nullable
    public final List<TimeStampedData> p() {
        return this.strideLine;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    public final void s(@Nullable List<? extends TimeStampedData> list) {
        this.altitudeLine = list;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatar = str;
    }

    @NotNull
    public String toString() {
        String str = this.dataId;
        float f = this.distance;
        List<LatLng> list = this.latlngs;
        return "TrackAniData(dataId='" + str + "', distance=" + f + ", latlngs.size='" + (list != null ? Integer.valueOf(list.size()) : null) + "' durationStr='" + this.left + "', avePaceStr='" + this.middle + "', caloriesStr='" + this.right + "', sportMode=" + this.sportMode + ")";
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataId = str;
    }

    public final void v(float f) {
        this.distance = f;
    }

    public final void w(long j) {
        this.duration = j;
    }

    public final void x(@Nullable List<? extends TimeStampedData> list) {
        this.heartLine = list;
    }

    public final void y(@Nullable List<LatLng> list) {
        this.latlngs = list;
    }

    public final void z(@Nullable Pair<String, ? extends CharSequence> pair) {
        this.left = pair;
    }

    public vmn(long j, @NotNull String dataId, @NotNull String userName, @NotNull String avatar, @NotNull String time, float f, float f2, @Nullable Pair<String, ? extends CharSequence> pair, @Nullable Pair<String, ? extends CharSequence> pair2, @Nullable Pair<String, ? extends CharSequence> pair3, int i, @Nullable List<? extends TimeStampedData> list, @Nullable List<LatLng> list2, @Nullable List<? extends TimeStampedData> list3, @Nullable List<? extends TimeStampedData> list4, @Nullable List<? extends TimeStampedData> list5, @Nullable List<? extends TimeStampedData> list6, @Nullable List<? extends TimeStampedData> list7, @NotNull List<Boolean> startFlags) {
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(startFlags, "startFlags");
        this.duration = j;
        this.dataId = dataId;
        this.userName = userName;
        this.avatar = avatar;
        this.time = time;
        this.distance = f;
        this.speed = f2;
        this.left = pair;
        this.middle = pair2;
        this.right = pair3;
        this.sportMode = i;
        this.paceLine = list;
        this.latlngs = list2;
        this.altitudeLine = list3;
        this.speedLine = list4;
        this.heartLine = list5;
        this.stepLine = list6;
        this.strideLine = list7;
        this.startFlags = startFlags;
    }

    public /* synthetic */ vmn(long j, String str, String str2, String str3, String str4, float f, float f2, Pair pair, Pair pair2, Pair pair3, int i, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) == 0 ? str4 : "", (i2 & 32) != 0 ? 0.0f : f, (i2 & 64) == 0 ? f2 : 0.0f, (i2 & 128) != 0 ? null : pair, (i2 & 256) != 0 ? null : pair2, (i2 & 512) != 0 ? null : pair3, (i2 & 1024) != 0 ? 0 : i, (i2 & 2048) != 0 ? null : list, (i2 & 4096) != 0 ? null : list2, (i2 & 8192) != 0 ? null : list3, (i2 & 16384) != 0 ? null : list4, (32768 & i2) != 0 ? null : list5, (i2 & 65536) != 0 ? null : list6, (i2 & 131072) != 0 ? null : list7, (i2 & 262144) != 0 ? CollectionsKt.emptyList() : list8);
    }
}
