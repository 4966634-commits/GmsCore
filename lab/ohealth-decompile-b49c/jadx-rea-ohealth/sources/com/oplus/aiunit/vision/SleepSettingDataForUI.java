package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b&\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\rR\"\u0010\u001c\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\rR\"\u0010 \u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\rR\"\u0010#\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR\"\u0010%\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\t\u001a\u0004\b\b\u0010\u000b\"\u0004\b$\u0010\rR\"\u0010(\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b'\u0010\rR\"\u0010.\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR\"\u00105\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\t\u001a\u0004\b&\u0010\u000b\"\u0004\b4\u0010\rR\"\u00108\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0017\u001a\u0004\b3\u0010+\"\u0004\b7\u0010-R\"\u0010;\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\t\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b:\u0010\rR\"\u0010=\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\u001d\u0010+\"\u0004\b<\u0010-R\"\u0010@\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b>\u0010\u000b\"\u0004\b?\u0010\rR\"\u0010C\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\t\u001a\u0004\bA\u0010\u000b\"\u0004\bB\u0010\rR\"\u0010E\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\t\u001a\u0004\b6\u0010\u000b\"\u0004\bD\u0010\rR\"\u0010H\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0017\u001a\u0004\b9\u0010+\"\u0004\bG\u0010-R\"\u0010J\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\t\u001a\u0004\bF\u0010\u000b\"\u0004\bI\u0010\rR\"\u0010L\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\t\u001a\u0004\b/\u0010\u000b\"\u0004\bK\u0010\rR\"\u0010M\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\t\u001a\u0004\bM\u0010\u000b\"\u0004\bN\u0010\r¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/qbj;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", TtmlNode.TAG_P, "()Z", "G", "(Z)V", "isShowAutoRecognize", "b", "c", "x", "autoRecognizeSwitchEnable", "d", "y", "autoRecognizeUIEnable", "r", "I", "isShowOpenBedtimeMode", "e", "g", "B", "bedtimeModeStateEnable", "f", CmcdData.STREAMING_FORMAT_HLS, "C", "bedtimeModeUIEnable", "o", UserInfo.SEX_FEMALE, "isShowAccordRest", "v", "accordRestEnable", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "w", "accordRestUIEnable", "", "j", "()I", ExifInterface.LONGITUDE_EAST, "(I)V", "restCount", "k", "q", "H", "isShowLinkagePhoneZenMode", CmcdData.STREAM_TYPE_LIVE, "D", "linkagePhoneZenMode", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_OTHER, "sleepGoal", "n", "z", "bedRemindEnable", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "bedRemindTime", "t", "L", "isShowStayUp", "u", "M", "isShowStayUpRemindTime", "P", "stayUpRemindEnable", CmcdData.STREAMING_FORMAT_SS, "Q", "stayUpRemindTime", "K", "isShowSleepCloseMusic", "N", "sleepCloseMusicEnable", "isShowSilenceNotification", "J", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qbj, reason: from toString */
/* loaded from: classes11.dex */
public final class SleepSettingDataForUI {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public boolean isSupportAutoRecognize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean autoRecognizeEnable;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isShowOpenBedtimeMode;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean bedtimeModeStateEnable;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isShowAccordRest;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public boolean accRestEnable;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public int restCount;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public boolean linkagePhoneZenMode;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public int sleepRemindTime;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isShowStayUp;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean isShowStayUpRemindTime;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean stayUpRemindEnable;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public boolean sleepCloseMusicEnable;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean autoRecognizeUIEnable = true;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean bedtimeModeUIEnable = true;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean accordRestUIEnable = true;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isShowLinkagePhoneZenMode = true;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public int sleepGoal = 8;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public boolean sleepRemindEnable = true;

    /* renamed from: s, reason: from kotlin metadata */
    public int stayUpRemindTime = 30;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isShowSleepCloseMusic = true;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean isShowSilenceNotification = true;

    public final void A(int i) {
        this.sleepRemindTime = i;
    }

    public final void B(boolean z) {
        this.bedtimeModeStateEnable = z;
    }

