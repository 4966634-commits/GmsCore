package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.d4e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u001d\u0010\u001d\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004R\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\n0+j\b\u0012\u0004\u0012\u00020\n`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/yzn;", "Lcom/oplus/aiunit/vision/wzn;", "Lcom/oplus/aiunit/vision/aw4;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", CmcdData.STREAM_TYPE_LIVE, "(Landroid/os/Bundle;)V", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "bean", "", "t", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)Z", "u", "v", "(Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;)V", "", "getDeviceMac", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/rh1;", "baseWfNotify", "v7", "(Lcom/oplus/aiunit/vision/rh1;)V", CmcdData.STREAMING_FORMAT_HLS, "y", "", "list", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;)V", "z", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "mCurrentDeviceInfo", "Lcom/heytap/health/watch/watchface/datamanager/common/ConfigHolder;", "n", "Lcom/heytap/health/watch/watchface/datamanager/common/ConfigHolder;", "mConfigHolder", "o", "Ljava/util/List;", "mCurrentFavorites", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TtmlNode.TAG_P, "Ljava/util/ArrayList;", "mHistoryWfList", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUninstallByWearOsPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UninstallByWearOsPresenter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallByWearOsPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,127:1\n1869#2,2:128\n*S KotlinDebug\n*F\n+ 1 UninstallByWearOsPresenter.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/uninstall/UninstallByWearOsPresenter\n*L\n46#1:128,2\n*E\n"})
/* loaded from: classes2.dex */
public final class yzn extends wzn implements aw4 {
    public static final int r = 8;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Proto.DeviceInfo mCurrentDeviceInfo;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public ConfigHolder mConfigHolder;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public List<? extends BaseWatchFaceBean> mCurrentFavorites;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ArrayList<BaseWatchFaceBean> mHistoryWfList = new ArrayList<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ BaseWatchFaceBean j;

        public b(BaseWatchFaceBean baseWatchFaceBean) {
            this.j = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean bool) {
            hnp.d("UninstallByWearOsPresenter", "[uninstallWatchFaces] --> uninstall success");
            Iterator it = yzn.this.mHistoryWfList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (TextUtils.equals(((BaseWatchFaceBean) next).getWfUnique(), this.j.getWfUnique())) {
                    it.remove();
                }
            }
            yzn.this.z();
            cxe.e().h();
        }
    }

    public final void A(List<? extends BaseWatchFaceBean> list) {
        if (j() != null) {
            xzn xznVarJ = j();
            Intrinsics.checkNotNull(xznVarJ);
            xznVarJ.updateData(list);
        }
    }

    @Override // com.oplus.aiunit.vision.aw4
    @Nullable
    public String getDeviceMac() {
        Proto.DeviceInfo deviceInfo = this.mCurrentDeviceInfo;
        Intrinsics.checkNotNull(deviceInfo);
        return deviceInfo.getDeviceMac();
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void h() {
        super.h();
        onp.l().r(this);
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void l(@Nullable Bundle savedInstanceState) {
        this.mCurrentDeviceInfo = onp.l().h();
        this.mConfigHolder = onp.l().f();
        this.mCurrentFavorites = onp.l().i();
        y();
        onp.l().o(this);
        z();
    }

    @Override // com.oplus.aiunit.vision.wzn
    public boolean t(@NotNull BaseWatchFaceBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String wfUnique = bean.getWfUnique();
        ConfigHolder configHolder = this.mConfigHolder;
        Intrinsics.checkNotNull(configHolder);
        return TextUtils.equals(wfUnique, configHolder.getAlbumWfUnique());
    }

    @Override // com.oplus.aiunit.vision.wzn
    public boolean u(@NotNull BaseWatchFaceBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        String wfUnique = bean.getWfUnique();
        ConfigHolder configHolder = this.mConfigHolder;
        Intrinsics.checkNotNull(configHolder);
        return TextUtils.equals(wfUnique, configHolder.getVideoWfUnique());
    }

    @Override // com.oplus.aiunit.vision.wzn
    public void v(@NotNull BaseWatchFaceBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        BaseWatchFaceBean baseWatchFaceBeanE = nto.e(this.mCurrentFavorites);
        if (baseWatchFaceBeanE != null && baseWatchFaceBeanE.getCompanionWatchFace() != null) {
            d4e.Companion companion = d4e.INSTANCE;
            WatchFace companionWatchFace = baseWatchFaceBeanE.getCompanionWatchFace();
            Intrinsics.checkNotNullExpressionValue(companionWatchFace, "getCompanionWatchFace(...)");
            String strA = companion.a(companionWatchFace);
            WatchFace companionWatchFace2 = bean.getCompanionWatchFace();
            Intrinsics.checkNotNullExpressionValue(companionWatchFace2, "getCompanionWatchFace(...)");
            if (TextUtils.equals(strA, companion.a(companionWatchFace2))) {
                iin.e(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_cannot_clear_current));
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(bean);
        ocd<R> ocdVarM = iop.v(arrayList).m(jfh.c());
        Context contextI = i();
        Intrinsics.checkNotNull(contextI, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((wdd) ocdVarM.P0(kfh.a((AppCompatActivity) contextI))).d(new b(bean));
    }

    @Override // com.oplus.aiunit.vision.aw4
    public void v7(@NotNull rh1 baseWfNotify) {
        Intrinsics.checkNotNullParameter(baseWfNotify, "baseWfNotify");
        int iB = baseWfNotify.b();
        hnp.d("EditWatchFace2Presenter", "[onDataChanged] --> need update, status = " + iB);
        if (iB == -1) {
            y();
            z();
        }
    }

    public final void y() {
        this.mHistoryWfList.clear();
        List<? extends BaseWatchFaceBean> list = this.mCurrentFavorites;
        Intrinsics.checkNotNull(list);
        for (BaseWatchFaceBean baseWatchFaceBean : list) {
            if (!baseWatchFaceBean.isUniversal()) {
                this.mHistoryWfList.add(baseWatchFaceBean);
            }
        }
    }

    public final void z() {
        if (this.mHistoryWfList.size() == 0) {
            r();
        } else {
            A(this.mHistoryWfList);
        }
    }
}
