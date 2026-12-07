package com.heytap.health.cervical_vertebra.initializer;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.RemindRequest;
import com.heytap.health.cervical_vertebra.ui.CervicalSpineActivity;
import com.heytap.health.cervical_vertebra.ui.CervicalSpineListActivity;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.RpcMsgAPI;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.ljc;
import com.oplus.aiunit.vision.m33;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/cervical_vertebra/initializer/CervicalVertebraeInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "Lcom/oplus/aiunit/vision/oya;", "mRemindListener", "Lcom/oplus/aiunit/vision/oya;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalVertebraeInitializer extends y6a {

    @NotNull
    private final oya mRemindListener = new a();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/cervical_vertebra/initializer/CervicalVertebraeInitializer$a", "Lcom/oplus/aiunit/vision/oya;", "", "appId", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "onMsgReceived", "(ILcom/heytap/health/rpc/RpcMsg;)V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCervicalVertebraeInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CervicalVertebraeInitializer.kt\ncom/heytap/health/cervical_vertebra/initializer/CervicalVertebraeInitializer$mRemindListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
    public static final class a implements oya {
        @Override // com.oplus.aiunit.vision.oya
        public void onMsgReceived(int appId, RpcMsg msg) {
            String string;
            String string2;
            Intent intent;
            Intrinsics.checkNotNullParameter(msg, "msg");
            l33.Companion companion = l33.INSTANCE;
            companion.b("appId: " + appId);
            byte[] data = msg.getData();
            companion.b("rpcMsg: " + msg + ", data: " + (data != null ? new String(data, Charsets.UTF_8) : null));
            if (twc.a(jf8.a())) {
                m33.Companion companion2 = m33.INSTANCE;
                if (companion2.a()) {
                    if (appId != 1 || msg.getSid() != 1 || msg.getCid() != 9) {
                        byte[] data2 = msg.getData();
                        companion.a("cervical vertebra remind notification fail, rpcMsg: " + msg + ", data: " + (data2 != null ? new String(data2, Charsets.UTF_8) : null));
                        return;
                    }
                    byte[] data3 = msg.getData();
                    RemindRequest remindRequest = (RemindRequest) GsonUtil.a(data3 != null ? new String(data3, Charsets.UTF_8) : null, RemindRequest.class);
                    Integer numValueOf = remindRequest != null ? Integer.valueOf(remindRequest.getRemindType()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        string = jf8.a().getString(R$string.cervical_setting_fatigue_title);
                        string2 = jf8.a().getString(R$string.cervical_vertebra_fatigue_remind_content);
                        intent = new Intent(jf8.a(), (Class<?>) CervicalSpineActivity.class);
                    } else {
                        if (numValueOf == null || numValueOf.intValue() != 2) {
                            companion.a("not define remind type: " + (remindRequest != null ? Integer.valueOf(remindRequest.getRemindType()) : null));
                            return;
                        }
                        string = jf8.a().getString(R$string.cervical_setting_cervical_spine_title);
                        string2 = jf8.a().getString(R$string.cervical_vertebra_spine_remind_content);
                        intent = new Intent(jf8.a(), (Class<?>) CervicalSpineListActivity.class);
                    }
                    if (TextUtils.isEmpty(string)) {
                        return;
                    }
                    PendingIntent activity = PendingIntent.getActivity(jf8.a(), 0, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
                    Intrinsics.checkNotNull(activity);
                    companion2.c(string, string2, activity);
                    return;
                }
            }
            companion.a("cervical vertebrae remind, but not notification permission");
        }
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        l33.INSTANCE.b("cervical vertebrae init");
        RpcMsgAPI.a.l(this.mRemindListener, ljc.INSTANCE.b(1, 1, 9));
    }
}