    public final void C(boolean z) {
        this.bedtimeModeUIEnable = z;
    }

    public final void D(boolean z) {
        this.linkagePhoneZenMode = z;
    }

    public final void E(int i) {
        this.restCount = i;
    }

    public final void F(boolean z) {
        this.isShowAccordRest = z;
    }

    public final void G(boolean z) {
        this.isSupportAutoRecognize = z;
    }

    public final void H(boolean z) {
        this.isShowLinkagePhoneZenMode = z;
    }

    public final void I(boolean z) {
        this.isShowOpenBedtimeMode = z;
    }

    public final void J(boolean z) {
        this.isShowSilenceNotification = z;
    }

    public final void K(boolean z) {
        this.isShowSleepCloseMusic = z;
    }

    public final void L(boolean z) {
        this.isShowStayUp = z;
    }

    public final void M(boolean z) {
        this.isShowStayUpRemindTime = z;
    }

    public final void N(boolean z) {
        this.sleepCloseMusicEnable = z;
    }

    public final void O(int i) {
        this.sleepGoal = i;
    }

    public final void P(boolean z) {
        this.stayUpRemindEnable = z;
    }

    public final void Q(int i) {
        this.stayUpRemindTime = i;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAccRestEnable() {
        return this.accRestEnable;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAccordRestUIEnable() {
        return this.accordRestUIEnable;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getAutoRecognizeEnable() {
        return this.autoRecognizeEnable;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getAutoRecognizeUIEnable() {
        return this.autoRecognizeUIEnable;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSleepRemindEnable() {
        return this.sleepRemindEnable;
    }

    /* renamed from: f, reason: from getter */
    public final int getSleepRemindTime() {
        return this.sleepRemindTime;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getBedtimeModeStateEnable() {
        return this.bedtimeModeStateEnable;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getBedtimeModeUIEnable() {
        return this.bedtimeModeUIEnable;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getLinkagePhoneZenMode() {
        return this.linkagePhoneZenMode;
    }

    /* renamed from: j, reason: from getter */
    public final int getRestCount() {
        return this.restCount;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getSleepCloseMusicEnable() {
        return this.sleepCloseMusicEnable;
    }

    /* renamed from: l, reason: from getter */
    public final int getSleepGoal() {
        return this.sleepGoal;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getStayUpRemindEnable() {
        return this.stayUpRemindEnable;
    }

    /* renamed from: n, reason: from getter */
    public final int getStayUpRemindTime() {
        return this.stayUpRemindTime;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsShowAccordRest() {
        return this.isShowAccordRest;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsSupportAutoRecognize() {
        return this.isSupportAutoRecognize;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsShowLinkagePhoneZenMode() {
        return this.isShowLinkagePhoneZenMode;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsShowOpenBedtimeMode() {
        return this.isShowOpenBedtimeMode;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getIsShowSleepCloseMusic() {
        return this.isShowSleepCloseMusic;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsShowStayUp() {
        return this.isShowStayUp;
    }

    @NotNull
    public String toString() {
        return "SleepSettingDataForUI(isSupportAutoRecognize=" + this.isSupportAutoRecognize + ", autoRecognizeEnable=" + this.autoRecognizeEnable + ", accRestEnable=" + this.accRestEnable + ", restCount='" + this.restCount + "', linkagePhoneZenMode=" + this.linkagePhoneZenMode + ", sleepGoal=" + this.sleepGoal + ", sleepRemindEnable=" + this.sleepRemindEnable + ", sleepRemindTime=" + this.sleepRemindTime + ", sleepCloseMusicEnable=" + this.sleepCloseMusicEnable + ")";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsShowStayUpRemindTime() {
        return this.isShowStayUpRemindTime;
    }

    public final void v(boolean z) {
        this.accRestEnable = z;
    }

    public final void w(boolean z) {
        this.accordRestUIEnable = z;
    }

    public final void x(boolean z) {
        this.autoRecognizeEnable = z;
    }

    public final void y(boolean z) {
        this.autoRecognizeUIEnable = z;
    }

    public final void z(boolean z) {
        this.sleepRemindEnable = z;
    }
}
