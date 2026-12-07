package com.heytap.health.watchface.fluid;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.fluid.IFluidCardAidl;
import com.oplus.aiunit.vision.hnp;
import com.oplus.health.apiprovider.ClientManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchface/fluid/a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/fluid/IFluidCardAidl;", "b", "()Lcom/heytap/health/watchface/fluid/IFluidCardAidl;", "Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "info", "", "c", "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)V", "", "cardId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        try {
            IFluidCardAidl iFluidCardAidlB = b();
            if (iFluidCardAidlB != null) {
                iFluidCardAidlB.closeCard(cardId);
            }
        } catch (RemoteException e) {
            hnp.b("FluidCardApiManager", "[closeCard] --> " + e.getMessage());
        }
    }

    @Nullable
    public final IFluidCardAidl b() {
        return (IFluidCardAidl) ClientManager.getInstance().getBuildService("fluid_card_api", new ClientManager.a() { // from class: com.oplus.aiunit.vision.e38
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IFluidCardAidl.Stub.asInterface(iBinder);
            }
        });
    }

    public final void c(@NotNull WfFileTransInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        try {
            IFluidCardAidl iFluidCardAidlB = b();
            if (iFluidCardAidlB != null) {
                iFluidCardAidlB.sendCard(GsonUtil.e(info));
            }
        } catch (RemoteException e) {
            hnp.b("FluidCardApiManager", "[sendCard] --> " + e.getMessage());
        }
    }
}
