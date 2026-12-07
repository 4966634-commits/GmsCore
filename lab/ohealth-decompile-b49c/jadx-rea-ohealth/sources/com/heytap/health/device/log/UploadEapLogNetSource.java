package com.heytap.health.device.log;

import android.util.ArraySet;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.qz8;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.v9k;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J^\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/device/log/UploadEapLogNetSource;", "", "<init>", "()V", "", "dir", "", "g", "(Ljava/lang/String;)V", "e", "fileKey", "model", "colorOSVersion", "otaVersion", "androidVersion", "oid", "fsize", "fileName", "romVersion", "Lcom/heytap/sporthealth/blib/data/NetResult;", "f", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Ljava/lang/String;", DBTableConstants.UserBoundDeviceTable.guid, "Lkotlinx/coroutines/sync/Mutex;", "c", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class UploadEapLogNetSource {

    @NotNull
    public static final UploadEapLogNetSource a = new UploadEapLogNetSource();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static String guid = "";

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    public static final int d = 8;

    public final void e() {
        lo4.devicePrimary.nodeApi.b(new up4.b() { // from class: com.heytap.health.device.log.UploadEapLogNetSource$tryGetGuid$1
            @Override // com.oplus.aiunit.vision.up4.b
            public void J(Node node, mvc nodeStatus) {
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
                BuildersKt__Builders_commonKt.launch$default(new qz8(fw8.a.a("EapLog")), null, null, new UploadEapLogNetSource$tryGetGuid$1$onNodeStatusChanged$1(node, null), 3, null);
            }

            @Override // com.oplus.aiunit.vision.up4.b
            public void getInterestingStatus(ArraySet<mvc> interests) {
                Intrinsics.checkNotNullParameter(interests, "interests");
                interests.add(mvc.e.e);
            }
        });
    }

    public final Object f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Continuation<? super NetResult<String>> continuation) {
        return ((a) k3h.b(a.class)).a(MapsKt.mapOf(TuplesKt.to("fileKey", obj), TuplesKt.to("model", obj2), TuplesKt.to("colorOSVersion", obj3), TuplesKt.to("otaVersion", obj4), TuplesKt.to("androidVersion", obj5), TuplesKt.to("oid", obj6), TuplesKt.to("fsize", obj7), TuplesKt.to("fileName", obj8), TuplesKt.to("romVersion", obj9), TuplesKt.to("trackRegion", nl0.b(v9k.a()).name())), continuation);
    }

    public final void g(@NotNull String dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        BuildersKt__Builders_commonKt.launch$default(new qz8(fw8.a.a("EapLog")), null, null, new UploadEapLogNetSource$uploadEapLog$2(dir, null), 3, null);
    }
}
