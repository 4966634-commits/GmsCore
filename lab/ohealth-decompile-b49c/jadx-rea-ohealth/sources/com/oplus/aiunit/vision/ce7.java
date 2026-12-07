package com.oplus.aiunit.vision;

import android.content.ComponentName;
import com.heytap.health.watch.watchface.business.main.bean.WatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class ce7 {
    @NotNull
    public static List<WatchFaceBean> a(Proto.WatchFaceMessage watchFaceMessage) {
        ArrayList arrayList = new ArrayList();
        Proto.WatchFacesStatusSync statusSync = watchFaceMessage.getBody().getStatusSync();
        List<Proto.WatchFace> watchFacesList = statusSync.getWatchFacesList();
        statusSync.getPresent();
        int size = watchFacesList.size();
        for (int i = 0; i < size; i++) {
            Proto.WatchFace watchFace = watchFacesList.get(i);
            ComponentName componentNameB = cvo.b(watchFace.getWatchFaceKey());
            if (componentNameB != null) {
                int styleIndex = watchFace.getStyleIndex();
                String watchFaceName = watchFace.getWatchFaceName();
                WatchFaceBean watchFaceBean = new WatchFaceBean();
                watchFaceBean.setPackageName(componentNameB.getPackageName());
                watchFaceBean.setServiceName(componentNameB.getClassName());
                watchFaceBean.setWfName(watchFaceName);
                watchFaceBean.setCurrent(watchFace.getIsCurrent());
                watchFaceBean.setCurrentStyleIndex(styleIndex);
                arrayList.add(watchFaceBean);
            }
        }
        return arrayList;
    }
}
