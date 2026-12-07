package com.heytap.device.data.sporthealth.receive;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfo;
import com.heytap.health.protocol.userinfo.UserInfoProto$UserInfoCmdId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/UserInfoProcessor;", "Lcom/heytap/device/data/sporthealth/receive/o;", "<init>", "()V", "", "Lcom/heytap/device/data/sporthealth/receive/o$a;", "U9", "()Ljava/util/List;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/protocol/userinfo/UserInfoProto$UserInfo;", "data", "g", "(Lcom/heytap/health/protocol/userinfo/UserInfoProto$UserInfo;Ljava/lang/String;)V", "age", "d", "(Ljava/lang/String;)Ljava/lang/String;", DBTableConstants.DBFamilyMemberInfoTable.BIRTHDAY, "", "f", "(Ljava/lang/String;)I", DBTableConstants.DBFamilyMemberInfoTable.SEX, "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UserInfoProcessor implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    @NotNull
    public List<o.a> U9() {
        return CollectionsKt.listOf(o.a.a(5, UserInfoProto$UserInfoCmdId.CID_RECEIVER_USER_INFO_FROM_DEVICE_VALUE));
    }

    public final String d(String age) {
        f2b.o("UserInfoProcessor", "device age:" + age);
        if (age.length() != 8) {
            return UserInfo.BIRTHDAY_DEFAULT;
        }
        String strSubstring = age.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strPadStart = StringsKt.padStart(String.valueOf((int) Long.parseLong(strSubstring, CharsKt.checkRadix(16))), 4, '0');
        String strSubstring2 = age.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strPadStart2 = StringsKt.padStart(String.valueOf((int) Long.parseLong(strSubstring2, CharsKt.checkRadix(16))), 2, '0');
        String strSubstring3 = age.substring(6, 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return strPadStart + "-" + strPadStart2 + "-" + StringsKt.padStart(String.valueOf((int) Long.parseLong(strSubstring3, CharsKt.checkRadix(16))), 2, '0');
    }

    public final int e(String sex) {
        if (Intrinsics.areEqual(sex, "M")) {
            return 1;
        }
        return Intrinsics.areEqual(sex, UserInfo.SEX_FEMALE) ? 2 : 0;
    }

    public final int f(String birthday) throws NumberFormatException {
        String strReplace$default = StringsKt.replace$default(birthday, "-", "", false, 4, (Object) null);
        if (strReplace$default.length() != 8) {
            f2b.g("UserInfoProcessor", "mixUserData birthday length = " + strReplace$default.length() + " error ");
            return 0;
        }
        String strSubstring = strReplace$default.substring(0, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strReplace$default.substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = strReplace$default.substring(6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return Byte.parseByte(strSubstring3) | (Byte.parseByte(strSubstring2) << 8) | (Short.parseShort(strSubstring) << 16);
    }

    public final void g(UserInfoProto$UserInfo data, String mac) {
        try {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("UIProcessor")), null, null, new UserInfoProcessor$handleUserInfoRsp$1(data, this, mac, null), 3, null);
        } catch (Exception e) {
            f2b.g("UserInfoProcessor", "Handle user info report response error: " + e);
        }
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("UserInfoProcessor", "OnMessageReceived user info data from device: " + mac);
        try {
            UserInfoProto$UserInfo from = UserInfoProto$UserInfo.parseFrom(event.getData());
            Intrinsics.checkNotNull(from);
            g(from, mac);
        } catch (Exception e) {
            f2b.g("UserInfoProcessor", "Parse user info data error: " + e);
        }
    }
}
