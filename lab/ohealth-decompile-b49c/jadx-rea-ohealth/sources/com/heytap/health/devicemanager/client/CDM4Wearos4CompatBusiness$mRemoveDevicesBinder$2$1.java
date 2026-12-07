package com.heytap.health.devicemanager.client;

import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.client.CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1;
import com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1", "Lcom/heytap/health/devicemanager/connect/IDevicesRemoveRefreshListener$Stub;", "onRefresh", "", "removeList", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCDM4Wearos4CompatBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CDM4Wearos4CompatBusiness.kt\ncom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,527:1\n1869#2,2:528\n*S KotlinDebug\n*F\n+ 1 CDM4Wearos4CompatBusiness.kt\ncom/heytap/health/devicemanager/client/CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1\n*L\n219#1:528,2\n*E\n"})
/* loaded from: classes10.dex */
public final class CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1 extends IDevicesRemoveRefreshListener.Stub {
    final /* synthetic */ CDM4Wearos4CompatBusiness this$0;

    public CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1(CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        this.this$0 = cDM4Wearos4CompatBusiness;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRefresh$lambda$1(List list, CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cDM4Wearos4CompatBusiness.c4((UserDeviceInfo) it.next());
        }
    }

    @Override // com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener
    public void onRefresh(final List<UserDeviceInfo> removeList) {
        Intrinsics.checkNotNullParameter(removeList, "removeList");
        final CDM4Wearos4CompatBusiness cDM4Wearos4CompatBusiness = this.this$0;
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.y82
            @Override // java.lang.Runnable
            public final void run() {
                CDM4Wearos4CompatBusiness$mRemoveDevicesBinder$2$1.onRefresh$lambda$1(removeList, cDM4Wearos4CompatBusiness);
            }
        });
    }
}
