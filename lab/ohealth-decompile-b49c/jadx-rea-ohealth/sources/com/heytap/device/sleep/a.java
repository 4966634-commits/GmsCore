package com.heytap.device.sleep;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeRepository;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u000e\u0010%R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b#\u0010%R\"\u0010.\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00104\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00100\u001a\u0004\b\u0014\u00101\"\u0004\b2\u00103R\u0016\u00105\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)¨\u00066"}, d2 = {"Lcom/heytap/device/sleep/a;", "", "<init>", "()V", "", "g", "n", CmcdData.STREAM_TYPE_LIVE, "j", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "k", "f", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcom/heytap/databaseengine/model/SleepModelSettings;", "b", "Lcom/heytap/databaseengine/model/SleepModelSettings;", "c", "()Lcom/heytap/databaseengine/model/SleepModelSettings;", "setSleepModeSetting", "(Lcom/heytap/databaseengine/model/SleepModelSettings;)V", "sleepModeSetting", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", "e", "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;", "setUserRestSetting", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRestSetting;)V", "userRestSetting", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;", "d", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;", "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRemind;", "bedTimeRemind", "stayUpRemind", "", "Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "setCloseMusic", "(Z)V", "isCloseMusic", "", "I", "()I", "setSleepGoal", "(I)V", "sleepGoal", "needInitFromDB", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepSettingWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepSettingWrapper.kt\ncom/heytap/device/sleep/SleepSettingWrapper\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,91:1\n29#2,3:92\n*S KotlinDebug\n*F\n+ 1 SleepSettingWrapper.kt\ncom/heytap/device/sleep/SleepSettingWrapper\n*L\n43#1:92,3\n*E\n"})
/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SleepModeSetting";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public SleepModelSettings sleepModeSetting = new SleepModelSettings();

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SleepSettingBean.SleepRestSetting userRestSetting;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SleepSettingBean.SleepRemind bedTimeRemind;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final SleepSettingBean.SleepRemind stayUpRemind;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isCloseMusic;

    /* renamed from: g, reason: from kotlin metadata */
    public int sleepGoal;

    /* renamed from: h, reason: from kotlin metadata */
    public volatile boolean needInitFromDB;

    public a() {
        SleepSettingBean.SleepRemind sleepRemind = new SleepSettingBean.SleepRemind();
        this.bedTimeRemind = sleepRemind;
        SleepSettingBean.SleepRemind sleepRemind2 = new SleepSettingBean.SleepRemind();
        this.stayUpRemind = sleepRemind2;
        this.needInitFromDB = true;
        sleepRemind.setRemindSwitch(-1);
        sleepRemind.setRemindTime(-1);
        sleepRemind2.setRemindSwitch(-1);
        sleepRemind2.setRemindTime(-1);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SleepSettingBean.SleepRemind getBedTimeRemind() {
        return this.bedTimeRemind;
    }

    /* renamed from: b, reason: from getter */
    public final int getSleepGoal() {
        return this.sleepGoal;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SleepModelSettings getSleepModeSetting() {
        return this.sleepModeSetting;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final SleepSettingBean.SleepRemind getStayUpRemind() {
        return this.stayUpRemind;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final SleepSettingBean.SleepRestSetting getUserRestSetting() {
        return this.userRestSetting;
    }

    public final void f() {
        f2b.o(this.TAG, "Start init all sleep setting");
        long jCurrentTimeMillis = System.currentTimeMillis();
        l();
        n();
        i();
        m();
        j();
        k();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        f2b.o(this.TAG, "Init all sleep setting cost=" + jCurrentTimeMillis2);
    }

    public final void g() {
        if (this.needInitFromDB) {
            this.needInitFromDB = false;
            f();
        }
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsCloseMusic() {
        return this.isCloseMusic;
    }

    public final void i() {
        SleepSettingBean.SleepRemind sleepRemind = this.bedTimeRemind;
        SleepModeRepository.Companion companion = SleepModeRepository.INSTANCE;
        sleepRemind.setRemindTime(companion.c());
        this.bedTimeRemind.setRemindSwitch(companion.b());
    }

    public final void j() {
        this.isCloseMusic = SleepModeRepository.INSTANCE.d();
    }

    public final void k() {
        this.sleepGoal = SleepModeRepository.INSTANCE.g();
    }

    public final void l() {
        f2b.o(this.TAG, "Load sleep mode from db");
        this.sleepModeSetting = SleepModeRepository.INSTANCE.h();
    }

    public final void m() {
        SleepSettingBean.SleepRemind sleepRemind = this.stayUpRemind;
        SleepModeRepository.Companion companion = SleepModeRepository.INSTANCE;
        sleepRemind.setRemindTime(companion.k());
        this.stayUpRemind.setRemindSwitch(companion.j());
    }

    public final void n() {
        f2b.o(this.TAG, "Load user rest from db");
        this.userRestSetting = SleepModeRepository.INSTANCE.l();
    }
}
