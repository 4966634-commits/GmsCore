package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.business.online.local.bean.LocalDialBean;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes2.dex */
public class l8h {
    public e8h a;

    public l8h(e8h e8hVar) {
        this.a = e8hVar;
    }

    public static /* synthetic */ void b(final add addVar) {
        String str = t20.c.a;
        a04 a04Var = new a04() { // from class: com.oplus.aiunit.vision.j8h
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                l8h.e(addVar, (Float) obj);
            }
        };
        Objects.requireNonNull(addVar);
        t20.c.f(str, "rs", a04Var, new a04() { // from class: com.oplus.aiunit.vision.k8h
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                addVar.onError((Throwable) obj);
            }
        });
    }

    public static /* synthetic */ void e(add addVar, Float f) {
        hnp.a("RsSyncEventHelper", "[preloadResource] process " + f);
        if (f.floatValue() == 100.0f) {
            addVar.onNext(Boolean.TRUE);
        }
    }

    @Nullable
    public final List<Proto.WfEntity> f(Proto.WatchFaceMessage watchFaceMessage) {
        Proto.MessageEnhanceBody enhanceBody = watchFaceMessage.getEnhanceBody();
        if (enhanceBody == null) {
            hnp.g("RsSyncEventHelper", "[onGetSyncMsg] --> enhanceBody==null");
            g7l.a(2, 3);
            return null;
        }
        Proto.SyncEventMessage syncEventMsg = enhanceBody.getSyncEventMsg();
        if (syncEventMsg == null) {
            hnp.g("RsSyncEventHelper", "[onGetSyncMsg] --> syncEventMsg==null");
            g7l.a(2, 3);
            return null;
        }
        List<Proto.WfEntity> watchFacesList = syncEventMsg.getWatchFacesList();
        if (watchFacesList != null) {
            return watchFacesList;
        }
        hnp.g("RsSyncEventHelper", "[onGetSyncMsg] --> facesList==null");
        g7l.a(2, 3);
        return null;
    }

    public final void g(final List<Proto.WfEntity> list) {
        hnp.a("RsSyncEventHelper", "start load local watch face resources.");
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.f8h
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                l8h.b(addVar);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.g8h
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return LocalWatchFaceManager.e().f();
            }
        }).h0(mqh.d()).D0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.h8h
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.h(list, (HashMap) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.i8h
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.g("RsSyncEventHelper", "fillData error " + ((Throwable) obj));
            }
        });
    }

    public final /* synthetic */ void h(List list, HashMap map) throws Throwable {
        hnp.a("RsSyncEventHelper", "localWfs " + map);
        i(map, list);
    }

    public final void i(HashMap<String, LocalDialBean> map, List<Proto.WfEntity> list) {
        List<BaseWatchFaceBean> listG = this.a.g();
        ConfigHolder configHolderC = this.a.c();
        Proto.DeviceInfo deviceInfoD = this.a.d();
        listG.clear();
        for (Proto.WfEntity wfEntity : list) {
            String wfUnique = wfEntity.getWfUnique();
            LocalDialBean localDialBean = map.get(wfUnique);
            if (localDialBean != null) {
                BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                baseWatchFaceBean.setWfCategory(3);
                baseWatchFaceBean.setWfUnique(wfUnique);
                baseWatchFaceBean.setWfVersion(wfEntity.getWfVersion());
                baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
                baseWatchFaceBean.setCurrent(wfEntity.getIsCurrent());
                baseWatchFaceBean.setWfName(localDialBean.getDialName());
                baseWatchFaceBean.setWfNameEn(localDialBean.getDialName());
                List<String> styleImgList = localDialBean.getStyleImgList();
                if (TextUtils.equals(wfUnique, configHolderC.getOutfitWfUnique())) {
                    hsd.a(rnp.j().g(deviceInfoD).i(), styleImgList);
                }
                baseWatchFaceBean.setPreviewUrls(styleImgList);
                listG.add(baseWatchFaceBean);
            }
        }
        g7l.a(-1, 3);
        fxe.c().f();
    }

    public BaseWatchFaceBean j(Proto.WfEntity wfEntity) throws InterruptedException {
        if (wfEntity == null) {
            hnp.g("RsSyncEventHelper", "[wfEntityToWfBean] --> entity is null");
            return null;
        }
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setWfCategory(3);
        baseWatchFaceBean.setWfUnique(wfEntity.getWfUnique());
        baseWatchFaceBean.setWfVersion(wfEntity.getWfVersion());
        baseWatchFaceBean.setCurrentStyleIndex(wfEntity.getStyleIndex());
        baseWatchFaceBean.setCurrent(wfEntity.getIsCurrent());
        LocalDialBean localDialBeanH = LocalWatchFaceManager.e().h(wfEntity.getWfUnique());
        if (localDialBeanH != null) {
            baseWatchFaceBean.setWfName(localDialBeanH.getDialName());
            baseWatchFaceBean.setWfNameEn(localDialBeanH.getDialName());
            baseWatchFaceBean.setPreviewUrls(localDialBeanH.getStyleImgList());
        }
        return baseWatchFaceBean;
    }

    public void k(Proto.WatchFaceMessage watchFaceMessage) {
        List<Proto.WfEntity> listF = f(watchFaceMessage);
        if (listF == null || listF.size() == 0) {
            hnp.b("RsSyncEventHelper", "[onError] --> wfEntityToWfBean, error=facesList is empty");
            g7l.a(1, 3);
            return;
        }
        Proto.SyncEventMessage syncEventMsg = watchFaceMessage.getEnhanceBody().getSyncEventMsg();
        String albumWfUnique = syncEventMsg.getAlbumWfUnique();
        String outfitWfUnique = syncEventMsg.getOutfitWfUnique();
        ConfigHolder configHolderC = this.a.c();
        configHolderC.setAlbumWfUnique(albumWfUnique);
        configHolderC.setOutfitWfUnique(outfitWfUnique);
        configHolderC.setMaxCount(syncEventMsg.getMaxCount());
        g(listF);
    }
}
