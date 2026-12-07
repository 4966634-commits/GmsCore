package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom.WatchFaceCustomSettingBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoConfigBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoSettingBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\u00020\u00012\u00020\u0002:\u0001HB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\u0016J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0004R\u0016\u0010-\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010,R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010CR\u0018\u0010G\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010F¨\u0006I"}, d2 = {"Lcom/oplus/aiunit/vision/teo;", "Lcom/oplus/aiunit/vision/peo;", "Lcom/oplus/aiunit/vision/hjo;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/base/custom/WatchFaceCustomSettingBean;", "t", "()Ljava/util/List;", "y", "", "progress", "onProgress", "(I)V", "", "e", "onError", "(Ljava/lang/Throwable;)V", "onComplete", "", "getDeviceMac", "()Ljava/lang/String;", "", "u", "()Z", "type", "z", "w", "v", "x", "C", "G", "D", "I", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "mVideoPath", "n", "mUniqueFlag", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoConfigBean;", "o", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/creation/page/video/bean/VideoConfigBean;", "mVideoConfig", TtmlNode.TAG_P, "mTempVideoConfig", "Landroid/graphics/Bitmap;", "q", "Landroid/graphics/Bitmap;", "mDefaultBitmap", "r", "mDeviceMac", "Lcom/oplus/aiunit/vision/u51;", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/u51;", "mCurrentDataManager", "Lcom/oplus/aiunit/vision/veo;", "Lkotlin/Lazy;", ExifInterface.LONGITUDE_EAST, "()Lcom/oplus/aiunit/vision/veo;", "mRepository", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "mDeviceInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class teo extends peo implements hjo {
    public static final int w = 8;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public Bitmap mDefaultBitmap;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public u51 mCurrentDataManager;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo mDeviceInfo;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String mVideoPath = "";

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String mUniqueFlag = "";

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public VideoConfigBean mVideoConfig = new VideoConfigBean();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public VideoConfigBean mTempVideoConfig = new VideoConfigBean();

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String mDeviceMac = "";

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy mRepository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.reo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return teo.F(this.i);
        }
    });

    public static final veo F(teo teoVar) {
        veo veoVarB = veo.INSTANCE.b(teoVar.mDeviceMac);
        veoVarB.e(teoVar);
        return veoVarB;
    }

    public static final void H(teo teoVar) throws Throwable {
        if (!lo4.managerApi.isCurrentConnected()) {
            iin.e(teoVar.i().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        teoVar.E().r(true);
        if (!Intrinsics.areEqual(teoVar.mVideoConfig, teoVar.mTempVideoConfig) || teoVar.E().getCreating() || teoVar.E().getDeleting()) {
            qeo qeoVarJ = teoVar.j();
            if (qeoVarJ != null) {
                qeoVarJ.Q4(1, teoVar.i().getString(com.heytap.health.watch.watchface.R$string.watch_face_online_dial_syncing), 0.0f);
            }
            teoVar.G();
            veo veoVarE = teoVar.E();
            String str = teoVar.mUniqueFlag;
            u51 u51Var = teoVar.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var);
            veoVarE.s(str, u51Var);
            return;
        }
        veo veoVarE2 = teoVar.E();
        u51 u51Var2 = teoVar.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var2);
        veoVarE2.q(u51Var2);
        teoVar.E().r(false);
        qeo qeoVarJ2 = teoVar.j();
        if (qeoVarJ2 != null) {
            qeoVarJ2.i0(true, false);
        }
    }

    public final void C() {
        if (this.mDefaultBitmap == null) {
            qio qioVar = qio.a;
            u51 u51Var = this.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var);
            this.mDefaultBitmap = BitmapFactory.decodeFile(qioVar.e(u51Var, "ow3DefaultVideoStyle0"));
        }
    }

    public final void D() {
        u51 u51Var = this.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var);
        String strM = u51Var.n().M();
        hp7.i(new File(strM));
        hnp.a("VideoCustomPresenter", "delete temp dir: " + strM);
    }

    public final veo E() {
        return (veo) this.mRepository.getValue();
    }

    public final void G() throws Throwable {
        String json = new Gson().toJson(this.mVideoConfig);
        hnp.a("VideoCustomPresenter", "configStr: " + json);
        qio qioVar = qio.a;
        u51 u51Var = this.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var);
        hp7.y(qioVar.i(u51Var), json);
        u51 u51Var2 = this.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var2);
        in1.K(E().getBackBitmap(), qioVar.h(u51Var2));
        u51 u51Var3 = this.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var3);
        String strJ = qioVar.j(u51Var3);
        if (E().getCreating()) {
            u51 u51Var4 = this.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var4);
            new File(qioVar.c(u51Var4)).renameTo(new File(strJ));
        } else {
            File file = new File(strJ);
            if (file.exists()) {
                file.delete();
            }
            if (TextUtils.isEmpty(this.mVideoPath)) {
                u51 u51Var5 = this.mCurrentDataManager;
                Intrinsics.checkNotNull(u51Var5);
                hp7.b(qioVar.k(u51Var5, "ow3DefaultVideoStyle0"), strJ);
            } else {
                hp7.b(this.mVideoPath, strJ);
            }
        }
        hnp.d("VideoCustomPresenter", "tempVideoFilePath: " + strJ + ", length: " + new File(strJ).length());
    }

    public final void I() {
        if (E().j() == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mVideoPath)) {
            qeo qeoVarJ = j();
            if (qeoVarJ != null) {
                qeoVarJ.M(in1.v(E().getBackBitmap(), E().j()));
                return;
            }
            return;
        }
        qeo qeoVarJ2 = j();
        if (qeoVarJ2 != null) {
            qeoVarJ2.M(E().j());
        }
    }

    @Override // com.oplus.aiunit.vision.peo
    @NotNull
    /* renamed from: getDeviceMac, reason: from getter */
    public String getMDeviceMac() {
        return this.mDeviceMac;
    }

    @Override // com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(@Nullable Intent intent) {
        super.k(intent);
        String strH = oea.h(intent, "currentMac");
        if (strH == null) {
            strH = "";
        }
        this.mDeviceMac = strH;
        this.mCurrentDataManager = onp.l().k(this.mDeviceMac);
        this.mDeviceInfo = Proto.DeviceInfo.parseFrom(oea.d(intent, "bundle_device_info"));
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(@Nullable Bundle savedInstanceState) {
    }

    @Override // com.oplus.aiunit.vision.hjo
    public void onComplete() {
        qeo qeoVarJ = j();
        if (qeoVarJ != null) {
            qeoVarJ.i0(true, true);
        }
    }

    @Override // com.oplus.aiunit.vision.hjo
    public void onError(@NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        hnp.b("VideoCustomPresenter", "[onSetCurrent]--> transferring error: " + e.getMessage());
        qeo qeoVarJ = j();
        if (qeoVarJ != null) {
            qeoVarJ.i0(false, true);
        }
    }

    @Override // com.oplus.aiunit.vision.hjo
    public void onProgress(int progress) {
        qeo qeoVarJ = j();
        if (qeoVarJ != null) {
            qeoVarJ.Q4(1, i().getString(com.heytap.health.watch.watchface.R$string.watch_face_online_dial_syncing), progress);
        }
    }

    @Override // com.oplus.aiunit.vision.eg1
    @NotNull
    public List<WatchFaceCustomSettingBean> t() throws Throwable {
        Bitmap frameAtTime;
        List<dc4> listW = CreationDatabase.g().f().w(8, this.mDeviceMac);
        if (listW.isEmpty()) {
            hnp.b("VideoCustomPresenter", "video watchface record list is empty");
            oio.c(this.mDeviceMac);
            listW = CreationDatabase.g().f().w(8, this.mDeviceMac);
        }
        dc4 dc4Var = listW.get(0);
        if (E().getCreating()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.mUniqueFlag = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
            qio qioVar = qio.a;
            u51 u51Var = this.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var);
            this.mVideoPath = qioVar.c(u51Var);
            u51 u51Var2 = this.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var2);
            String strQ = hp7.q(new File(qioVar.i(u51Var2)));
            if (!TextUtils.isEmpty(strQ)) {
                Object objFromJson = new Gson().fromJson(strQ, (Class<Object>) VideoConfigBean.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                VideoConfigBean videoConfigBean = (VideoConfigBean) objFromJson;
                this.mVideoConfig = videoConfigBean;
                Object objA = DeepCloneUtils.a(videoConfigBean, VideoConfigBean.class);
                Intrinsics.checkNotNullExpressionValue(objA, "deepCopy(...)");
                this.mTempVideoConfig = (VideoConfigBean) objA;
            }
        } else if (E().getDeleting()) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            this.mUniqueFlag = StringsKt.replace$default(string2, "-", "", false, 4, (Object) null);
            this.mVideoPath = "";
            D();
        } else {
            String uniqueFlag = dc4Var.b;
            Intrinsics.checkNotNullExpressionValue(uniqueFlag, "uniqueFlag");
            this.mUniqueFlag = uniqueFlag;
            if (TextUtils.equals("ow3DefaultVideoStyle0", dc4Var.b)) {
                this.mVideoPath = "";
            } else {
                qio qioVar2 = qio.a;
                u51 u51Var3 = this.mCurrentDataManager;
                Intrinsics.checkNotNull(u51Var3);
                this.mVideoPath = qioVar2.k(u51Var3, this.mUniqueFlag);
                u51 u51Var4 = this.mCurrentDataManager;
                Intrinsics.checkNotNull(u51Var4);
                String strQ2 = hp7.q(new File(qioVar2.f(u51Var4, this.mUniqueFlag)));
                if (!TextUtils.isEmpty(strQ2)) {
                    Object objFromJson2 = new Gson().fromJson(strQ2, (Class<Object>) VideoConfigBean.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    VideoConfigBean videoConfigBean2 = (VideoConfigBean) objFromJson2;
                    this.mVideoConfig = videoConfigBean2;
                    Object objA2 = DeepCloneUtils.a(videoConfigBean2, VideoConfigBean.class);
                    Intrinsics.checkNotNullExpressionValue(objA2, "deepCopy(...)");
                    this.mTempVideoConfig = (VideoConfigBean) objA2;
                }
            }
            D();
        }
        if (!TextUtils.isEmpty(this.mVideoPath) && new File(this.mVideoPath).length() == 0) {
            hnp.b("VideoCustomPresenter", "broken video file: " + this.mVideoPath);
            veo veoVarE = E();
            u51 u51Var5 = this.mCurrentDataManager;
            Intrinsics.checkNotNull(u51Var5);
            String strM = u51Var5.n().M();
            Intrinsics.checkNotNullExpressionValue(strM, "getVideoTempPath(...)");
            veoVarE.m(strM);
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            this.mUniqueFlag = StringsKt.replace$default(string3, "-", "", false, 4, (Object) null);
            this.mVideoPath = "";
            D();
        }
        veo veoVarE2 = E();
        if (TextUtils.isEmpty(this.mVideoPath)) {
            C();
            frameAtTime = this.mDefaultBitmap;
        } else {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.mVideoPath);
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
        }
        veoVarE2.p(frameAtTime);
        qeo qeoVarJ = j();
        if (qeoVarJ != null) {
            qeoVarJ.C4(E().getBackBitmap());
        }
        I();
        ArrayList arrayList = new ArrayList();
        VideoSettingBean videoSettingBean = new VideoSettingBean();
        videoSettingBean.setIndex(MimeTypes.BASE_TYPE_VIDEO);
        videoSettingBean.setTitle(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_video));
        videoSettingBean.setVideoPath(this.mVideoPath);
        videoSettingBean.setPlayType(this.mVideoConfig.getPlayType());
        arrayList.add(videoSettingBean);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.peo
    public boolean u() {
        return E().getTransferring();
    }

    @Override // com.oplus.aiunit.vision.peo
    public void v() {
        E().l();
    }

    @Override // com.oplus.aiunit.vision.peo
    public void w() {
        veo veoVarE = E();
        u51 u51Var = this.mCurrentDataManager;
        Intrinsics.checkNotNull(u51Var);
        String strM = u51Var.n().M();
        Intrinsics.checkNotNullExpressionValue(strM, "getVideoTempPath(...)");
        veoVarE.m(strM);
        qeo qeoVarJ = j();
        if (qeoVarJ != null) {
            qeoVarJ.G6();
        }
    }

    @Override // com.oplus.aiunit.vision.peo
    public void x() {
        E().o(this);
        E().n();
    }

    @Override // com.oplus.aiunit.vision.peo
    public void y() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.seo
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                teo.H(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.peo
    public void z(int type) {
        this.mVideoConfig.setPlayType(type);
    }
}
