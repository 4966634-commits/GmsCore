package com.heytap.health.watchface.fluid;

import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watchface.fluid.FluidCardApiImpl$binder$1;
import com.heytap.health.watchface.fluid.IFluidCardAidl;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.wqo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/heytap/health/watchface/fluid/FluidCardApiImpl$binder$1", "Lcom/heytap/health/watchface/fluid/IFluidCardAidl$Stub;", "sendCard", "", "infoJson", "", "closeCard", "cardId", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFluidCardApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FluidCardApiImpl.kt\ncom/heytap/health/watchface/fluid/FluidCardApiImpl$binder$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes2.dex */
public final class FluidCardApiImpl$binder$1 extends IFluidCardAidl.Stub {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCard$lambda$0(WfFileTransInfo wfFileTransInfo, boolean z) {
        hnp.d("FluidCardApiImpl", "startOrUpdateCard result=" + z + " key=" + wfFileTransInfo.getKey());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
    public void closeCard(String cardId) {
        hnp.a("FluidCardApiImpl", "[closeCard] cardId = " + cardId);
        if (cardId != null) {
            wqo.a.g(cardId);
        }
    }

    @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
    public void sendCard(String infoJson) {
        hnp.a("FluidCardApiImpl", "[sendCard] infoJson = " + infoJson);
        if (infoJson == null || infoJson.length() == 0) {
            return;
        }
        try {
            final WfFileTransInfo wfFileTransInfo = (WfFileTransInfo) GsonUtil.a(infoJson, WfFileTransInfo.class);
            if (wfFileTransInfo == null) {
                return;
            }
            wqo.a.s(wfFileTransInfo, new Function1() { // from class: com.oplus.aiunit.vision.d38
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FluidCardApiImpl$binder$1.sendCard$lambda$0(wfFileTransInfo, ((Boolean) obj).booleanValue());
                }
            });
        } catch (Exception e) {
            hnp.b("FluidCardApiImpl", "[sendCard] --> error=" + e.getMessage());
        }
    }
}
